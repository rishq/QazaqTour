package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q8g {
    public static final o7l a = phw.n(l7l.b, 24.0f);

    /* JADX WARN: Code duplicated, block: B:77:0x0136  */
    public static final void a(final b2p b2pVar, final String str, final o7l o7lVar, long j, rk5 rk5Var, final int i, final int i2) {
        final long j2;
        o7l o7lVarC;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1142959010);
        int i3 = (wceVar.j(b2pVar) ? 4 : 2) | i;
        byte b = 16;
        if ((i & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        long jC = j;
        int i4 = i3 | (((i2 & 8) == 0 && wceVar.g(jC)) ? 2048 : 1024);
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                if ((i2 & 8) != 0) {
                    i4 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                jC = vz4.c(((vz4) wceVar.n(wa6.a)).a, ((Number) wceVar.n(ka6.a)).floatValue());
                i4 &= -7169;
            }
            wceVar.x();
            boolean z = (((i4 & 7168) ^ 3072) > 2048 && wceVar.g(jC)) || (i4 & 3072) == 2048;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = l610.a(jC, vz4.j) ? null : new ee3(jC, 5);
                wceVar.R0(objO0);
            }
            wz4 wz4Var = (wz4) objO0;
            o7l o7lVar2 = l7l.b;
            if (str != null) {
                wceVar.F0(609219782);
                boolean z2 = (i4 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new zac(str, b);
                    wceVar.R0(objO1);
                }
                o7lVarC = yhv.c(o7lVar2, false, (Function1) objO1);
                wceVar.w(false);
            } else {
                wceVar.F0(609378564);
                wceVar.w(false);
                o7lVarC = o7lVar2;
            }
            if (bhw.b(b2pVar.g(), 9205357640488583168L)) {
                o7lVar2 = a;
            } else {
                long jG = b2pVar.g();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jG >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jG & 4294967295L)))) {
                    o7lVar2 = a;
                }
            }
            j2 = jC;
            rj3.a(al6.w0(o7lVar.d(o7lVar2), b2pVar, null, ofj.h, 0.0f, wz4Var, 22).d(o7lVarC), wceVar, 0);
        } else {
            wceVar.w0();
            j2 = jC;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: p8g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q8g.a(b2pVar, str, o7lVar, j2, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
