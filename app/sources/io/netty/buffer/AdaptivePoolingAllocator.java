package io.netty.buffer;

import defpackage.d6e;
import defpackage.k530;
import io.netty.util.ByteProcessor;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.NettyRuntime;
import io.netty.util.Recycler;
import io.netty.util.ReferenceCounted;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.concurrent.FastThreadLocalThread;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReferenceCountUpdater;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThreadExecutorMap;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.StampedLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class AdaptivePoolingAllocator implements AdaptiveByteBufAllocator.AdaptiveAllocatorApi {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int BUFS_PER_CHUNK = 10;
    private static final int CENTRAL_QUEUE_CAPACITY;
    private static final int EXPANSION_ATTEMPTS = 3;
    private static final int INITIAL_MAGAZINES = 4;
    private static final int MAGAZINE_BUFFER_QUEUE_CAPACITY;
    private static final int MAX_CHUNK_SIZE = 10485760;
    private static final int MAX_STRIPES = NettyRuntime.availableProcessors() * 2;
    private static final int MIN_CHUNK_SIZE = 131072;
    private static final Object NO_MAGAZINE;
    private static final int RETIRE_CAPACITY = 4096;
    private final Queue<Chunk> centralQueue;
    private final ChunkAllocator chunkAllocator;
    private volatile boolean freed;
    private final Set<Magazine> liveCachedMagazines;
    private final StampedLock magazineExpandLock;
    private volatile Magazine[] magazines;
    private final FastThreadLocal<Object> threadLocalMagazine;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class AllocationStatistics {
        private static final int HISTO_BUCKET_COUNT = 8;
        private static final int HISTO_MAX_BUCKET_MASK = 7;
        private static final int HISTO_MAX_BUCKET_SHIFT = 20;
        private static final int HISTO_MIN_BUCKET_SHIFT = 13;
        private static final int INIT_DATUM_TARGET = 9;
        private static final int MAX_DATUM_TARGET = 65534;
        private static final int MIN_DATUM_TARGET = 1024;
        private static final int SIZE_MAX_MASK = 10485759;
        private int datumCount;
        private int datumTarget;
        private short[] histo;
        private int histoIndex;
        private final short[][] histos;
        protected volatile int localPrefChunkSize;
        protected final AdaptivePoolingAllocator parent;
        private final boolean shareable;
        protected volatile int sharedPrefChunkSize;
        private final int[] sums;

        private AllocationStatistics(AdaptivePoolingAllocator adaptivePoolingAllocator, boolean z) {
            short[][] sArr = {new short[8], new short[8], new short[8], new short[8]};
            this.histos = sArr;
            this.histo = sArr[0];
            this.sums = new int[8];
            this.datumTarget = 9;
            this.sharedPrefChunkSize = AdaptivePoolingAllocator.MIN_CHUNK_SIZE;
            this.localPrefChunkSize = AdaptivePoolingAllocator.MIN_CHUNK_SIZE;
            this.parent = adaptivePoolingAllocator;
            this.shareable = z;
        }

        private void rotateHistograms() {
            int[] iArr;
            int i;
            short[][] sArr = this.histos;
            int i2 = 0;
            while (true) {
                iArr = this.sums;
                if (i2 >= 8) {
                    break;
                }
                iArr[i2] = (sArr[0][i2] & 65535) + (sArr[1][i2] & 65535) + (sArr[2][i2] & 65535) + (sArr[3][i2] & 65535);
                i2++;
            }
            int i3 = 0;
            for (int i4 : iArr) {
                i3 += i4;
            }
            int i5 = (int) (((double) i3) * 0.99d);
            int i6 = 0;
            while (true) {
                int[] iArr2 = this.sums;
                if (i6 >= iArr2.length || (i = iArr2[i6]) > i5) {
                    break;
                }
                i5 -= i;
                i6++;
            }
            int iMax = Math.max((1 << (i6 + 13)) * 10, AdaptivePoolingAllocator.MIN_CHUNK_SIZE);
            this.localPrefChunkSize = iMax;
            if (this.shareable) {
                for (Magazine magazine : this.parent.magazines) {
                    iMax = Math.max(iMax, magazine.localPrefChunkSize);
                }
            }
            int i7 = this.sharedPrefChunkSize;
            int i8 = this.datumTarget;
            if (i7 != iMax) {
                this.datumTarget = Math.max(i8 >> 1, MIN_DATUM_TARGET);
                this.sharedPrefChunkSize = iMax;
            } else {
                this.datumTarget = Math.min(i8 << 1, MAX_DATUM_TARGET);
            }
            int i9 = (this.histoIndex + 1) & 3;
            this.histoIndex = i9;
            short[] sArr2 = this.histos[i9];
            this.histo = sArr2;
            this.datumCount = 0;
            Arrays.fill(sArr2, (short) 0);
        }

        public static int sizeBucket(int i) {
            if (i == 0) {
                return 0;
            }
            return Math.min(32 - Integer.numberOfLeadingZeros(((i - 1) >> 13) & SIZE_MAX_MASK), 7);
        }

        public int preferredChunkSize() {
            return this.sharedPrefChunkSize;
        }

        public void recordAllocationSize(int i) {
            short[] sArr = this.histo;
            sArr[i] = (short) (sArr[i] + 1);
            int i2 = this.datumCount;
            this.datumCount = i2 + 1;
            if (i2 == this.datumTarget) {
                rotateHistograms();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public interface ChunkAllocator {
        AbstractByteBuf allocate(int i, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum MagazineCaching {
        EventLoopThreads,
        FastThreadLocalThreads,
        None
    }

    static {
        int iMax = Math.max(2, SystemPropertyUtil.getInt("io.netty.allocator.centralQueueCapacity", NettyRuntime.availableProcessors()));
        CENTRAL_QUEUE_CAPACITY = iMax;
        int i = SystemPropertyUtil.getInt("io.netty.allocator.magazineBufferQueueCapacity", 1024);
        MAGAZINE_BUFFER_QUEUE_CAPACITY = i;
        NO_MAGAZINE = Boolean.TRUE;
        if (iMax < 2) {
            k530.l(d6e.h(iMax, "CENTRAL_QUEUE_CAPACITY: ", " (expected: >= 2)"));
        } else {
            if (i >= 2) {
                return;
            }
            k530.l(d6e.h(i, "MAGAZINE_BUFFER_QUEUE_CAPACITY: ", " (expected: >= 2)"));
        }
    }

    public AdaptivePoolingAllocator(ChunkAllocator chunkAllocator, MagazineCaching magazineCaching) {
        ObjectUtil.checkNotNull(chunkAllocator, "chunkAllocator");
        ObjectUtil.checkNotNull(magazineCaching, "magazineCaching");
        this.chunkAllocator = chunkAllocator;
        this.centralQueue = (Queue) ObjectUtil.checkNotNull(createSharedChunkQueue(), "centralQueue");
        this.magazineExpandLock = new StampedLock();
        if (magazineCaching != MagazineCaching.None) {
            final boolean z = magazineCaching == MagazineCaching.FastThreadLocalThreads;
            final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.threadLocalMagazine = new FastThreadLocal<Object>() { // from class: io.netty.buffer.AdaptivePoolingAllocator.1
                @Override // io.netty.util.concurrent.FastThreadLocal
                public Object initialValue() {
                    if ((z || ThreadExecutorMap.currentExecutor() != null) && FastThreadLocalThread.willCleanupFastThreadLocals(Thread.currentThread())) {
                        Magazine magazine = new Magazine(AdaptivePoolingAllocator.this, false);
                        copyOnWriteArraySet.add(magazine);
                        return magazine;
                    }
                    return AdaptivePoolingAllocator.NO_MAGAZINE;
                }

                @Override // io.netty.util.concurrent.FastThreadLocal
                public void onRemoval(Object obj) throws Exception {
                    if (obj != AdaptivePoolingAllocator.NO_MAGAZINE) {
                        copyOnWriteArraySet.remove(obj);
                    }
                }
            };
            this.liveCachedMagazines = copyOnWriteArraySet;
        } else {
            this.threadLocalMagazine = null;
            this.liveCachedMagazines = null;
        }
        Magazine[] magazineArr = new Magazine[4];
        for (int i = 0; i < 4; i++) {
            magazineArr[i] = new Magazine(this);
        }
        this.magazines = magazineArr;
    }

    private AdaptiveByteBuf allocate(int i, int i2, Thread thread, AdaptiveByteBuf adaptiveByteBuf) {
        Magazine[] magazineArr;
        Object obj;
        if (i <= MAX_CHUNK_SIZE) {
            int iSizeBucket = AllocationStatistics.sizeBucket(i);
            FastThreadLocal<Object> fastThreadLocal = this.threadLocalMagazine;
            if (fastThreadLocal != null && (thread instanceof FastThreadLocalThread) && (obj = fastThreadLocal.get()) != NO_MAGAZINE) {
                Magazine magazine = (Magazine) obj;
                if (adaptiveByteBuf == null) {
                    adaptiveByteBuf = magazine.newBuffer();
                }
                magazine.tryAllocate(i, iSizeBucket, i2, adaptiveByteBuf);
                return adaptiveByteBuf;
            }
            long id = thread.getId();
            int i3 = 0;
            do {
                magazineArr = this.magazines;
                int length = magazineArr.length - 1;
                int i4 = (int) (((long) length) & id);
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(~length);
                for (int i5 = 0; i5 < iNumberOfTrailingZeros; i5++) {
                    Magazine magazine2 = magazineArr[(i4 + i5) & length];
                    if (adaptiveByteBuf == null) {
                        adaptiveByteBuf = magazine2.newBuffer();
                    }
                    if (magazine2.tryAllocate(i, iSizeBucket, i2, adaptiveByteBuf)) {
                        return adaptiveByteBuf;
                    }
                }
                i3++;
                if (i3 > 3) {
                    break;
                }
            } while (tryExpandMagazines(magazineArr.length));
        }
        return allocateFallback(i, i2, thread, adaptiveByteBuf);
    }

    private AdaptiveByteBuf allocateFallback(int i, int i2, Thread thread, AdaptiveByteBuf adaptiveByteBuf) {
        Magazine fallbackMagazine;
        if (adaptiveByteBuf != null) {
            Chunk chunk = adaptiveByteBuf.chunk;
            if (chunk == null || chunk == Magazine.MAGAZINE_FREED || (fallbackMagazine = chunk.currentMagazine()) == null) {
                fallbackMagazine = getFallbackMagazine(thread);
            }
        } else {
            fallbackMagazine = getFallbackMagazine(thread);
            adaptiveByteBuf = fallbackMagazine.newBuffer();
        }
        Chunk chunk2 = new Chunk(this.chunkAllocator.allocate(i, i2), fallbackMagazine, false);
        try {
            chunk2.readInitInto(adaptiveByteBuf, i, i2);
            return adaptiveByteBuf;
        } finally {
            chunk2.release();
        }
    }

    private static Queue<Chunk> createSharedChunkQueue() {
        return PlatformDependent.newFixedMpmcQueue(CENTRAL_QUEUE_CAPACITY);
    }

    private void free() {
        this.freed = true;
        long jWriteLock = this.magazineExpandLock.writeLock();
        try {
            for (Magazine magazine : this.magazines) {
                magazine.free();
            }
            this.magazineExpandLock.unlockWrite(jWriteLock);
            freeCentralQueue();
        } catch (Throwable th) {
            this.magazineExpandLock.unlockWrite(jWriteLock);
            throw th;
        }
    }

    private void freeCentralQueue() {
        while (true) {
            Chunk chunkPoll = this.centralQueue.poll();
            if (chunkPoll == null) {
                return;
            } else {
                chunkPoll.release();
            }
        }
    }

    private Magazine getFallbackMagazine(Thread thread) {
        Object obj;
        FastThreadLocal<Object> fastThreadLocal = this.threadLocalMagazine;
        if (fastThreadLocal != null && (thread instanceof FastThreadLocalThread) && (obj = fastThreadLocal.get()) != NO_MAGAZINE) {
            return (Magazine) obj;
        }
        Magazine[] magazineArr = this.magazines;
        return magazineArr[((int) thread.getId()) & (magazineArr.length - 1)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean offerToQueue(Chunk chunk) {
        if (this.freed) {
            return false;
        }
        boolean zOffer = this.centralQueue.offer(chunk);
        if (this.freed && zOffer) {
            freeCentralQueue();
        }
        return zOffer;
    }

    public static int sizeBucket(int i) {
        return AllocationStatistics.sizeBucket(i);
    }

    private boolean tryExpandMagazines(int i) {
        int i2 = MAX_STRIPES;
        if (i >= i2) {
            return true;
        }
        long jTryWriteLock = this.magazineExpandLock.tryWriteLock();
        if (jTryWriteLock != 0) {
            try {
                Magazine[] magazineArr = this.magazines;
                if (magazineArr.length < i2 && magazineArr.length <= i && !this.freed) {
                    int i3 = magazineArr[0].sharedPrefChunkSize;
                    int length = magazineArr.length * 2;
                    Magazine[] magazineArr2 = new Magazine[length];
                    for (int i4 = 0; i4 < length; i4++) {
                        Magazine magazine = new Magazine(this);
                        magazine.localPrefChunkSize = i3;
                        magazine.sharedPrefChunkSize = i3;
                        magazineArr2[i4] = magazine;
                    }
                    this.magazines = magazineArr2;
                    this.magazineExpandLock.unlockWrite(jTryWriteLock);
                    for (Magazine magazine2 : magazineArr) {
                        magazine2.free();
                    }
                }
                this.magazineExpandLock.unlockWrite(jTryWriteLock);
                return true;
            } catch (Throwable th) {
                this.magazineExpandLock.unlockWrite(jTryWriteLock);
                throw th;
            }
        }
        return true;
    }

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } finally {
            free();
        }
    }

    @Override // io.netty.buffer.AdaptiveByteBufAllocator.AdaptiveAllocatorApi
    public long usedMemory() {
        Iterator<Chunk> it = this.centralQueue.iterator();
        long jCapacity = 0;
        while (it.hasNext()) {
            jCapacity += (long) it.next().capacity();
        }
        for (Magazine magazine : this.magazines) {
            jCapacity += magazine.usedMemory.get();
        }
        Set<Magazine> set = this.liveCachedMagazines;
        if (set != null) {
            Iterator<Magazine> it2 = set.iterator();
            while (it2.hasNext()) {
                jCapacity += it2.next().usedMemory.get();
            }
        }
        return jCapacity;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Chunk implements ReferenceCounted {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int allocatedBytes;
        private final AdaptivePoolingAllocator allocator;
        private final int capacity;
        private final AbstractByteBuf delegate;
        private Magazine magazine;
        private final boolean pooled;
        private volatile int refCnt;
        private static final long REFCNT_FIELD_OFFSET = ReferenceCountUpdater.getUnsafeOffset(Chunk.class, "refCnt");
        private static final AtomicIntegerFieldUpdater<Chunk> AIF_UPDATER = AtomicIntegerFieldUpdater.newUpdater(Chunk.class, "refCnt");
        private static final ReferenceCountUpdater<Chunk> updater = new ReferenceCountUpdater<Chunk>() { // from class: io.netty.buffer.AdaptivePoolingAllocator.Chunk.1
            @Override // io.netty.util.internal.ReferenceCountUpdater
            public long unsafeOffset() {
                return Chunk.REFCNT_FIELD_OFFSET;
            }

            @Override // io.netty.util.internal.ReferenceCountUpdater
            public AtomicIntegerFieldUpdater<Chunk> updater() {
                return Chunk.AIF_UPDATER;
            }
        };

        public Chunk(AbstractByteBuf abstractByteBuf, Magazine magazine, boolean z) {
            this.delegate = abstractByteBuf;
            this.pooled = z;
            this.capacity = abstractByteBuf.capacity();
            updater.setInitialValue(this);
            this.allocator = magazine.parent;
            attachToMagazine(magazine);
        }

        private void deallocate() {
            Magazine magazine = this.magazine;
            AdaptivePoolingAllocator adaptivePoolingAllocator = magazine.parent;
            int iPreferredChunkSize = magazine.preferredChunkSize();
            int iCapacity = this.delegate.capacity();
            if (!this.pooled || shouldReleaseSuboptimalChunkSuze(iCapacity, iPreferredChunkSize)) {
                detachFromMagazine();
                this.delegate.release();
                return;
            }
            ReferenceCountUpdater<Chunk> referenceCountUpdater = updater;
            referenceCountUpdater.resetRefCnt(this);
            this.delegate.setIndex(0, 0);
            this.allocatedBytes = 0;
            if (magazine.trySetNextInLine(this)) {
                return;
            }
            detachFromMagazine();
            if (adaptivePoolingAllocator.offerToQueue(this)) {
                return;
            }
            referenceCountUpdater.release(this);
            this.delegate.release();
        }

        private static boolean shouldReleaseSuboptimalChunkSuze(int i, int i2) {
            int iAbs = Math.abs((i / AdaptivePoolingAllocator.MIN_CHUNK_SIZE) - (i2 / AdaptivePoolingAllocator.MIN_CHUNK_SIZE));
            return iAbs != 0 && PlatformDependent.threadLocalRandom().nextDouble() * 200.0d > ((double) iAbs);
        }

        public void attachToMagazine(Magazine magazine) {
            this.magazine = magazine;
            magazine.usedMemory.getAndAdd(this.capacity);
        }

        public int capacity() {
            return this.capacity;
        }

        public Magazine currentMagazine() {
            return this.magazine;
        }

        public void detachFromMagazine() {
            Magazine magazine = this.magazine;
            if (magazine != null) {
                magazine.usedMemory.getAndAdd(-this.capacity);
                this.magazine = null;
            }
        }

        public void readInitInto(AdaptiveByteBuf adaptiveByteBuf, int i, int i2) throws Throwable {
            Chunk chunk;
            int i3 = this.allocatedBytes;
            this.allocatedBytes = i3 + i;
            retain();
            try {
                chunk = this;
                try {
                    adaptiveByteBuf.init(this.delegate, chunk, 0, 0, i3, i, i2);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    chunk.allocatedBytes = i3;
                    chunk.release();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                chunk = this;
            }
        }

        @Override // io.netty.util.ReferenceCounted
        public int refCnt() {
            return updater.refCnt(this);
        }

        @Override // io.netty.util.ReferenceCounted
        public boolean release() {
            if (!updater.release(this)) {
                return false;
            }
            deallocate();
            return true;
        }

        public int remainingCapacity() {
            return this.capacity - this.allocatedBytes;
        }

        @Override // io.netty.util.ReferenceCounted
        public Chunk retain() {
            return (Chunk) updater.retain(this);
        }

        @Override // io.netty.util.ReferenceCounted
        public Chunk touch(Object obj) {
            return this;
        }

        @Override // io.netty.util.ReferenceCounted
        public Chunk touch() {
            return this;
        }

        @Override // io.netty.util.ReferenceCounted
        public Chunk retain(int i) {
            return (Chunk) updater.retain(this, i);
        }

        @Override // io.netty.util.ReferenceCounted
        public boolean release(int i) {
            if (!updater.release(this, i)) {
                return false;
            }
            deallocate();
            return true;
        }

        public Chunk() {
            this.delegate = null;
            this.magazine = null;
            this.allocator = null;
            this.capacity = 0;
            this.pooled = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class AdaptiveByteBuf extends AbstractReferenceCountedByteBuf {
        private int adjustment;
        Chunk chunk;
        private final ObjectPool.Handle<AdaptiveByteBuf> handle;
        private boolean hasArray;
        private boolean hasMemoryAddress;
        private int length;
        private AbstractByteBuf rootParent;
        private ByteBuffer tmpNioBuf;

        public AdaptiveByteBuf(ObjectPool.Handle<AdaptiveByteBuf> handle) {
            super(0);
            this.handle = (ObjectPool.Handle) ObjectUtil.checkNotNull(handle, "recyclerHandle");
        }

        private int forEachResult(int i) {
            int i2 = this.adjustment;
            if (i < i2) {
                return -1;
            }
            return i - i2;
        }

        private int idx(int i) {
            return i + this.adjustment;
        }

        private AbstractByteBuf rootParent() {
            AbstractByteBuf abstractByteBuf = this.rootParent;
            if (abstractByteBuf != null) {
                return abstractByteBuf;
            }
            throw new IllegalReferenceCountException();
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public byte _getByte(int i) {
            return rootParent()._getByte(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public int _getInt(int i) {
            return rootParent()._getInt(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public int _getIntLE(int i) {
            return rootParent()._getIntLE(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public long _getLong(int i) {
            return rootParent()._getLong(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public long _getLongLE(int i) {
            return rootParent()._getLongLE(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public short _getShort(int i) {
            return rootParent()._getShort(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public short _getShortLE(int i) {
            return rootParent()._getShortLE(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public int _getUnsignedMedium(int i) {
            return rootParent()._getUnsignedMedium(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public int _getUnsignedMediumLE(int i) {
            return rootParent()._getUnsignedMediumLE(idx(i));
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setByte(int i, int i2) {
            rootParent()._setByte(idx(i), i2);
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setInt(int i, int i2) {
            rootParent()._setInt(idx(i), i2);
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setIntLE(int i, int i2) {
            rootParent()._setIntLE(idx(i), i2);
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setLong(int i, long j) {
            rootParent()._setLong(idx(i), j);
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setLongLE(int i, long j) {
            rootParent().setLongLE(idx(i), j);
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setMedium(int i, int i2) {
            rootParent()._setMedium(idx(i), i2);
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setMediumLE(int i, int i2) {
            rootParent()._setMediumLE(idx(i), i2);
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setShort(int i, int i2) {
            rootParent()._setShort(idx(i), i2);
        }

        @Override // io.netty.buffer.AbstractByteBuf
        public void _setShortLE(int i, int i2) {
            rootParent()._setShortLE(idx(i), i2);
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBufAllocator alloc() {
            return rootParent().alloc();
        }

        @Override // io.netty.buffer.ByteBuf
        public byte[] array() {
            ensureAccessible();
            return rootParent().array();
        }

        @Override // io.netty.buffer.ByteBuf
        public int arrayOffset() {
            return idx(rootParent().arrayOffset());
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf capacity(int i) {
            if (i == capacity()) {
                ensureAccessible();
                return this;
            }
            checkNewCapacity(i);
            if (i < capacity()) {
                this.length = i;
                setIndex0(Math.min(readerIndex(), i), Math.min(writerIndex(), i));
                return this;
            }
            ByteBuffer byteBuffer = this.tmpNioBuf;
            byteBuffer.clear();
            this.tmpNioBuf = null;
            Chunk chunk = this.chunk;
            AdaptivePoolingAllocator adaptivePoolingAllocator = chunk.allocator;
            int i2 = this.readerIndex;
            int i3 = this.writerIndex;
            adaptivePoolingAllocator.allocate(i, maxCapacity(), this);
            this.tmpNioBuf.put(byteBuffer);
            this.tmpNioBuf.clear();
            chunk.release();
            this.readerIndex = i2;
            this.writerIndex = i3;
            return this;
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf copy(int i, int i2) {
            checkIndex(i, i2);
            return rootParent().copy(idx(i), i2);
        }

        @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
        public void deallocate() {
            Chunk chunk = this.chunk;
            if (chunk != null) {
                chunk.release();
            }
            this.tmpNioBuf = null;
            this.chunk = null;
            this.rootParent = null;
            ObjectPool.Handle<AdaptiveByteBuf> handle = this.handle;
            if (handle instanceof Recycler.EnhancedHandle) {
                ((Recycler.EnhancedHandle) handle).unguardedRecycle(this);
            } else {
                handle.recycle(this);
            }
        }

        @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
        public int forEachByte(int i, int i2, ByteProcessor byteProcessor) {
            checkIndex(i, i2);
            return forEachResult(rootParent().forEachByte(idx(i), i2, byteProcessor));
        }

        @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
        public int forEachByteDesc(int i, int i2, ByteProcessor byteProcessor) {
            checkIndex(i, i2);
            return forEachResult(rootParent().forEachByteDesc(idx(i), i2, byteProcessor));
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf getBytes(int i, OutputStream outputStream, int i2) throws IOException {
            checkIndex(i, i2);
            if (i2 != 0) {
                ByteBufUtil.readBytes(alloc(), internalNioBuffer().duplicate(), i, i2, outputStream);
            }
            return this;
        }

        @Override // io.netty.buffer.ByteBuf
        public boolean hasArray() {
            return this.hasArray;
        }

        @Override // io.netty.buffer.ByteBuf
        public boolean hasMemoryAddress() {
            return this.hasMemoryAddress;
        }

        public void init(AbstractByteBuf abstractByteBuf, Chunk chunk, int i, int i2, int i3, int i4, int i5) {
            this.adjustment = i3;
            this.chunk = chunk;
            this.length = i4;
            maxCapacity(i5);
            setIndex0(i, i2);
            this.hasArray = abstractByteBuf.hasArray();
            this.hasMemoryAddress = abstractByteBuf.hasMemoryAddress();
            this.rootParent = abstractByteBuf;
            this.tmpNioBuf = abstractByteBuf.internalNioBuffer(i3, i4).slice();
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuffer internalNioBuffer(int i, int i2) {
            checkIndex(i, i2);
            return (ByteBuffer) internalNioBuffer().position(i).limit(i + i2);
        }

        @Override // io.netty.buffer.ByteBuf
        public boolean isContiguous() {
            return rootParent().isContiguous();
        }

        @Override // io.netty.buffer.ByteBuf
        public boolean isDirect() {
            return rootParent().isDirect();
        }

        @Override // io.netty.buffer.ByteBuf
        public long memoryAddress() {
            ensureAccessible();
            return rootParent().memoryAddress() + ((long) this.adjustment);
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuffer nioBuffer(int i, int i2) {
            checkIndex(i, i2);
            return rootParent().nioBuffer(idx(i), i2);
        }

        @Override // io.netty.buffer.ByteBuf
        public int nioBufferCount() {
            return rootParent().nioBufferCount();
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuffer[] nioBuffers(int i, int i2) {
            checkIndex(i, i2);
            return rootParent().nioBuffers(idx(i), i2);
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteOrder order() {
            return rootParent().order();
        }

        @Override // io.netty.buffer.ByteBuf
        public int setBytes(int i, InputStream inputStream, int i2) throws IOException {
            checkIndex(i, i2);
            AbstractByteBuf abstractByteBufRootParent = rootParent();
            if (abstractByteBufRootParent.hasArray()) {
                return abstractByteBufRootParent.setBytes(idx(i), inputStream, i2);
            }
            byte[] bArrThreadLocalTempArray = ByteBufUtil.threadLocalTempArray(i2);
            int i3 = inputStream.read(bArrThreadLocalTempArray, 0, i2);
            if (i3 <= 0) {
                return i3;
            }
            setBytes(i, bArrThreadLocalTempArray, 0, i3);
            return i3;
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf unwrap() {
            return null;
        }

        private ByteBuffer internalNioBuffer() {
            return (ByteBuffer) this.tmpNioBuf.clear();
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) {
            checkIndex(i, i3);
            rootParent().getBytes(idx(i), bArr, i2, i3);
            return this;
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf getBytes(int i, ByteBuffer byteBuffer) {
            checkIndex(i, byteBuffer.remaining());
            rootParent().getBytes(idx(i), byteBuffer);
            return this;
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) {
            checkIndex(i, i3);
            rootParent().getBytes(idx(i), byteBuf, i2, i3);
            return this;
        }

        @Override // io.netty.buffer.ByteBuf
        public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) throws IOException {
            return gatheringByteChannel.write(internalNioBuffer(i, i2).duplicate());
        }

        @Override // io.netty.buffer.ByteBuf
        public int getBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
            return fileChannel.write(internalNioBuffer(i, i2).duplicate(), j);
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
            checkIndex(i, i3);
            rootParent().setBytes(idx(i), byteBuf, i2, i3);
            return this;
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
            checkIndex(i, byteBuffer.remaining());
            rootParent().setBytes(idx(i), byteBuffer);
            return this;
        }

        @Override // io.netty.buffer.ByteBuf
        public ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
            checkIndex(i, i3);
            rootParent().setBytes(idx(i), bArr, i2, i3);
            return this;
        }

        @Override // io.netty.buffer.ByteBuf
        public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) throws IOException {
            try {
                return scatteringByteChannel.read(internalNioBuffer(i, i2).duplicate());
            } catch (ClosedChannelException unused) {
                return -1;
            }
        }

        @Override // io.netty.buffer.ByteBuf
        public int setBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
            try {
                return fileChannel.read(internalNioBuffer(i, i2).duplicate(), j);
            } catch (ClosedChannelException unused) {
                return -1;
            }
        }

        @Override // io.netty.buffer.ByteBuf
        public int capacity() {
            return this.length;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Magazine extends AllocationStatistics {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final StampedLock allocationLock;
        private final Queue<AdaptiveByteBuf> bufferQueue;
        private Chunk current;
        private final ObjectPool.Handle<AdaptiveByteBuf> handle;
        private volatile Chunk nextInLine;
        private final AtomicLong usedMemory;
        private static final AtomicReferenceFieldUpdater<Magazine, Chunk> NEXT_IN_LINE = AtomicReferenceFieldUpdater.newUpdater(Magazine.class, Chunk.class, "nextInLine");
        private static final Chunk MAGAZINE_FREED = new Chunk();
        private static final ObjectPool<AdaptiveByteBuf> EVENT_LOOP_LOCAL_BUFFER_POOL = ObjectPool.newPool(new ObjectPool.ObjectCreator<AdaptiveByteBuf>() { // from class: io.netty.buffer.AdaptivePoolingAllocator.Magazine.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.internal.ObjectPool.ObjectCreator
            public AdaptiveByteBuf newObject(ObjectPool.Handle<AdaptiveByteBuf> handle) {
                return new AdaptiveByteBuf(handle);
            }
        });

        public Magazine(AdaptivePoolingAllocator adaptivePoolingAllocator, boolean z) {
            super(z);
            if (z) {
                this.allocationLock = new StampedLock();
                this.bufferQueue = PlatformDependent.newFixedMpmcQueue(AdaptivePoolingAllocator.MAGAZINE_BUFFER_QUEUE_CAPACITY);
                this.handle = new ObjectPool.Handle<AdaptiveByteBuf>() { // from class: io.netty.buffer.AdaptivePoolingAllocator.Magazine.2
                    @Override // io.netty.util.internal.ObjectPool.Handle
                    public void recycle(AdaptiveByteBuf adaptiveByteBuf) {
                        Magazine.this.bufferQueue.offer(adaptiveByteBuf);
                    }
                };
            } else {
                this.allocationLock = null;
                this.bufferQueue = null;
                this.handle = null;
            }
            this.usedMemory = new AtomicLong();
        }

        private boolean allocate(int i, int i2, int i3, AdaptiveByteBuf adaptiveByteBuf) throws Throwable {
            recordAllocationSize(i2);
            Chunk chunk = this.current;
            if (chunk != null) {
                if (chunk.remainingCapacity() > i) {
                    chunk.readInitInto(adaptiveByteBuf, i, i3);
                    return true;
                }
                this.current = null;
                if (chunk.remainingCapacity() == i) {
                    try {
                        chunk.readInitInto(adaptiveByteBuf, i, i3);
                        return true;
                    } finally {
                        chunk.release();
                    }
                }
                if (chunk.remainingCapacity() < 4096) {
                    chunk.release();
                } else {
                    transferToNextInLineOrRelease(chunk);
                }
            }
            Chunk andSet = NEXT_IN_LINE.getAndSet(this, null);
            if (andSet != null) {
                if (andSet == MAGAZINE_FREED) {
                    restoreMagazineFreed();
                    return false;
                }
                if (andSet.remainingCapacity() > i) {
                    andSet.readInitInto(adaptiveByteBuf, i, i3);
                    this.current = andSet;
                    return true;
                }
                if (andSet.remainingCapacity() == i) {
                    try {
                        andSet.readInitInto(adaptiveByteBuf, i, i3);
                        return true;
                    } finally {
                        andSet.release();
                    }
                }
                andSet.release();
            }
            Chunk chunkNewChunkAllocation = (Chunk) this.parent.centralQueue.poll();
            if (chunkNewChunkAllocation == null) {
                chunkNewChunkAllocation = newChunkAllocation(i);
            } else {
                chunkNewChunkAllocation.attachToMagazine(this);
                if (chunkNewChunkAllocation.remainingCapacity() < i) {
                    if (chunkNewChunkAllocation.remainingCapacity() < 4096) {
                        chunkNewChunkAllocation.release();
                    } else {
                        transferToNextInLineOrRelease(chunkNewChunkAllocation);
                    }
                    chunkNewChunkAllocation = newChunkAllocation(i);
                }
            }
            this.current = chunkNewChunkAllocation;
            try {
                if (chunkNewChunkAllocation.remainingCapacity() > i) {
                    chunkNewChunkAllocation.readInitInto(adaptiveByteBuf, i, i3);
                    chunkNewChunkAllocation = null;
                } else {
                    chunkNewChunkAllocation.readInitInto(adaptiveByteBuf, i, i3);
                }
                return true;
            } finally {
                if (chunkNewChunkAllocation != null) {
                    chunkNewChunkAllocation.release();
                    this.current = null;
                }
            }
        }

        private boolean allocateWithoutLock(int i, int i2, AdaptiveByteBuf adaptiveByteBuf) throws Throwable {
            Chunk chunk = null;
            Chunk andSet = NEXT_IN_LINE.getAndSet(this, null);
            if (andSet == MAGAZINE_FREED) {
                restoreMagazineFreed();
                return false;
            }
            if (andSet == null) {
                andSet = (Chunk) this.parent.centralQueue.poll();
                if (andSet == null) {
                    return false;
                }
                andSet.attachToMagazine(this);
            }
            if (andSet.remainingCapacity() >= i) {
                andSet.readInitInto(adaptiveByteBuf, i, i2);
            }
            try {
                if (andSet.remainingCapacity() >= 4096) {
                    transferToNextInLineOrRelease(andSet);
                } else {
                    chunk = andSet;
                }
                if (chunk == null) {
                    return true;
                }
                chunk.release();
                return true;
            } catch (Throwable th) {
                andSet.release();
                throw th;
            }
        }

        private Chunk newChunkAllocation(int i) {
            int iMax = Math.max(i * 10, preferredChunkSize());
            int i2 = iMax / AdaptivePoolingAllocator.MIN_CHUNK_SIZE;
            if (i2 * AdaptivePoolingAllocator.MIN_CHUNK_SIZE < iMax) {
                iMax = (i2 + 1) * AdaptivePoolingAllocator.MIN_CHUNK_SIZE;
            }
            return new Chunk(this.parent.chunkAllocator.allocate(iMax, iMax), this, true);
        }

        private void restoreMagazineFreed() {
            AtomicReferenceFieldUpdater<Magazine, Chunk> atomicReferenceFieldUpdater = NEXT_IN_LINE;
            Chunk chunk = MAGAZINE_FREED;
            Chunk andSet = atomicReferenceFieldUpdater.getAndSet(this, chunk);
            if (andSet == null || andSet == chunk) {
                return;
            }
            andSet.release();
        }

        private void transferToNextInLineOrRelease(Chunk chunk) {
            AtomicReferenceFieldUpdater<Magazine, Chunk> atomicReferenceFieldUpdater = NEXT_IN_LINE;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, chunk)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    AtomicReferenceFieldUpdater<Magazine, Chunk> atomicReferenceFieldUpdater2 = NEXT_IN_LINE;
                    Chunk chunk2 = atomicReferenceFieldUpdater2.get(this);
                    if (chunk2 != null && chunk2 != MAGAZINE_FREED && chunk.remainingCapacity() > chunk2.remainingCapacity()) {
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, chunk2, chunk)) {
                            if (atomicReferenceFieldUpdater2.get(this) != chunk2) {
                            }
                        }
                        chunk2.release();
                        return;
                    }
                    chunk.release();
                    return;
                }
            }
        }

        public void free() {
            restoreMagazineFreed();
            long jWriteLock = this.allocationLock.writeLock();
            try {
                Chunk chunk = this.current;
                if (chunk != null) {
                    chunk.release();
                    this.current = null;
                }
            } finally {
                this.allocationLock.unlockWrite(jWriteLock);
            }
        }

        public AdaptiveByteBuf newBuffer() {
            AdaptiveByteBuf adaptiveByteBuf;
            if (this.handle == null) {
                adaptiveByteBuf = EVENT_LOOP_LOCAL_BUFFER_POOL.get();
            } else {
                AdaptiveByteBuf adaptiveByteBufPoll = this.bufferQueue.poll();
                if (adaptiveByteBufPoll == null) {
                    adaptiveByteBufPoll = new AdaptiveByteBuf(this.handle);
                }
                adaptiveByteBuf = adaptiveByteBufPoll;
            }
            adaptiveByteBuf.resetRefCnt();
            adaptiveByteBuf.discardMarks();
            return adaptiveByteBuf;
        }

        public boolean tryAllocate(int i, int i2, int i3, AdaptiveByteBuf adaptiveByteBuf) {
            StampedLock stampedLock = this.allocationLock;
            if (stampedLock == null) {
                return allocate(i, i2, i3, adaptiveByteBuf);
            }
            long jTryWriteLock = stampedLock.tryWriteLock();
            if (jTryWriteLock == 0) {
                return allocateWithoutLock(i, i3, adaptiveByteBuf);
            }
            try {
                return allocate(i, i2, i3, adaptiveByteBuf);
            } finally {
                this.allocationLock.unlockWrite(jTryWriteLock);
            }
        }

        public boolean trySetNextInLine(Chunk chunk) {
            AtomicReferenceFieldUpdater<Magazine, Chunk> atomicReferenceFieldUpdater = NEXT_IN_LINE;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, chunk)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    return false;
                }
            }
            return true;
        }

        public Magazine(AdaptivePoolingAllocator adaptivePoolingAllocator) {
            this(adaptivePoolingAllocator, true);
        }
    }

    @Override // io.netty.buffer.AdaptiveByteBufAllocator.AdaptiveAllocatorApi
    public ByteBuf allocate(int i, int i2) {
        return allocate(i, i2, Thread.currentThread(), null);
    }

    public void allocate(int i, int i2, AdaptiveByteBuf adaptiveByteBuf) {
        allocate(i, i2, Thread.currentThread(), adaptiveByteBuf);
    }
}
