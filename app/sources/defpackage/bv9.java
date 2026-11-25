package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.util.date.GMTDateParser;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bv9 implements egh {
    public static final bv9 a = new bv9();
    public static final i5r b = new i5r("kotlin.time.Duration", e5r.C);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        vu9 vu9Var = wu9.c;
        String strB = xh8Var.B();
        vu9Var.getClass();
        strB.getClass();
        try {
            long jN0 = bb20.n0(strB);
            if (wu9.d(jN0, wu9.f)) {
                throw new IllegalStateException("invariant failed");
            }
            return new wu9(jN0);
        } catch (IllegalArgumentException e) {
            bwm.q(d6e.B("Invalid ISO duration string format: '", strB, "'."), e);
            return null;
        }
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        long j = ((wu9) obj).b;
        vu9 vu9Var = wu9.c;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append(CoreConstants.DASH_CHAR);
        }
        sb.append("PT");
        long jS = j < 0 ? wu9.s(j) : j;
        long jQ = wu9.q(jS, cv9.HOURS);
        int iG = wu9.g(jS);
        int i = wu9.i(jS);
        int iH = wu9.h(jS);
        if (wu9.k(j)) {
            jQ = 9999999999999L;
        }
        boolean z = false;
        boolean z2 = jQ != 0;
        boolean z3 = (i == 0 && iH == 0) ? false : true;
        if (iG != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jQ);
            sb.append('H');
        }
        if (z) {
            sb.append(iG);
            sb.append(GMTDateParser.MONTH);
        }
        if (z3 || (!z2 && !z)) {
            wu9.b(sb, i, iH, 9, "S", true);
        }
        taaVar.G(sb.toString());
    }
}
