package defpackage;

import android.app.Activity;
import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.R;
import java.time.LocalDate;
import java.util.List;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n93 implements m7v {
    public static final n93 b = new n93(0);
    public static final n93 c = new n93(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ n93(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.m7v
    public final int b() {
        switch (this.a) {
            case 0:
                return R.drawable.ic_denali_battery;
            default:
                return R.drawable.ic_denali_lock;
        }
    }

    @Override // defpackage.m7v
    public final List c() {
        switch (this.a) {
            case 0:
                return iz4.j("Battery Saver", "Battery", "GPS");
            default:
                return iz4.j("permits", "half dome", "angels landing", "recreation.gov", "lottery");
        }
    }

    @Override // defpackage.m7v
    public final g3z d() {
        switch (this.a) {
            case 0:
                return g2z.INSTANCE;
            default:
                return w2z.INSTANCE;
        }
    }

    public void e(ea10 ea10Var, Function2 function2, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        Function2 function3;
        Function1 function4;
        wce wceVar;
        ea10Var.getClass();
        function2.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1331350687);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(ea10Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function3 = function2;
            i2 |= wceVar2.j(function3) ? 32 : 16;
        } else {
            function3 = function2;
        }
        if ((i & 384) == 0) {
            function4 = function1;
            i2 |= wceVar2.j(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = b.d(null, vlf.t);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            chg.y.C(new apy("Battery Saver Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-779192572, wceVar2, new kzh((Object) function4, (Object) ea10Var, (Object) function3, objO0, (byte) 1)), wceVar, 905969664, 254);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) this, (Object) ea10Var, (Object) function2, (b4e) function1, i, (byte) 6);
        }
    }

    public void f(LocalDate localDate, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-936377810);
        int i2 = i | (wceVar.j(localDate) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ozq ozqVar = (ozq) wceVar.n(l1z.a);
            d2q d2qVar = d2q.b;
            chg.y.C(new apy("Permits Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-1818535445, wceVar, new kzh((Object) function0, (Object) localDate, (Object) ozqVar, (Object) ut3.c0(ozqVar.b(d2qVar, "Disabled"), ozqVar.a(d2qVar, "Disabled", kzq.Apply), null, wceVar, 0, 2), (byte) 24)), wceVar, 905969664, 254);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) this, (Object) localDate, (Object) function0, i, (byte) 28);
        }
    }

    public void g(r93 r93Var, rk5 rk5Var, int i) {
        wce wceVar;
        r93 r93Var2 = r93Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2130338145);
        int i2 = (wceVar2.j(r93Var2) ? 4 : 2) | i;
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            ea10 ea10Var = (ea10) hvo.u(r93Var2.e, wceVar2, 0).getValue();
            int i3 = i2 & 14;
            boolean z = i3 == 4 || wceVar2.j(r93Var2);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                jv1 jv1Var = new jv1(2, r93Var2, r93.class, "toggle", "toggle(Lcom/qazaqtour/infra/experiment/FeatureFlag;Z)V", 0, (byte) 3);
                wceVar2.R0(jv1Var);
                objO0 = jv1Var;
            }
            Function2 function2 = (Function2) ((dfh) objO0);
            boolean z2 = i3 == 4 || wceVar2.j(r93Var2);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new z0(1, r93Var2, r93.class, "toggleAll", "toggleAll(Z)V", 0, (byte) 23);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            e(ea10Var, function2, (Function1) ((dfh) objO1), wceVar, 3072);
        } else {
            r93Var2 = r93Var2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(this, r93Var2, i, (byte) 26);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        switch (this.a) {
            case 0:
                return "Battery Saver Toolbox";
            default:
                return "Permits Toolbox";
        }
    }

    public void h(rk5 rk5Var, int i) {
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1734452424);
        int i2 = i & 1;
        if (wceVar.t0(i2, i2 != 0)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(null, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            Object objN = wceVar.n(s3j.a);
            if (objN == null) {
                k530.f("Required value was null.");
                return;
            }
            Activity activity = (Activity) objN;
            boolean zH = wceVar.h(activity);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = ((lx7) ((c2q) ml6.D(c2q.class, activity))).c.H1();
                wceVar.R0(objO2);
            }
            y1q y1qVar = (y1q) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = isg.y(h.b, wceVar);
                wceVar.R0(objO3);
            }
            to6 to6Var = (to6) objO3;
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            LocalDate localDate = (LocalDate) uhlVar2.getValue();
            boolean zJ = wceVar.j(to6Var) | wceVar.j(y1qVar);
            Object objO4 = wceVar.o0();
            if (zJ || objO4 == pk5Var) {
                objO4 = new ijd(to6Var, y1qVar, uhlVar, (byte) 23);
                wceVar.R0(objO4);
            }
            c.f(localDate, (Function0) objO4, wceVar, 384);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(-724565641);
                Object objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = new vyp(uhlVar, (byte) 2);
                    wceVar.R0(objO5);
                }
                Function0 function0 = (Function0) objO5;
                Object objO6 = wceVar.o0();
                if (objO6 == pk5Var) {
                    objO6 = new hip(uhlVar2, (byte) 1);
                    wceVar.R0(objO6);
                }
                Function1 function1 = (Function1) objO6;
                Object objO7 = wceVar.o0();
                if (objO7 == pk5Var) {
                    objO7 = new ryp((byte) 4);
                    wceVar.R0(objO7);
                }
                f9j.g(10036599L, function0, function1, (Function0) objO7, null, null, wceVar, 3510, 48);
                wceVar.w(false);
            } else {
                wceVar.F0(-724261004);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(this, i, (byte) 28);
        }
    }
}
