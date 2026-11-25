package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zgy implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zgy(Function0 function0, Function0 function1, g50 g50Var, int i) {
        this.b = (byte) 28;
        this.d = function0;
        this.c = function1;
        this.e = g50Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 4;
        byte b3 = 10;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                rvp rvpVar = (rvp) obj5;
                Function0 function0 = (Function0) obj4;
                fqw fqwVar = (fqw) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String str = rvpVar.b;
                    for (pvp pvpVar : rvpVar.c.b) {
                        if (pvpVar.a.equals(rvpVar.b)) {
                            mvp mvpVar = new mvp(pvpVar.c.a, str);
                            apy apyVar = new apy("Select day");
                            boolean expanded = rvpVar.a.getExpanded();
                            Object objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new rc1(fqwVar, (byte) 7);
                                wceVar.R0(objO0);
                            }
                            a3j.b(mvpVar, apyVar, expanded, function0, eo1.F(l7lVar, (Function1) objO0), wceVar, 24576);
                        }
                    }
                    wg3.r("Collection contains no element matching the predicate.");
                    return null;
                }
                wceVar.w0();
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                t2j.F((ihy) obj5, (Function1) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                jhy jhyVar = (jhy) obj5;
                Function1 function1 = (Function1) obj4;
                Function1 function2 = (Function1) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    t2j.F((ihy) jhyVar, function1, function2, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                xvy.b((kl10) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                l1z.a((ozq) obj5, (k98) obj4, (gh5) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                syi.n((String) obj5, (List) obj4, (Function1) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                p2j.d((apy) obj5, (List) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                p2j.A((apy) obj5, (lzq) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                p2j.c((apy) obj5, (d0r) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 9:
                String str2 = (String) obj5;
                uhl uhlVar = (uhl) obj4;
                Context context = (Context) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    gjk gjkVar = gjk.g;
                    woy woyVarH = dpy.h(str2);
                    bpy bpyVar = new bpy(R.string.expandable_text_more_2);
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    boolean zH = wceVar3.h(uhlVar);
                    Object objO1 = wceVar3.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new kmt(uhlVar, (byte) 28);
                        wceVar3.R0(objO1);
                    }
                    Function0 function3 = (Function0) objO1;
                    tiy tiyVar = tiy.Size200;
                    viy viyVar = viy.Size200;
                    mx8 mx8Var = zfx.a;
                    l29 l29Var = l29.d;
                    boolean zJ = wceVar3.j(context);
                    Object objO2 = wceVar3.o0();
                    if (zJ || objO2 == pk5Var) {
                        objO2 = new k2k(context, b2);
                        wceVar3.R0(objO2);
                    }
                    gjkVar.T0(woyVarH, bpyVar, zBooleanValue, function3, tiyVar, viyVar, null, null, l29Var, null, 4, (Function2) objO2, wceVar3, 221184, 704);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                joz.d((cpy) obj5, (oxz) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                otz.a((r000) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                otz.c((jrq) obj5, (ypq) obj4, (oxz) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 13:
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) obj5;
                w5x w5xVar = (w5x) obj4;
                ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wtz wtzVar = TrailDetailsFragment.A2;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    boolean z = ((kit) w5xVar.getValue()).a;
                    Object objO3 = wceVar4.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new ttz((byte) 2);
                        wceVar4.R0(objO3);
                    }
                    ipa ipaVarA = bpa.p(1, (Function1) objO3).a(bpa.e(null, null, 15));
                    Object objO4 = wceVar4.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new ttz((byte) 2);
                        wceVar4.R0(objO4);
                    }
                    j740.g(z, null, ipaVarA, bpa.t(1, (Function1) objO4).a(bpa.l(null, null, 15)), null, szr.K(-1943901138, wceVar4, new x9w(trailDetailsFragment, reviewFlowConfig, b3)), wceVar4, 200064, 18);
                    boolean z2 = ((kit) w5xVar.getValue()).b;
                    uw2 uw2Var = ((kit) w5xVar.getValue()).c;
                    boolean zJ2 = wceVar4.j(trailDetailsFragment);
                    Object objO5 = wceVar4.o0();
                    if (zJ2 || objO5 == pk5Var) {
                        objO5 = new qtz(trailDetailsFragment, (byte) 17);
                        wceVar4.R0(objO5);
                    }
                    iaj.H(z2, uw2Var, (Function0) objO5, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 14:
                mvz mvzVar = (mvz) obj5;
                jvz jvzVar = (jvz) obj4;
                xyz xyzVar = (xyz) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    boolean zH2 = wceVar5.h(xyzVar);
                    Object objO6 = wceVar5.o0();
                    if (zH2 || objO6 == pk5Var) {
                        objO6 = new zwz(0, xyzVar, xyz.class, "onPhotoTourClick", "onPhotoTourClick()V", 0, (byte) 9);
                        wceVar5.R0(objO6);
                    }
                    jvz jvzVar2 = jvz.g;
                    syi.q(mvzVar, jvzVar, (Function0) ((dfh) objO6), null, wceVar5, 64);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                rzi.s((cqt) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                q2j.G((q000) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                s2j.H((b200) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                bti.C((yp8) obj5, (o7l) obj4, (gh5) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                waj.I((cu00) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                gfj.Q((uwl) obj5, (Set) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                mri.y((guy) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                o7l o7lVar = (o7l) obj5;
                Function0 function4 = (Function0) obj4;
                gh5 gh5Var = (gh5) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ja3 ja3Var = jy9.m;
                    j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
                    mx8 mx8Var2 = zfx.a;
                    long jD = py8.d.d(wceVar6);
                    float f = y29.n;
                    o7l o7lVarI = hzg.i(yg8.n(l7lVar, jD, pwt.b(f)), pwt.b(f));
                    Object objO7 = wceVar6.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new xhw((byte) 27);
                        wceVar6.R0(objO7);
                    }
                    o7l o7lVarD = o7lVar.d(ut3.F0(yg8.R(o7lVarI, function4, (Function2) objO7), y29.D));
                    idu iduVarA = hdu.a(j42Var, ja3Var, wceVar6, 48);
                    int iHashCode = Long.hashCode(wceVar6.T);
                    q2q q2qVarP = wceVar6.p();
                    o7l o7lVarF = e78.F(wceVar6, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, iduVarA, ik5.g);
                    h7z.f(wceVar6, q2qVarP, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF, ik5.d);
                    gh5Var.invoke(kdu.a, wceVar6, 6);
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 23:
                Function0 function5 = (Function0) obj4;
                o7l o7lVar2 = (o7l) obj5;
                a210 a210Var = (a210) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    e3o.u.e(iwy.a, function5, o7lVar2, c39.LONG, null, null, null, null, false, null, szr.K(1302538036, wceVar7, new x4u(a210Var, (byte) 24)), wceVar7, 27654, 992);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                qri.y((r5k) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Function0 function6 = (Function0) obj4;
                d030 d030Var = (d030) obj5;
                uhl uhlVar2 = (uhl) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar8, 0);
                    int iHashCode2 = Long.hashCode(wceVar8.T);
                    q2q q2qVarP2 = wceVar8.p();
                    o7l o7lVarF2 = e78.F(wceVar8, o7lVarD2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar8.J0();
                    if (wceVar8.S) {
                        wceVar8.o(vuhVar2);
                    } else {
                        wceVar8.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar8, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar8, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar8, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar8, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar8, o7lVarF2, wa1Var4);
                    o7l o7lVarY = o41.Y(phw.e(l7lVar, 1.0f));
                    idu iduVarA2 = hdu.a(al6.b, jy9.l, wceVar8, 0);
                    int iHashCode3 = Long.hashCode(wceVar8.T);
                    q2q q2qVarP3 = wceVar8.p();
                    o7l o7lVarF3 = e78.F(wceVar8, o7lVarY);
                    wceVar8.J0();
                    if (wceVar8.S) {
                        wceVar8.o(vuhVar2);
                    } else {
                        wceVar8.U0();
                    }
                    h7z.f(wceVar8, iduVarA2, wa1Var);
                    h7z.f(wceVar8, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar8, wa1Var3, wceVar8, qa0Var);
                    h7z.f(wceVar8, o7lVarF3, wa1Var4);
                    ofj ofjVar = ofj.p;
                    zfx.b.getClass();
                    o7l o7lVarF0 = ut3.F0(l7lVar, y29.E);
                    boolean zH3 = wceVar8.h(function6);
                    Object objO8 = wceVar8.o0();
                    if (zH3 || objO8 == pk5Var) {
                        objO8 = new eaw(function6, (byte) 15);
                        wceVar8.R0(objO8);
                    }
                    o7l o7lVarC = b.c(o7lVarF0, false, null, null, (Function0) objO8, 15);
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    ofjVar.o(bx8.l, uq50.d0(wceVar8, R.string.button_back_content_description), o7lVarC, m8g.Large, null, wceVar8, 3072, 16);
                    wceVar8.w(true);
                    o7l o7lVarE = phw.e(new uvh(1.0f, true), 1.0f);
                    WeakHashMap weakHashMap = p530.x;
                    o7l o7lVarX = p45.x(o7lVarE, wsy.a(wceVar8).f);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode4 = Long.hashCode(wceVar8.T);
                    q2q q2qVarP4 = wceVar8.p();
                    o7l o7lVarF4 = e78.F(wceVar8, o7lVarX);
                    wceVar8.J0();
                    if (wceVar8.S) {
                        wceVar8.o(vuhVar2);
                    } else {
                        wceVar8.U0();
                    }
                    h7z.f(wceVar8, mokVarC, wa1Var);
                    h7z.f(wceVar8, q2qVarP4, wa1Var2);
                    u.A(iHashCode4, wceVar8, wa1Var3, wceVar8, qa0Var);
                    h7z.f(wceVar8, o7lVarF4, wa1Var4);
                    if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                        wceVar8.F0(1099877030);
                        e3o.u.f(new bpy(R.string.manage_subscription_general_error_dialog_description), function6, fk3.a.a(l7lVar, jy9.j), c39.SHORT, null, null, null, null, mwy.b, null, null, false, wceVar8, 100666368, 0, 3824);
                        wceVar8.w(false);
                    } else {
                        wceVar8.F0(1100292120);
                        boolean zH4 = wceVar8.h(function6);
                        Object objO9 = wceVar8.o0();
                        if (zH4 || objO9 == pk5Var) {
                            objO9 = new cg1(function6, uhlVar2, (byte) 5);
                            wceVar8.R0(objO9);
                        }
                        x2j.C(d030Var, (Function1) objO9, wceVar8, 0);
                        wceVar8.w(false);
                    }
                    wceVar8.w(true);
                    wceVar8.w(true);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                uhl uhlVar3 = (uhl) obj5;
                List list = (List) obj4;
                uhl uhlVar4 = (uhl) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    boolean zBooleanValue2 = ((Boolean) uhlVar3.getValue()).booleanValue();
                    Object objO10 = wceVar9.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new b000(uhlVar3, (byte) 10);
                        wceVar9.R0(objO10);
                    }
                    k71.a(zBooleanValue2, (Function0) objO10, phw.i(phw.e(l7lVar, 1.0f), 0.0f, 750.0f, 1), 0L, null, null, szr.K(-2059179890, wceVar9, new htz(list, uhlVar4, uhlVar3, b2)), wceVar9, 1573296, 56);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                go10.f((el20) obj5, (Function1) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                qri.b((Function0) obj4, (Function0) obj5, (g50) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                qri.B((ur20) obj5, (nr20) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ zgy(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zgy(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zgy(Function0 function0, Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = function0;
        this.c = obj;
        this.e = obj2;
    }

    public /* synthetic */ zgy(jhy jhyVar, Function1 function1, Function1 function2) {
        this.b = (byte) 2;
        this.c = jhyVar;
        this.d = function1;
        this.e = function2;
    }
}
