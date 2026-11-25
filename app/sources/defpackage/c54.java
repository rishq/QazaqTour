package defpackage;

import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c54 implements Function2 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ c54(o7l o7lVar, boolean z, Function0 function0, boolean z2, boolean z3, Function0 function1) {
        this.f = o7lVar;
        this.c = z;
        this.g = function0;
        this.d = z2;
        this.e = z3;
        this.h = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        bx8 bx8Var;
        byte b;
        ofm ofmVar;
        byte b2 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b2) {
            case 0:
                o7l o7lVar = (o7l) obj3;
                Function0 function0 = (Function0) obj5;
                Function0 function1 = (Function0) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarE = phw.e(o7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarH0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, mokVarC, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    if (this.c) {
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        bx8Var = bx8.l;
                    } else {
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        bx8Var = bx8.D;
                    }
                    a8g a8gVar = a8g.SMALL;
                    String strD0 = uq50.d0(wceVar, R.string.observation_close_identify);
                    String strD1 = uq50.d0(wceVar, R.string.button_back_content_description);
                    ka3 ka3Var = jy9.f;
                    fk3 fk3Var = fk3.a;
                    l7l l7lVar = l7l.b;
                    v5g.f(bx8Var, a8gVar, function0, strD0, strD1, fk3Var.a(l7lVar, ka3Var), wceVar, 48, 0);
                    if (this.d) {
                        wceVar.F0(-1874148470);
                        j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
                        o7l o7lVarA = fk3Var.a(l7lVar, jy9.g);
                        idu iduVarA = hdu.a(j42Var, jy9.l, wceVar, 0);
                        int iHashCode2 = Long.hashCode(wceVar.T);
                        q2q q2qVarP2 = wceVar.p();
                        o7l o7lVarF2 = e78.F(wceVar, o7lVarA);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA, wa1Var);
                        h7z.f(wceVar, q2qVarP2, wa1Var2);
                        u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF2, wa1Var4);
                        ofj ofjVar = ofj.p;
                        ex8 ex8Var = ex8.t;
                        m8g m8gVar = m8g.ExtraSmall;
                        l29 l29Var = l29.d;
                        ofjVar.o(ex8Var, "Offline mode", null, m8gVar, l29Var, wceVar, 3120, 4);
                        vlf.u.y(new bpy(R.string.observation_offline_modal_title), null, null, l29Var, null, null, null, 0, 0, null, wceVar, 0, 0, 1014);
                        wceVar = wceVar;
                        wceVar.w(true);
                        b = 0;
                        wceVar.w(false);
                    } else {
                        b = 0;
                        wceVar.F0(-1873488914);
                        wceVar.w(false);
                    }
                    wce wceVar2 = wceVar;
                    si3.e(szr.K(1635665656, wceVar, new e54(this.e, b)), szr.K(798870713, wceVar, new zw(function1, (byte) 4)), fk3Var.a(l7lVar, jy9.h), 0.0f, wceVar2, 54);
                    wceVar2.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ofm ofmVar2 = (ofm) obj3;
                t1m t1mVar = (t1m) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    int i = (int) ((huj) uhlVar.getValue()).h;
                    boolean z = ((huj) uhlVar.getValue()).b;
                    boolean zH = wceVar3.h(ofmVar2);
                    Object objO0 = wceVar3.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        ofmVar = ofmVar2;
                        tam tamVar = new tam(0, ofmVar, ofm.class, "onCompassClick", "onCompassClick()V", 0, (byte) 11);
                        wceVar3.R0(tamVar);
                        objO0 = tamVar;
                    } else {
                        ofmVar = ofmVar2;
                    }
                    dfh dfhVar = (dfh) objO0;
                    boolean zH2 = wceVar3.h(ofmVar);
                    Object objO1 = wceVar3.o0();
                    if (zH2 || objO1 == pk5Var) {
                        tam tamVar2 = new tam(0, ofmVar, ofm.class, "onRecenterClick", "onRecenterClick()V", 0, (byte) 12);
                        wceVar3.R0(tamVar2);
                        objO1 = tamVar2;
                    }
                    dfh dfhVar2 = (dfh) objO1;
                    boolean zH3 = wceVar3.h(ofmVar);
                    Object objO2 = wceVar3.o0();
                    if (zH3 || objO2 == pk5Var) {
                        tam tamVar3 = new tam(0, ofmVar, ofm.class, "onZoomToRouteClick", "onZoomToRouteClick()V", 0, HttpConstants.CR);
                        wceVar3.R0(tamVar3);
                        objO2 = tamVar3;
                    }
                    zfx.b.getClass();
                    vzd.b(t1mVar, this.c, i, this.d, z, this.e, (Function0) dfhVar, (Function0) dfhVar2, (Function0) ((dfh) objO2), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.E, 7), wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                f9j.h((CharSequence) obj5, (String) obj4, this.c, this.d, this.e, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ c54(ofm ofmVar, t1m t1mVar, boolean z, boolean z2, boolean z3, uhl uhlVar) {
        this.f = ofmVar;
        this.g = t1mVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.h = uhlVar;
    }

    public /* synthetic */ c54(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3, o7l o7lVar, int i) {
        this.g = charSequence;
        this.h = str;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = o7lVar;
    }
}
