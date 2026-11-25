package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hg2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ hg2(ss4 ss4Var, tfg tfgVar, o7l o7lVar, cpy cpyVar, boolean z, gng gngVar, Function1 function1, int i) {
        this.b = (byte) 5;
        this.d = ss4Var;
        this.e = tfgVar;
        this.f = o7lVar;
        this.g = cpyVar;
        this.c = z;
        this.h = gngVar;
        this.i = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 2;
        byte b3 = 1;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.d;
        switch (b) {
            case 0:
                AuthBottomSheetFragment authBottomSheetFragment = (AuthBottomSheetFragment) obj8;
                g7 g7Var = authBottomSheetFragment.e;
                dfh dfhVar = (dfh) obj7;
                i4w i4wVar = (i4w) obj6;
                w5x w5xVar = (w5x) obj5;
                w5x w5xVar2 = (w5x) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    xsk xskVar = (xsk) w5xVar.getValue();
                    dk2 dk2Var = (dk2) w5xVar2.getValue();
                    dm2 dm2VarT = authBottomSheetFragment.T();
                    boolean zJ = wceVar.j(dm2VarT);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new jg2(0, dm2VarT, dm2.class, "onAuthDismissed", "onAuthDismissed()V", 0, (byte) 0);
                        wceVar.R0(objO0);
                    }
                    dfh dfhVar2 = (dfh) objO0;
                    zpk zpkVar = (zpk) g7Var.getValue();
                    boolean zJ2 = wceVar.j(zpkVar);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new z0(1, zpkVar, zpk.class, "gdprCheckboxToggleChanged", "gdprCheckboxToggleChanged(Z)V", 0, (byte) 16);
                        wceVar.R0(objO1);
                    }
                    dfh dfhVar3 = (dfh) objO1;
                    zpk zpkVar2 = (zpk) g7Var.getValue();
                    boolean zJ3 = wceVar.j(zpkVar2);
                    Object objO2 = wceVar.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new z0(1, zpkVar2, zpk.class, "onThirdPartyAuthClicked", "onThirdPartyAuthClicked(Lcom/alltrails/infra/auth/domain/AuthenticationMethod$ThirdParty;)V", 0, (byte) 17);
                        wceVar.R0(objO2);
                    }
                    dfh dfhVar4 = (dfh) objO2;
                    Function1 function1 = (Function1) dfhVar;
                    boolean zJ4 = wceVar.j(authBottomSheetFragment);
                    Object objO3 = wceVar.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        objO3 = new ig2(authBottomSheetFragment);
                        wceVar.R0(objO3);
                    }
                    Function2 function2 = (Function2) objO3;
                    boolean zJ5 = wceVar.j(authBottomSheetFragment);
                    Object objO4 = wceVar.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        objO4 = new fg2(authBottomSheetFragment, b3);
                        wceVar.R0(objO4);
                    }
                    Function1 function3 = (Function1) objO4;
                    Function1 function4 = (Function1) dfhVar4;
                    Function1 function5 = (Function1) dfhVar3;
                    Function0 function0 = (Function0) dfhVar2;
                    boolean zJ6 = wceVar.j(authBottomSheetFragment);
                    Object objO5 = wceVar.o0();
                    if (zJ6 || objO5 == pk5Var) {
                        objO5 = new fg2(authBottomSheetFragment, b2);
                        wceVar.R0(objO5);
                    }
                    cvt.c(function1, xskVar, dk2Var, this.c, i4wVar, function2, function3, function4, function5, function0, (Function1) objO5, wceVar, 0);
                    am2 am2Var = ((zl2) uhlVar.getValue()).e;
                    if (am2Var == null) {
                        wceVar.F0(1212638058);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1212638059);
                        ss4 ss4Var = ss4.i;
                        bpy bpyVar = new bpy(R.string.error_log_in_failed_title);
                        bpy bpyVar2 = new bpy(am2Var.a);
                        bpy bpyVar3 = new bpy(R.string.button_ok);
                        dm2 dm2VarT2 = authBottomSheetFragment.T();
                        boolean zJ7 = wceVar.j(dm2VarT2);
                        Object objO6 = wceVar.o0();
                        if (zJ7 || objO6 == pk5Var) {
                            objO6 = new jg2(0, dm2VarT2, dm2.class, "onErrorDialogDismissed", "onErrorDialogDismissed()V", 0, (byte) 1);
                            wceVar.R0(objO6);
                        }
                        tb60 tb60Var = new tb60(bpyVar3, (Function0) ((dfh) objO6));
                        dm2 dm2VarT3 = authBottomSheetFragment.T();
                        boolean zJ8 = wceVar.j(dm2VarT3);
                        Object objO7 = wceVar.o0();
                        if (zJ8 || objO7 == pk5Var) {
                            objO7 = new jg2(0, dm2VarT3, dm2.class, "onErrorDialogDismissed", "onErrorDialogDismissed()V", 0, (byte) 2);
                            wceVar.R0(objO7);
                        }
                        ss4Var.k(bpyVar, tb60Var, null, bpyVar2, null, (Function0) ((dfh) objO7), null, null, wceVar, 0, 212);
                        Unit unit = Unit.a;
                        wceVar.w(false);
                    }
                    bm2 bm2Var = ((zl2) uhlVar.getValue()).f;
                    if (bm2Var == null) {
                        wceVar.F0(1213169181);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1213169182);
                        l7l l7lVar = l7l.b;
                        o7l o7lVarO = o41.O(phw.d(l7lVar, 1.0f));
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, o7lVarO);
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
                        e3o e3oVar = e3o.u;
                        o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
                        bpy bpyVar4 = new bpy(bm2Var.a);
                        c39 c39Var = c39.LONG;
                        dm2 dm2VarT4 = authBottomSheetFragment.T();
                        boolean zJ9 = wceVar.j(dm2VarT4);
                        Object objO8 = wceVar.o0();
                        if (zJ9 || objO8 == pk5Var) {
                            objO8 = new jg2(0, dm2VarT4, dm2.class, "onSnackbarDismissed", "onSnackbarDismissed()V", 0, (byte) 3);
                            wceVar.R0(objO8);
                        }
                        e3oVar.f(bpyVar4, (Function0) ((dfh) objO8), o7lVarA, c39Var, null, null, null, null, null, null, null, false, wceVar, 3072, 0, 4080);
                        wceVar.w(true);
                        Unit unit2 = Unit.a;
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((e3o) obj8).h((ArrayList) obj7, (Function0) obj6, (Function0) obj5, (o7l) obj4, (qw2) obj3, this.c, (rk5) obj, p45.i0(1597441));
                break;
            case 2:
                ((Integer) obj2).getClass();
                si3.l(this.c, (Function1) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                k4q.g((obe) obj8, this.c, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(3073));
                break;
            case 4:
                ((Integer) obj2).getClass();
                c5q.i((i8z) obj8, this.c, (Boolean) obj7, (Function1) obj6, (Function1) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((ss4) obj8).i((tfg) obj7, (o7l) obj6, (cpy) obj5, this.c, (gng) obj4, (Function1) obj3, (rk5) obj, p45.i0(1572865));
                break;
            case 6:
                ((Integer) obj2).getClass();
                szi.f(this.c, (tfg) obj8, (x8g) obj7, (cpy) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                qri.h((kkp) obj8, this.c, (Function1) obj7, (Function1) obj6, (Function0) obj5, (Function2) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                szi.o((ArrayList) obj8, (gdb) obj7, this.c, (Function0) obj6, (Function0) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 9:
                pz6 pz6Var = (pz6) obj8;
                vn9 vn9Var = (vn9) obj7;
                Function0 function6 = (Function0) obj6;
                Function0 function7 = (Function0) obj5;
                Function0 function8 = (Function0) obj4;
                Function0 function9 = (Function0) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    fti.c(pz6Var, vn9Var, this.c, false, l7l.b, function6, function7, function8, function9, wceVar2, 27656);
                } else {
                    wceVar2.w0();
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                mbj.S((String) obj8, (Double) obj7, (String) obj6, (String) obj5, (sf9) obj4, (o7l) obj3, this.c, (rk5) obj, p45.i0(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                scj.p((wt00) obj8, (dw00) obj7, this.c, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                ew00.a((bpy) obj8, (bpy) obj7, this.c, (Function0) obj6, (o7l) obj5, (cpy) obj4, (gh5) obj3, (rk5) obj, p45.i0(1572865));
                break;
            default:
                ((Integer) obj2).getClass();
                fz10.j(this.c, (Function0) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ hg2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
        this.i = obj6;
    }

    public /* synthetic */ hg2(Object obj, Serializable serializable, Object obj2, Object obj3, Object obj4, Object obj5, boolean z, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = serializable;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
        this.i = obj5;
        this.c = z;
    }

    public /* synthetic */ hg2(Object obj, Object obj2, boolean z, Function0 function0, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
        this.f = function0;
        this.g = obj3;
        this.h = obj4;
        this.i = obj5;
    }

    public /* synthetic */ hg2(Object obj, boolean z, Object obj2, b4e b4eVar, b4e b4eVar2, b4e b4eVar3, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.f = b4eVar;
        this.g = b4eVar2;
        this.h = b4eVar3;
        this.i = o7lVar;
    }

    public /* synthetic */ hg2(boolean z, Object obj, Object obj2, Object obj3, Function0 function0, b4e b4eVar, Object obj4, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = function0;
        this.h = b4eVar;
        this.i = obj4;
    }
}
