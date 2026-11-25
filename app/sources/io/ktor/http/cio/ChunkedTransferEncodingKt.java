package io.ktor.http.cio;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.v39;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.z0f;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.ReaderScope;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.core.StringsKt;
import io.ktor.utils.io.pool.DefaultPool;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\b\u001a\u001f\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t\u001a \u0010\u0005\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0005\u0010\r\u001a!\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014\u001a \u0010\u0013\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0013\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\f*\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a,\u0010\u001d\u001a\u00020\u001a*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010\u001f\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u0014\u0010!\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 \"\u001e\u0010%\u001a\f\u0012\b\u0012\u00060#j\u0002`$0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010(\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)\"\u0014\u0010*\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+\"\u0014\u0010,\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+*\n\u0010-\"\u00020\u00032\u00020\u0003*\n\u0010.\"\u00020\u00112\u00020\u0011¨\u0006/"}, d2 = {"Lto6;", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/WriterJob;", "Lio/ktor/http/cio/DecoderJob;", "decodeChunked", "(Lto6;Lio/ktor/utils/io/ByteReadChannel;)Lio/ktor/utils/io/WriterJob;", "", "contentLength", "(Lto6;Lio/ktor/utils/io/ByteReadChannel;J)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteWriteChannel;", "out", "", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "output", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/http/cio/EncoderJob;", "encodeChunked", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ReaderJob;", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rethrowCloseCause", "(Lio/ktor/utils/io/ByteReadChannel;)V", "", "memory", "", "startIndex", "endIndex", "writeChunk", "(Lio/ktor/utils/io/ByteWriteChannel;[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_CHUNK_SIZE_LENGTH", "I", "CHUNK_BUFFER_POOL_SIZE", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "ChunkSizeBufferPool", "Lio/ktor/utils/io/pool/ObjectPool;", "", "CrLfShort", "S", "CrLf", "[B", "LastChunkBytes", "DecoderJob", "EncoderJob", "ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChunkedTransferEncodingKt {
    private static final int CHUNK_BUFFER_POOL_SIZE = 2048;
    private static final short CrLfShort = 3338;
    private static final int MAX_CHUNK_SIZE_LENGTH = 128;
    private static final ObjectPool<StringBuilder> ChunkSizeBufferPool = new DefaultPool<StringBuilder>() { // from class: io.ktor.http.cio.ChunkedTransferEncodingKt$ChunkSizeBufferPool$1
        @Override // io.ktor.utils.io.pool.DefaultPool
        public StringBuilder clearInstance(StringBuilder instance) {
            instance.getClass();
            instance.setLength(0);
            return instance;
        }

        @Override // io.ktor.utils.io.pool.DefaultPool
        public StringBuilder produceInstance() {
            return new StringBuilder(128);
        }
    };
    private static final byte[] CrLf = StringsKt.toByteArray$default(ServerSentEventKt.END_OF_LINE, null, 1, null);
    private static final byte[] LastChunkBytes = StringsKt.toByteArray$default("0\r\n\r\n", null, 1, null);

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1", f = "ChunkedTransferEncoding.kt", l = {54}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteReadChannel $input;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ByteReadChannel byteReadChannel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                WriterScope writerScope = (WriterScope) this.L$0;
                ByteReadChannel byteReadChannel = this.$input;
                ByteWriteChannel channel = writerScope.getChannel();
                this.label = 1;
                if (ChunkedTransferEncodingKt.decodeChunked(byteReadChannel, channel, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {SyslogConstants.LOG_CRON, 81, 82, 87, 101, 101}, m = "decodeChunked")
    public static final class AnonymousClass2 extends yk6 {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ChunkedTransferEncodingKt.decodeChunked((ByteReadChannel) null, (ByteWriteChannel) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1", f = "ChunkedTransferEncoding.kt", l = {122}, m = "invokeSuspend")
    public static final class C03841 extends lwx implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteWriteChannel $output;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03841(ByteWriteChannel byteWriteChannel, Continuation<? super C03841> continuation) {
            super(2, continuation);
            this.$output = byteWriteChannel;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03841 c03841 = new C03841(this.$output, continuation);
            c03841.L$0 = obj;
            return c03841;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((C03841) create(readerScope, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ReaderScope readerScope = (ReaderScope) this.L$0;
                ByteWriteChannel byteWriteChannel = this.$output;
                ByteReadChannel channel = readerScope.getChannel();
                this.label = 1;
                if (ChunkedTransferEncodingKt.encodeChunked(byteWriteChannel, channel, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {175, 135, 140, 146, 146}, m = "encodeChunked")
    public static final class C03852 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C03852(Continuation<? super C03852> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ChunkedTransferEncodingKt.encodeChunked(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$writeChunk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {164, 165, 167, SyslogConstants.LOG_LOCAL5, 169}, m = "writeChunk")
    public static final class C03861 extends yk6 {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03861(Continuation<? super C03861> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ChunkedTransferEncodingKt.writeChunk(null, null, 0, 0, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:15:0x004b, B:34:0x00cc, B:36:0x00d4, B:38:0x00da, B:40:0x00e0, B:47:0x00f7, B:51:0x010e, B:54:0x0123, B:56:0x012c, B:44:0x00ed, B:74:0x019a, B:75:0x01a1, B:21:0x006a, B:24:0x0081, B:27:0x0097), top: B:89:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00da A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:15:0x004b, B:34:0x00cc, B:36:0x00d4, B:38:0x00da, B:40:0x00e0, B:47:0x00f7, B:51:0x010e, B:54:0x0123, B:56:0x012c, B:44:0x00ed, B:74:0x019a, B:75:0x01a1, B:21:0x006a, B:24:0x0081, B:27:0x0097), top: B:89:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:15:0x004b, B:34:0x00cc, B:36:0x00d4, B:38:0x00da, B:40:0x00e0, B:47:0x00f7, B:51:0x010e, B:54:0x0123, B:56:0x012c, B:44:0x00ed, B:74:0x019a, B:75:0x01a1, B:21:0x006a, B:24:0x0081, B:27:0x0097), top: B:89:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:15:0x004b, B:34:0x00cc, B:36:0x00d4, B:38:0x00da, B:40:0x00e0, B:47:0x00f7, B:51:0x010e, B:54:0x0123, B:56:0x012c, B:44:0x00ed, B:74:0x019a, B:75:0x01a1, B:21:0x006a, B:24:0x0081, B:27:0x0097), top: B:89:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:15:0x004b, B:34:0x00cc, B:36:0x00d4, B:38:0x00da, B:40:0x00e0, B:47:0x00f7, B:51:0x010e, B:54:0x0123, B:56:0x012c, B:44:0x00ed, B:74:0x019a, B:75:0x01a1, B:21:0x006a, B:24:0x0081, B:27:0x0097), top: B:89:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    /* JADX WARN: Code duplicated, block: B:54:0x0123 A[Catch: all -> 0x0057, PHI: r1 r3 r10 r12 r14 r15 r17
  0x0123: PHI (r1v9 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2) = 
  (r1v2 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2)
  (r1v10 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2)
 binds: [B:22:0x006d, B:52:0x011f] A[DONT_GENERATE, DONT_INLINE]
  0x0123: PHI (r3v12 ??) = (r3v27 ??), (r3v28 ??) binds: [B:22:0x006d, B:52:0x011f] A[DONT_GENERATE, DONT_INLINE]
  0x0123: PHI (r10v6 long) = (r10v3 long), (r10v7 long) binds: [B:22:0x006d, B:52:0x011f] A[DONT_GENERATE, DONT_INLINE]
  0x0123: PHI (r12v6 long) = (r12v4 long), (r12v9 long) binds: [B:22:0x006d, B:52:0x011f] A[DONT_GENERATE, DONT_INLINE]
  0x0123: PHI (r14v9 io.ktor.utils.io.ByteWriteChannel) = (r14v7 io.ktor.utils.io.ByteWriteChannel), (r14v10 io.ktor.utils.io.ByteWriteChannel) binds: [B:22:0x006d, B:52:0x011f] A[DONT_GENERATE, DONT_INLINE]
  0x0123: PHI (r15v5 io.ktor.utils.io.ByteReadChannel) = (r15v3 io.ktor.utils.io.ByteReadChannel), (r15v6 io.ktor.utils.io.ByteReadChannel) binds: [B:22:0x006d, B:52:0x011f] A[DONT_GENERATE, DONT_INLINE]
  0x0123: PHI (r17v3 long) = (r17v1 long), (r17v4 long) binds: [B:22:0x006d, B:52:0x011f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0057, blocks: (B:15:0x004b, B:34:0x00cc, B:36:0x00d4, B:38:0x00da, B:40:0x00e0, B:47:0x00f7, B:51:0x010e, B:54:0x0123, B:56:0x012c, B:44:0x00ed, B:74:0x019a, B:75:0x01a1, B:21:0x006a, B:24:0x0081, B:27:0x0097), top: B:89:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:0x015f A[Catch: all -> 0x0179, TryCatch #1 {all -> 0x0179, blocks: (B:60:0x0157, B:62:0x015f, B:30:0x00ae, B:68:0x0171, B:69:0x0178, B:72:0x017e, B:73:0x0199), top: B:91:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0165  */
    /* JADX WARN: Code duplicated, block: B:66:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x016d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0171 A[Catch: all -> 0x0179, TryCatch #1 {all -> 0x0179, blocks: (B:60:0x0157, B:62:0x015f, B:30:0x00ae, B:68:0x0171, B:69:0x0178, B:72:0x017e, B:73:0x0199), top: B:91:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x017e A[Catch: all -> 0x0179, TryCatch #1 {all -> 0x0179, blocks: (B:60:0x0157, B:62:0x015f, B:30:0x00ae, B:68:0x0171, B:69:0x0178, B:72:0x017e, B:73:0x0199), top: B:91:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x019a A[Catch: all -> 0x0057, TRY_ENTER, TryCatch #0 {all -> 0x0057, blocks: (B:15:0x004b, B:34:0x00cc, B:36:0x00d4, B:38:0x00da, B:40:0x00e0, B:47:0x00f7, B:51:0x010e, B:54:0x0123, B:56:0x012c, B:44:0x00ed, B:74:0x019a, B:75:0x01a1, B:21:0x006a, B:24:0x0081, B:27:0x0097), top: B:89:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Appendable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Appendable, java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.CharSequence, java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x014b -> B:17:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object decodeChunked(io.ktor.utils.io.ByteReadChannel r22, io.ktor.utils.io.ByteWriteChannel r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.decodeChunked(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[LOOP:0: B:104:0x0096->B:124:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac A[Catch: all -> 0x00cb, TRY_LEAVE, TryCatch #6 {all -> 0x00cb, blocks: (B:37:0x009c, B:39:0x00a2, B:41:0x00ac), top: B:116:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9 A[Catch: all -> 0x0158, TryCatch #3 {all -> 0x0158, blocks: (B:50:0x00d3, B:52:0x00d9, B:54:0x00ec, B:56:0x00f9, B:58:0x0105, B:78:0x015a, B:79:0x0161), top: B:110:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec A[Catch: all -> 0x0158, TryCatch #3 {all -> 0x0158, blocks: (B:50:0x00d3, B:52:0x00d9, B:54:0x00ec, B:56:0x00f9, B:58:0x0105, B:78:0x015a, B:79:0x0161), top: B:110:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[Catch: all -> 0x0158, TryCatch #3 {all -> 0x0158, blocks: (B:50:0x00d3, B:52:0x00d9, B:54:0x00ec, B:56:0x00f9, B:58:0x0105, B:78:0x015a, B:79:0x0161), top: B:110:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0105 A[Catch: all -> 0x0158, TRY_LEAVE, TryCatch #3 {all -> 0x0158, blocks: (B:50:0x00d3, B:52:0x00d9, B:54:0x00ec, B:56:0x00f9, B:58:0x0105, B:78:0x015a, B:79:0x0161), top: B:110:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0132  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134 A[Catch: all -> 0x013f, TryCatch #8 {all -> 0x013f, blocks: (B:63:0x0126, B:66:0x0134, B:68:0x013a, B:71:0x0143, B:72:0x014a, B:73:0x014b, B:74:0x0152), top: B:120:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013a A[Catch: all -> 0x013f, TryCatch #8 {all -> 0x013f, blocks: (B:63:0x0126, B:66:0x0134, B:68:0x013a, B:71:0x0143, B:72:0x014a, B:73:0x014b, B:74:0x0152), top: B:120:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0143 A[Catch: all -> 0x013f, TryCatch #8 {all -> 0x013f, blocks: (B:63:0x0126, B:66:0x0134, B:68:0x013a, B:71:0x0143, B:72:0x014a, B:73:0x014b, B:74:0x0152), top: B:120:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x014b A[Catch: all -> 0x013f, TryCatch #8 {all -> 0x013f, blocks: (B:63:0x0126, B:66:0x0134, B:68:0x013a, B:71:0x0143, B:72:0x014a, B:73:0x014b, B:74:0x0152), top: B:120:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x015a A[Catch: all -> 0x0158, TRY_ENTER, TryCatch #3 {all -> 0x0158, blocks: (B:50:0x00d3, B:52:0x00d9, B:54:0x00ec, B:56:0x00f9, B:58:0x0105, B:78:0x015a, B:79:0x0161), top: B:110:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x0162  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00f9 -> B:120:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x011b -> B:62:0x0122). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0162 -> B:104:0x0096). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:71:0x0143
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object encodeChunked(io.ktor.utils.io.ByteWriteChannel r20, io.ktor.utils.io.ByteReadChannel r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.encodeChunked(io.ktor.utils.io.ByteWriteChannel, io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void rethrowCloseCause(ByteReadChannel byteReadChannel) throws Throwable {
        Throwable closedCause = byteReadChannel instanceof ByteChannel ? ((ByteChannel) byteReadChannel).getClosedCause() : null;
        if (closedCause != null) {
            throw closedCause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0053 A[PHI: r11 r12
  0x0053: PHI (r11v4 int) = (r11v3 int), (r11v10 int) binds: [B:32:0x00bd, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0053: PHI (r12v4 io.ktor.utils.io.ByteWriteChannel) = (r12v3 io.ktor.utils.io.ByteWriteChannel), (r12v16 io.ktor.utils.io.ByteWriteChannel) binds: [B:32:0x00bd, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00de, code lost:
    
        if (r12.flush(r5) == r0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writeChunk(io.ktor.utils.io.ByteWriteChannel r11, byte[] r12, int r13, int r14, kotlin.coroutines.Continuation<? super java.lang.Integer> r15) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.writeChunk(io.ktor.utils.io.ByteWriteChannel, byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ReaderJob encodeChunked(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext) {
        byteWriteChannel.getClass();
        coroutineContext.getClass();
        return ByteReadChannelOperationsKt.reader((to6) z0f.b, coroutineContext, false, (Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object>) new C03841(byteWriteChannel, null));
    }

    public static final WriterJob decodeChunked(to6 to6Var, ByteReadChannel byteReadChannel, long j) {
        to6Var.getClass();
        byteReadChannel.getClass();
        return ByteWriteChannelOperationsKt.writer$default(to6Var, to6Var.getCoroutineContext(), false, (Function2) new AnonymousClass1(byteReadChannel, null), 2, (Object) null);
    }

    @v39
    public static final WriterJob decodeChunked(to6 to6Var, ByteReadChannel byteReadChannel) {
        to6Var.getClass();
        byteReadChannel.getClass();
        return decodeChunked(to6Var, byteReadChannel, -1L);
    }
}
