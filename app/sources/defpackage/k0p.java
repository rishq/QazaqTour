package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0p {
    public static final j0p a;
    public static final vzo b;

    static {
        j0p j0pVar = new j0p((byte) 0);
        a = j0pVar;
        b = new vzo(y9a.b, 0, 0, 0, lbo.Horizontal, 0, 0, 0, gjk.r, new g1i((byte) 1), al6.J(h.b), j0pVar, e96.b(0, 0, 0, 0, 15));
    }

    public static final long a(vzo vzoVar, int i) {
        int i2 = vzoVar.c;
        int i3 = vzoVar.b;
        long j = ((long) i) * ((long) (i2 + i3));
        int i4 = -vzoVar.f;
        int i5 = vzoVar.d;
        long j2 = ((j + ((long) i4)) + ((long) i5)) - ((long) vzoVar.c);
        int iF = (int) (vzoVar.e == lbo.Horizontal ? vzoVar.f() >> 32 : vzoVar.f() & 4294967295L);
        long jD = j2 - ((long) (iF - ixr.d(vzoVar.n.V0(iF, i3, i4, i5), 0, iF)));
        if (jD < 0) {
            return 0L;
        }
        return jD;
    }

    public static final yp8 b(final int i, int i2, int i3, rk5 rk5Var, final Function0 function0) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        fzq fzqVar = yp8.H;
        fzq fzqVarH = oy2.H();
        boolean z2 = ((((i2 & 14) ^ 6) > 4 && ((wce) rk5Var).f(i)) || (i2 & 6) == 4) | ((((i2 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && ((wce) rk5Var).e(0.0f)) || (i2 & 48) == 32);
        if ((((i2 & 896) ^ 384) <= 256 || !((wce) rk5Var).h(function0)) && (i2 & 384) != 256) {
            z = false;
        }
        boolean z3 = z2 | z;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z3 || objO0 == qk5.a) {
            objO0 = new Function0() { // from class: i0p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new yp8(i, 0.0f, function0);
                }
            };
            wceVar.R0(objO0);
        }
        yp8 yp8Var = (yp8) al6.L0(objArr, fzqVarH, (Function0) objO0, wceVar, 0);
        ((nqw) yp8Var.v()).setValue(function0);
        return yp8Var;
    }
}
