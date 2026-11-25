package io.ktor.utils.io.core;

import com.mapbox.maps.MapboxMap;
import defpackage.c2s;
import defpackage.d8j;
import defpackage.em3;
import defpackage.sm30;
import defpackage.ssw;
import defpackage.v39;
import defpackage.zgw;
import io.ktor.http.ContentType;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\r\u001a\u0019\u0010\u000f\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0014\u001a\u00020\u0013*\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0016*\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001e\u001a\u00020\u001d*\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010 \u001a\u00020\u001d*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b \u0010!\u001a+\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"*\u00020\u00052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b$\u0010%\u001a+\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"*\u00020&2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b$\u0010'\u001a\u0013\u0010(\u001a\u00020\u001d*\u00020\u0005H\u0007¢\u0006\u0004\b(\u0010)\"\u0017\u0010*\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u001b\u00101\u001a\u00020\u0016*\u00020\u00058F¢\u0006\f\u0012\u0004\b0\u0010)\u001a\u0004\b.\u0010/*\u001a\b\u0007\u0010\u0006\"\u00020\u00052\u00020\u0005B\f\b2\u0012\b\b3\u0012\u0004\b\b(4¨\u00065"}, d2 = {"", "array", "", MapboxMap.QFE_OFFSET, "length", "Lssw;", "ByteReadPacket", "([BII)Lssw;", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "Lem3;", "Sink", "(Lio/ktor/utils/io/pool/ObjectPool;)Lem3;", "()Lem3;", "out", "readAvailable", "(Lssw;Lem3;)I", "copy", "(Lssw;)Lssw;", "", "readShortLittleEndian", "(Lssw;)S", "", "count", "discard", "(Lssw;J)J", "Lkotlin/Function1;", "", "block", "", "takeWhile", "(Lssw;Lkotlin/jvm/functions/Function1;)V", "readFully", "(Lssw;[BII)V", "T", "function", "preview", "(Lssw;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lzgw;", "(Lzgw;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "release", "(Lssw;)V", "ByteReadPacketEmpty", "Lssw;", "getByteReadPacketEmpty", "()Lssw;", "getRemaining", "(Lssw;)J", "getRemaining$annotations", "remaining", "Lv39;", ContentType.Message.TYPE, "Use Source instead", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadPacketKt {
    private static final ssw ByteReadPacketEmpty = new em3();

    public static final ssw ByteReadPacket(byte[] bArr, int i, int i2) {
        bArr.getClass();
        em3 em3Var = new em3();
        em3Var.write(bArr, i, i2 + i);
        return em3Var;
    }

    public static /* synthetic */ ssw ByteReadPacket$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return ByteReadPacket(bArr, i, i2);
    }

    @v39
    public static final em3 Sink(ObjectPool<?> objectPool) {
        objectPool.getClass();
        return new em3();
    }

    @v39
    public static final ssw copy(ssw sswVar) {
        sswVar.getClass();
        return sswVar.peek();
    }

    public static final long discard(ssw sswVar, long j) {
        sswVar.getClass();
        sswVar.request(j);
        long jMin = Math.min(j, getRemaining(sswVar));
        sswVar.getBuffer().skip(jMin);
        return jMin;
    }

    public static /* synthetic */ long discard$default(ssw sswVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        return discard(sswVar, j);
    }

    public static final ssw getByteReadPacketEmpty() {
        return ByteReadPacketEmpty;
    }

    public static final long getRemaining(ssw sswVar) {
        sswVar.getClass();
        return sswVar.getBuffer().d;
    }

    public static final <T> T preview(ssw sswVar, Function1<? super ssw, ? extends T> function1) {
        sswVar.getClass();
        function1.getClass();
        c2s c2sVarPeek = sswVar.getBuffer().peek();
        try {
            T t = (T) function1.invoke(c2sVarPeek);
            sm30.p(c2sVarPeek, null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(c2sVarPeek, th);
                throw th2;
            }
        }
    }

    public static final int readAvailable(ssw sswVar, em3 em3Var) {
        sswVar.getClass();
        em3Var.getClass();
        long j = sswVar.getBuffer().d;
        em3Var.V(sswVar);
        return (int) j;
    }

    public static final void readFully(ssw sswVar, byte[] bArr, int i, int i2) {
        sswVar.getClass();
        bArr.getClass();
        d8j.Q(sswVar, bArr, i, i2 + i);
    }

    public static /* synthetic */ void readFully$default(ssw sswVar, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        readFully(sswVar, bArr, i, i2);
    }

    public static final short readShortLittleEndian(ssw sswVar) {
        sswVar.getClass();
        em3 buffer = sswVar.getBuffer();
        buffer.getClass();
        return Short.reverseBytes(buffer.readShort());
    }

    @v39
    public static final void release(ssw sswVar) throws Exception {
        sswVar.getClass();
        sswVar.close();
    }

    public static final void takeWhile(ssw sswVar, Function1<? super em3, Boolean> function1) {
        sswVar.getClass();
        function1.getClass();
        while (!sswVar.x0() && ((Boolean) function1.invoke(sswVar.getBuffer())).booleanValue()) {
        }
    }

    @v39
    public static final em3 Sink() {
        return new em3();
    }

    @v39
    public static /* synthetic */ void ByteReadPacket$annotations() {
    }

    public static /* synthetic */ void getRemaining$annotations(ssw sswVar) {
    }

    public static final <T> T preview(zgw zgwVar, Function1<? super ssw, ? extends T> function1) {
        zgwVar.getClass();
        function1.getClass();
        c2s c2sVarPeek = zgwVar.getBuffer().peek();
        try {
            T t = (T) function1.invoke(c2sVarPeek);
            sm30.p(c2sVarPeek, null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(c2sVarPeek, th);
                throw th2;
            }
        }
    }
}
