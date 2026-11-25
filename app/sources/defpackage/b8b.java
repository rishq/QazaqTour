package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b8b {
    public static final void a(final xq1 xq1Var, final q3c q3cVar, final int i, final vi7 vi7Var, rk5 rk5Var, final int i2) {
        int i3;
        final vi7 vi7Var2;
        int i4;
        wce wceVar;
        f6s f6sVarE;
        Function2 function2;
        xq1Var.getClass();
        q3cVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(53024529);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(xq1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(q3cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.f(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            vi7Var2 = vi7Var;
            i3 |= wceVar2.j(vi7Var2) ? 2048 : 1024;
        } else {
            vi7Var2 = vi7Var;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            if (xq1Var.b.c() || ((Boolean) uhlVar.getValue()).booleanValue()) {
                i4 = i;
                ks ksVarL = doj.L(null, wceVar2, 1);
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = isg.y(h.b, wceVar2);
                    wceVar2.R0(objO1);
                }
                to6 to6Var = (to6) objO1;
                long jB = ((i2i) ((e430) wceVar2.n(lm5.u))).b();
                WeakHashMap weakHashMap = p530.x;
                float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
                float fB0 = cn1.b0(wceVar2, i4) + Math.max(175, SyslogConstants.LOG_LOCAL6);
                uhl uhlVarU = hvo.u(q3cVar.e.f, wceVar2, 0);
                uhl uhlVarU2 = hvo.u(q3cVar.R2, wceVar2, 0);
                boolean zG = wceVar2.g(jB);
                Object objO2 = wceVar2.o0();
                if (zG || objO2 == pk5Var) {
                    objO2 = new wgo(jB);
                    wceVar2.R0(objO2);
                }
                fwq fwqVar = new fwq(false, false, false, pav.Inherit, false);
                gh5 gh5VarK = szr.K(166525107, wceVar2, new y7b(xq1Var, to6Var, q3cVar, ksVarL, vi7Var, fA, fB0, uhlVarU, uhlVarU2, uhlVar));
                wceVar = wceVar2;
                o81.a((wgo) objO2, null, fwqVar, gh5VarK, wceVar, 3456, 2);
            } else {
                f6sVarE = wceVar2.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 0;
                function2 = new Function2() { // from class: x7b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b2 = b;
                        int i5 = i2;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                b8b.a(xq1Var, q3cVar, i, vi7Var2, (rk5) obj, p45.i0(i5 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                b8b.a(xq1Var, q3cVar, i, vi7Var2, (rk5) obj, p45.i0(i5 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            }
            f6sVarE.d = function2;
        }
        i4 = i;
        wceVar = wceVar2;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            final int i5 = i4;
            function2 = new Function2() { // from class: x7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b2;
                    int i6 = i2;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            b8b.a(xq1Var, q3cVar, i5, vi7Var, (rk5) obj, p45.i0(i6 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            b8b.a(xq1Var, q3cVar, i5, vi7Var, (rk5) obj, p45.i0(i6 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }
}
