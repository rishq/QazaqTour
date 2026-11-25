package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ljm {
    public static final void a(bs bsVar, final npm npmVar, final t1m t1mVar, final jom jomVar, final p90 p90Var, final p1a p1aVar, final kpl kplVar, final lwl lwlVar, final boolean z, final boolean z2, final boolean z3, final dpm dpmVar, final t6m t6mVar, final Function1 function1, final Function1 function2, final Function1 function3, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar;
        bs bsVar2;
        npmVar.getClass();
        t1mVar.getClass();
        jomVar.getClass();
        p90Var.getClass();
        p1aVar.getClass();
        kplVar.getClass();
        lwlVar.getClass();
        t6mVar.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1524743724);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(bsVar) : wceVar2.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(npmVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.f(t1mVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(jomVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(p90Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= wceVar2.h(p1aVar) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= wceVar2.h(kplVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= (i & 16777216) == 0 ? wceVar2.h(lwlVar) : wceVar2.j(lwlVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar2.i(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar2.i(z2) ? 536870912 : 268435456;
        }
        int i3 = i2;
        char c = wceVar2.i(z3) ? (char) 4 : (char) 2;
        char c2 = 16;
        if (wceVar2.h(dpmVar)) {
            c2 = ' ';
        }
        if (wceVar2.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (74899 & (((((c2 | c) | (wceVar2.h(t6mVar) ? (char) 256 : (char) 128)) | (wceVar2.j(function1) ? (char) 2048 : (char) 1024)) | (wceVar2.j(function2) ? (char) 16384 : (char) 8192)) | (wceVar2.j(function3) ? (char) 0 : (char) 0))) == 74898) ? false : true)) {
            bsVar.a(null, szr.K(2125146250, wceVar2, new psi(jomVar, function2, npmVar, (byte) 18)), null, null, szr.K(1577041294, wceVar2, new sn(npmVar, z2, t1mVar, z3, dpmVar, function2, function3)), wceVar2, 1573248 | ((i3 << 21) & 29360128), 59);
            bsVar.d(null, null, null, null, szr.K(-1323849982, wceVar2, new yfm(p1aVar, t6mVar, function2)), wceVar2, 24576 | ((i3 << 15) & 458752), 15);
            bsVar2 = bsVar;
            wceVar = wceVar2;
            bsVar2.b(cpm.b(wceVar2), szr.K(1704377388, wceVar, new jjm(npmVar, jomVar, p90Var, z, kplVar, lwlVar, t1mVar, t6mVar, function1, function2)), wceVar, ((i3 << 9) & 7168) | 384);
        } else {
            wceVar = wceVar2;
            bsVar2 = bsVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final bs bsVar3 = bsVar2;
            f6sVarE.d = new Function2() { // from class: kjm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    ljm.a(bsVar3, npmVar, t1mVar, jomVar, p90Var, p1aVar, kplVar, lwlVar, z, z2, z3, dpmVar, t6mVar, function1, function2, function3, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }
}
