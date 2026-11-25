package io.ktor.utils.io.core.internal;

import defpackage.em3;
import defpackage.fbu;
import defpackage.k530;
import defpackage.obv;
import defpackage.vaz;
import defpackage.waj;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a-\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lem3;", "", "min", "Lkotlin/Function1;", "Ljava/nio/ByteBuffer;", "", "block", "writeDirect", "(Lem3;ILkotlin/jvm/functions/Function1;)V", "readDirect", "(Lem3;Lkotlin/jvm/functions/Function1;)V", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChunkBufferJvmKt {
    public static final void readDirect(em3 em3Var, Function1<? super ByteBuffer, Unit> function1) {
        em3Var.getClass();
        function1.getClass();
        if (em3Var.x0()) {
            k530.l("Buffer is empty");
            return;
        }
        obv obvVar = em3Var.b;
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
                em3Var.skip(iPosition);
            } else {
                k530.f("Returned too many bytes");
            }
        }
    }

    public static final void writeDirect(em3 em3Var, int i, Function1<? super ByteBuffer, Unit> function1) {
        em3Var.getClass();
        function1.getClass();
        obv obvVarF = em3Var.f(i);
        byte[] bArr = obvVarF.a;
        int i2 = obvVarF.c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i2, bArr.length - i2);
        byteBufferWrap.getClass();
        function1.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i2;
        if (iPosition == i) {
            obvVarF.c += iPosition;
            em3Var.d += (long) iPosition;
            return;
        }
        if (iPosition < 0 || iPosition > obvVarF.a()) {
            vaz.k(obvVarF.a(), fbu.o(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
        } else if (iPosition != 0) {
            obvVarF.c += iPosition;
            em3Var.d += (long) iPosition;
        } else if (waj.U(obvVarF)) {
            em3Var.c();
        }
    }
}
