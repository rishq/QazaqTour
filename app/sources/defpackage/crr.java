package defpackage;

import android.app.Activity;
import ch.qos.logback.classic.Level;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeActivity;
import java.time.Instant;
import java.time.ZoneId;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class crr {
    public final xpu a;
    public final fa b;
    public final zt9 c;
    public final to6 d;
    public final io6 e;
    public final tfj f;
    public final aqr g;

    public crr(ypu ypuVar, xpu xpuVar, fa faVar, zt9 zt9Var, to6 to6Var, io6 io6Var, tfj tfjVar, aqr aqrVar) {
        faVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        tfjVar.getClass();
        aqrVar.getClass();
        this.a = xpuVar;
        this.b = faVar;
        this.c = zt9Var;
        this.d = to6Var;
        this.e = io6Var;
        this.f = tfjVar;
        this.g = aqrVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Activity activity, psr psrVar, w5a w5aVar, y20 y20Var, yk6 yk6Var) {
        arr arrVar;
        Object objB;
        if (yk6Var instanceof arr) {
            arrVar = (arr) yk6Var;
            int i = arrVar.m;
            if ((i & Level.ALL_INT) != 0) {
                arrVar.m = i - Level.ALL_INT;
            } else {
                arrVar = new arr(this, yk6Var);
            }
        } else {
            arrVar = new arr(this, yk6Var);
        }
        Object obj = arrVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = arrVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.b(this.f, "PurchaseResultListenerImpl", "Purchase result: " + psrVar, null, 12);
            if (psrVar instanceof osr) {
                activity.getClass();
                int i3 = PlusWelcomeActivity.c;
                activity.startActivity(nv5.t(activity, null));
            } else {
                boolean z = psrVar instanceof nsr;
                xpu xpuVar = this.a;
                if (z) {
                    xpuVar.i(activity, xpuVar.f(((nsr) psrVar).a, activity), new kqv((byte) 20));
                } else if (psrVar instanceof lsr) {
                    lsr lsrVar = (lsr) psrVar;
                    arrVar.h = lsrVar;
                    arrVar.i = w5aVar;
                    arrVar.j = y20Var;
                    arrVar.m = 1;
                    if (lsrVar.equals(isr.a)) {
                        xpuVar.i(activity, ii10.INSTANCE, new w8r(this, (byte) 5));
                        objB = Unit.a;
                    } else if (lsrVar.equals(ksr.a)) {
                        objB = b(activity, ji10.INSTANCE, w5aVar, arrVar);
                        if (objB != obj2) {
                            objB = Unit.a;
                        }
                    } else {
                        if (!(lsrVar instanceof jsr)) {
                            k530.a();
                            return null;
                        }
                        objB = b(activity, ((jsr) lsrVar).a ? xi10.INSTANCE : fi10.INSTANCE, w5aVar, arrVar);
                        if (objB != obj2) {
                            objB = Unit.a;
                        }
                    }
                    if (objB == obj2) {
                        return obj2;
                    }
                } else if (!Intrinsics.f(psrVar, msr.a)) {
                    k530.a();
                    return null;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y20Var = arrVar.j;
            w5aVar = arrVar.i;
            lsr lsrVar2 = arrVar.h;
            hzg.W(obj);
            psrVar = lsrVar2;
        }
        Unit unit = Unit.a;
        aqr aqrVar = this.g;
        hz0 hz0Var = aqrVar.a;
        s9 s9Var = aqrVar.c;
        psrVar.getClass();
        y20Var.getClass();
        w5aVar.getClass();
        if (psrVar instanceof osr) {
            yqr yqrVar = ((osr) psrVar).a;
            String strI = s9j.I(y20Var);
            y20.Companion.getClass();
            mq0 mq0VarB = s9j.B(b20.b(y20Var));
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            long jP = ws10Var.p();
            qh0 analyticsEnum = w5aVar.getAnalyticsEnum();
            String str = yqrVar.c;
            String string = Instant.ofEpochMilli(yqrVar.d).atZone(ZoneId.of("GMT")).toString();
            string.getClass();
            hz0Var.b(new i5a(strI, analyticsEnum, str, mq0VarB, string, yqrVar.a, String.valueOf(jP)));
        } else if (psrVar instanceof nsr) {
            sqr sqrVar = ((nsr) psrVar).a;
            String strI2 = s9j.I(y20Var);
            y20.Companion.getClass();
            r20 r20VarB = b20.b(y20Var);
            ws10 ws10Var2 = s9Var.a.k;
            ws10Var2.getClass();
            vqr vqrVarP = s9j.P(sqrVar, ws10Var2.p(), strI2, oq0.UpsellScreen, s9j.B(r20VarB));
            hz0Var.b(new h5a(vqrVarP.a, w5aVar.getAnalyticsEnum(), vqrVarP.b, vqrVarP.c, vqrVarP.e, vqrVarP.f));
        } else if (psrVar instanceof msr) {
            String strI3 = s9j.I(y20Var);
            y20.Companion.getClass();
            r20 r20VarB2 = b20.b(y20Var);
            ws10 ws10Var3 = s9Var.a.k;
            ws10Var3.getClass();
            hz0Var.b(new g5a(strI3, w5aVar.getAnalyticsEnum(), s9j.B(r20VarB2), String.valueOf(ws10Var3.p())));
        } else if (!(psrVar instanceof lsr)) {
            k530.a();
            return null;
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Activity activity, yi10 yi10Var, w5a w5aVar, yk6 yk6Var) {
        brr brrVar;
        if (yk6Var instanceof brr) {
            brrVar = (brr) yk6Var;
            int i = brrVar.m;
            if ((i & Level.ALL_INT) != 0) {
                brrVar.m = i - Level.ALL_INT;
            } else {
                brrVar = new brr(this, yk6Var);
            }
        } else {
            brrVar = new brr(this, yk6Var);
        }
        Object objA = brrVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = brrVar.m;
        if (i2 == 0) {
            hzg.W(objA);
            brrVar.h = activity;
            brrVar.i = yi10Var;
            brrVar.j = w5aVar;
            brrVar.m = 1;
            zt9 zt9Var = this.c;
            dg10 dg10Var = (dg10) zt9Var.c;
            zt9Var.v();
            objA = dg10Var.a(brrVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w5aVar = brrVar.j;
            yi10Var = brrVar.i;
            activity = brrVar.h;
            hzg.W(objA);
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        xpu xpuVar = this.a;
        if (zBooleanValue) {
            xpuVar.i(activity, vi10.INSTANCE, new kqv((byte) 20));
        } else {
            xpuVar.i(activity, yi10Var, new ijd(this, activity, w5aVar, (byte) 28));
        }
        return Unit.a;
    }
}
