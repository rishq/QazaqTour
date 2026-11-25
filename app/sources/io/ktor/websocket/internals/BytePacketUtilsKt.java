package io.ktor.websocket.internals;

import defpackage.d8j;
import defpackage.em3;
import defpackage.obv;
import defpackage.ssw;
import io.ktor.utils.io.core.ByteReadPacketKt;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lssw;", "", "data", "", "endsWith", "(Lssw;[B)Z", "ktor-websockets"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BytePacketUtilsKt {
    public static final boolean endsWith(ssw sswVar, byte[] bArr) {
        sswVar.getClass();
        bArr.getClass();
        em3 buffer = sswVar.getBuffer();
        em3 em3Var = new em3();
        if (buffer.d != 0) {
            obv obvVar = buffer.b;
            obvVar.getClass();
            obv obvVarF = obvVar.f();
            em3Var.b = obvVarF;
            em3Var.c = obvVarF;
            for (obv obvVar2 = obvVar.f; obvVar2 != null; obvVar2 = obvVar2.f) {
                obv obvVar3 = em3Var.c;
                obvVar3.getClass();
                obv obvVarF2 = obvVar2.f();
                obvVar3.e(obvVarF2);
                em3Var.c = obvVarF2;
            }
            em3Var.d = buffer.d;
        }
        ByteReadPacketKt.discard(em3Var, ByteReadPacketKt.getRemaining(em3Var) - ((long) bArr.length));
        return Arrays.equals(d8j.P(em3Var, -1), bArr);
    }
}
