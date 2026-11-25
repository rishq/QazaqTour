package io.ktor.utils.io.streams;

import defpackage.c2s;
import defpackage.c9o;
import defpackage.em3;
import defpackage.fbu;
import defpackage.k530;
import defpackage.kqv;
import defpackage.obv;
import defpackage.ptw;
import defpackage.ssw;
import defpackage.ung;
import defpackage.vaz;
import defpackage.waj;
import defpackage.ybh;
import defpackage.yeo;
import defpackage.zgw;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.SinkByteWriteChannelKt;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a*\u0010\n\u001a\u00020\t*\u00020\u00072\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\b\u000e¢\u0006\u0004\b\n\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0016\u001a\u00020\u0015*\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ljava/io/InputStream;", "Lssw;", "Lio/ktor/utils/io/core/Input;", "asInput", "(Ljava/io/InputStream;)Lssw;", "inputStream", "(Lssw;)Ljava/io/InputStream;", "Ljava/io/OutputStream;", "packet", "", "writePacket", "(Ljava/io/OutputStream;Lssw;)V", "Lkotlin/Function1;", "Lzgw;", "Lr5c;", "block", "(Ljava/io/OutputStream;Lkotlin/jvm/functions/Function1;)V", "", "min", "readPacketAtLeast", "(Ljava/io/InputStream;I)Lssw;", "Lio/ktor/utils/io/ByteWriteChannel;", "asByteWriteChannel", "(Ljava/io/OutputStream;)Lio/ktor/utils/io/ByteWriteChannel;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StreamsKt {
    public static final ByteWriteChannel asByteWriteChannel(OutputStream outputStream) {
        outputStream.getClass();
        int i = ybh.a;
        return SinkByteWriteChannelKt.asByteWriteChannel(new yeo(outputStream));
    }

    public static final ssw asInput(InputStream inputStream) {
        inputStream.getClass();
        int i = ybh.a;
        return new c2s(new ung(inputStream));
    }

    public static final InputStream inputStream(ssw sswVar) {
        ssw sswVar2;
        Function0 kqvVar;
        sswVar.getClass();
        if (sswVar instanceof c2s) {
            sswVar2 = sswVar;
            kqvVar = new c9o(sswVar2, c2s.class, "closed", "getClosed()Z", 0, (byte) 1);
        } else {
            sswVar2 = sswVar;
            if (!(sswVar2 instanceof em3)) {
                k530.a();
                return null;
            }
            kqvVar = new kqv((byte) 29);
        }
        return new ptw(kqvVar, sswVar2);
    }

    public static final ssw readPacketAtLeast(InputStream inputStream, int i) throws IOException {
        inputStream.getClass();
        em3 em3Var = new em3();
        obv obvVarF = em3Var.f(i);
        byte[] bArr = obvVarF.a;
        int i2 = obvVarF.c;
        int i3 = inputStream.read(bArr, i2, bArr.length - i2);
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 == i) {
            obvVarF.c += i3;
            em3Var.d += (long) i3;
            return em3Var;
        }
        if (i3 < 0 || i3 > obvVarF.a()) {
            vaz.k(obvVarF.a(), fbu.o(i3, "Invalid number of bytes written: ", ". Should be in 0.."));
            return null;
        }
        if (i3 != 0) {
            obvVarF.c += i3;
            em3Var.d += (long) i3;
            return em3Var;
        }
        if (waj.U(obvVarF)) {
            em3Var.c();
        }
        return em3Var;
    }

    public static /* synthetic */ ssw readPacketAtLeast$default(InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return readPacketAtLeast(inputStream, i);
    }

    public static final void writePacket(OutputStream outputStream, Function1<? super zgw, Unit> function1) {
        outputStream.getClass();
        function1.getClass();
        em3 em3Var = new em3();
        function1.invoke(em3Var);
        writePacket(outputStream, em3Var);
    }

    public static final void writePacket(OutputStream outputStream, ssw sswVar) {
        outputStream.getClass();
        sswVar.getClass();
        int i = ybh.a;
        sswVar.K(new yeo(outputStream));
    }
}
