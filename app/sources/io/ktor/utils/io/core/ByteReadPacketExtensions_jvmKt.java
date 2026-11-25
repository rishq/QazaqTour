package io.ktor.utils.io.core;

import defpackage.c8j;
import defpackage.em3;
import defpackage.k530;
import defpackage.obv;
import defpackage.ssw;
import defpackage.uhj;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u00020\t*\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ljava/nio/ByteBuffer;", "byteBuffer", "Lssw;", "ByteReadPacket", "(Ljava/nio/ByteBuffer;)Lssw;", "buffer", "", "readAvailable", "(Lssw;Ljava/nio/ByteBuffer;)I", "", "readFully", "(Lssw;Ljava/nio/ByteBuffer;)V", "Lkotlin/Function1;", "block", "read", "(Lssw;Lkotlin/jvm/functions/Function1;)V", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadPacketExtensions_jvmKt {
    public static final ssw ByteReadPacket(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        em3 em3Var = new em3();
        uhj.U(em3Var, byteBuffer);
        return em3Var;
    }

    public static final void read(ssw sswVar, Function1<? super ByteBuffer, Unit> function1) {
        sswVar.getClass();
        function1.getClass();
        em3 buffer = sswVar.getBuffer();
        if (buffer.x0()) {
            k530.l("Buffer is empty");
            return;
        }
        obv obvVar = buffer.b;
        obvVar.getClass();
        byte[] bArr = obvVar.a;
        int i = obvVar.b;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, obvVar.c - i);
        byteBufferWrap.getClass();
        function1.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i;
        if (iPosition != 0) {
            if (iPosition < 0) {
                k530.f("Returned negative read bytes count");
            } else if (iPosition <= obvVar.b()) {
                buffer.skip(iPosition);
            } else {
                k530.f("Returned too many bytes");
            }
        }
    }

    public static final int readAvailable(ssw sswVar, ByteBuffer byteBuffer) {
        sswVar.getClass();
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        c8j.Y(sswVar, byteBuffer);
        return iRemaining - byteBuffer.remaining();
    }

    public static final void readFully(ssw sswVar, ByteBuffer byteBuffer) {
        sswVar.getClass();
        byteBuffer.getClass();
        while (!sswVar.x0() && byteBuffer.hasRemaining()) {
            c8j.Y(sswVar, byteBuffer);
        }
    }
}
