package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dm2 extends bl20 implements a6x, hxa {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ dl20 d;
    public final tfj e;
    public final jj2 f;
    public final hjf g;
    public final tb60 h;
    public final jn3 i;
    public final tab j;
    public final n030 k;
    public final ui8 l;

    public dm2(ol2 ol2Var, tfj tfjVar, jj2 jj2Var, hjf hjfVar, tb60 tb60Var, jn3 jn3Var, tab tabVar, n030 n030Var, ui8 ui8Var) {
        ol2Var.getClass();
        tfjVar.getClass();
        jn3Var.getClass();
        ui8Var.getClass();
        this.c = new b6x(new zl2(ol2Var, false, false, null, null));
        this.d = new dl20(null, 3);
        this.e = tfjVar;
        this.f = jj2Var;
        this.g = hjfVar;
        this.h = tb60Var;
        this.i = jn3Var;
        this.j = tabVar;
        this.k = n030Var;
        this.l = ui8Var;
        D6(ol2Var);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(zl2 zl2Var, yk6 yk6Var) {
        cm2 cm2Var;
        ol2 ol2Var;
        xj8 xj8Var;
        vj8 vj8Var;
        hk8 hk8Var;
        zl2 zl2Var2;
        ol2 ol2Var2;
        if (yk6Var instanceof cm2) {
            cm2Var = (cm2) yk6Var;
            int i = cm2Var.l;
            if ((i & Level.ALL_INT) != 0) {
                cm2Var.l = i - Level.ALL_INT;
            } else {
                cm2Var = new cm2(this, yk6Var);
            }
        } else {
            cm2Var = new cm2(this, yk6Var);
        }
        Object obj = cm2Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cm2Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            ol2 ol2Var3 = zl2Var.b;
            fl2 fl2Var = ol2Var3 instanceof fl2 ? (fl2) ol2Var3 : null;
            if (fl2Var == null || (vj8Var = fl2Var.a) == null || (hk8Var = vj8Var.a) == null) {
                ol2Var = ol2Var3;
                xj8Var = null;
            } else {
                cm2Var.h = zl2Var;
                cm2Var.i = ol2Var3;
                cm2Var.l = 1;
                Object objA = this.l.a(hk8Var, cm2Var);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                zl2Var2 = zl2Var;
                ol2Var2 = ol2Var3;
                obj = objA;
            }
            if (xj8Var instanceof vj8) {
                return new xl2((vj8) xj8Var);
            }
            boolean z = zl2Var.d;
            return new wl2(jn3.a(this.i, ol2Var, null, 2));
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ol2Var2 = cm2Var.i;
        zl2Var2 = cm2Var.h;
        hzg.W(obj);
        xj8Var = (xj8) obj;
        zl2 zl2Var3 = zl2Var2;
        ol2Var = ol2Var2;
        zl2Var = zl2Var3;
        if (xj8Var instanceof vj8) {
            return new xl2((vj8) xj8Var);
        }
        boolean z2 = zl2Var.d;
        return new wl2(jn3.a(this.i, ol2Var, null, 2));
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: C6, reason: merged with bridge method [inline-methods] */
    public final zl2 U4() {
        return (zl2) this.c.U4();
    }

    public final void D6(ol2 ol2Var) {
        ee0 ee0Var;
        tb60 tb60Var = this.h;
        tb60Var.getClass();
        ol2Var.getClass();
        nl2 nl2Var = nl2.INSTANCE;
        if (ol2Var.equals(nl2Var)) {
            ee0Var = ee0.Unknown;
        } else if (ol2Var.equals(bl2.INSTANCE)) {
            ee0Var = ee0.UnauthenticatedUserAppOpen;
        } else if (ol2Var.equals(ml2.INSTANCE)) {
            ee0Var = ee0.LoggedOut;
        } else if (ol2Var instanceof ll2) {
            ee0Var = ee0.ForceLoggedOut;
        } else {
            if (!(ol2Var instanceof fl2)) {
                k530.a();
                return;
            }
            ee0Var = ee0.OpenDeepLink;
        }
        ((hz0) tb60Var.c).b(new dbw(ee0Var.getAnalyticsValue(), ee0Var));
        boolean zEquals = ol2Var.equals(nl2Var);
        tfj tfjVar = this.e;
        if (zEquals) {
            tfj.h(tfjVar, "AuthViewModel", "Unauthenticated user detected -- AuthActivity launched with AuthTrigger.Unknown", null, null, luv.b(pfj.a), 12);
            return;
        }
        tfj.b(tfjVar, "AuthViewModel", "AuthTrigger changed: " + ol2Var, null, 12);
    }

    public final void E6() {
        Object value;
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((zl2) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, zl2.c(U4(), null, false, false, null, null, 23)));
    }

    public final void F6(boolean z) {
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        while (true) {
            Object value = e6xVar.getValue();
            zl2 zl2Var = (zl2) b6xVar.U4();
            zl2Var.getClass();
            boolean z2 = z;
            if (e6xVar.k(value, zl2.c(zl2Var, null, z2, false, null, null, 29))) {
                return;
            } else {
                z = z2;
            }
        }
    }

    public final void G6(yg2 yg2Var) {
        Object value;
        F6(false);
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((zl2) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, zl2.c(U4(), null, false, false, new am2(fos.R(yg2Var)), null, 23)));
    }

    public final void H6(ol2 ol2Var) {
        ol2Var.getClass();
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        while (true) {
            Object value = e6xVar.getValue();
            zl2 zl2Var = (zl2) b6xVar.U4();
            zl2Var.getClass();
            ol2 ol2Var2 = ol2Var;
            if (e6xVar.k(value, zl2.c(zl2Var, ol2Var2, false, false, null, null, 30))) {
                D6(ol2Var2);
                return;
            }
            ol2Var = ol2Var2;
        }
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }
}
