package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.b;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliTabLayout;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x4u implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x4u(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x04a9 A[PHI: r2
  0x04a9: PHI (r2v59 int) = (r2v58 int), (r2v60 int) binds: [B:142:0x0472, B:144:0x047d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        byte b2 = 8;
        pk5 pk5Var = qk5.a;
        Object objN = null;
        byte b3 = 4;
        byte b4 = 2;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                zdk zdkVar = (zdk) obj4;
                int iIntValue = ((Integer) obj).intValue();
                String str = (String) obj2;
                yol yolVar = (yol) obj3;
                str.getClass();
                yolVar.getClass();
                int i = jyt.a[(((yolVar instanceof gz4) || ((egh) zdkVar.b).getDescriptor().j(iIntValue)) ? iyt.QUERY : iyt.PATH).ordinal()];
                if (i == 1) {
                    zdkVar.d = ((String) zdkVar.d) + '/' + fbu.d(CoreConstants.CURLY_RIGHT, "{", str);
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    zdkVar.b(str, "{" + str + CoreConstants.CURLY_RIGHT);
                }
                return Unit.a;
            case 1:
                giu giuVar = (giu) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    boolean zJ = wceVar.j(giuVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new vau(0, giuVar, giu.class, "onCreateNewListClicked", "onCreateNewListClicked()V", 0, (byte) 2);
                        wceVar.R0(objO0);
                    }
                    dl5.g((Function0) ((dfh) objO0), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                eju ejuVar = (eju) obj4;
                nnl nnlVar = (nnl) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var2).h(nnlVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ejuVar.b(nnlVar.b, szr.K(121262920, wceVar2, new by2(nnlVar, true ? (byte) 1 : (byte) 0)), wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                sqw sqwVar = (sqw) obj4;
                nnl nnlVar2 = (nnl) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((wce) rk5Var3).h(nnlVar2) ? (byte) 4 : (byte) 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    Object obj5 = nnlVar2.b;
                    if (((Set) wceVar3.n(cvu.a)).contains(obj5)) {
                        wceVar3.F0(1576267665);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(1574916499);
                        wceVar3.A0(1159182959, obj5);
                        Object objO1 = wceVar3.o0();
                        if (objO1 == pk5Var) {
                            Object gh5Var = sqwVar.get(obj5);
                            if (gh5Var == null) {
                                gh5Var = new gh5(true, 1032736913, new pqg(new ccl(), b2));
                                sqwVar.put(obj5, gh5Var);
                            }
                            objO1 = (y3e) gh5Var;
                            wceVar3.R0(objO1);
                        }
                        ((y3e) objO1).invoke(szr.K(-804085656, wceVar3, new by2(nnlVar2, b4)), wceVar3, 54);
                        wceVar3.w(false);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                y3v y3vVar = (y3v) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    x5v.e(y3vVar, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 5:
                hdv hdvVar = (hdv) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    mbj.I(hdvVar.a, wceVar5, 0);
                    mbj.H(wceVar5, 0);
                    mbj.D(hdvVar.b, 0.0f, uq50.d0(wceVar5, R.string.elevation_gain_label), wceVar5, 48);
                    mbj.D(hdvVar.c, 90.0f, uq50.d0(wceVar5, R.string.elevation_loss_label), wceVar5, 48);
                    cpy cpyVar = hdvVar.d;
                    if (cpyVar == null) {
                        wceVar5.F0(1932536967);
                        wceVar5.w(false);
                    } else {
                        wceVar5.F0(1932536968);
                        mbj.H(wceVar5, 0);
                        mbj.I(cpyVar, wceVar5, 0);
                        wceVar5.w(false);
                    }
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 6:
                jdq jdqVar = (jdq) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int iIntValue8 = ((Integer) obj3).intValue();
                jdqVar.getClass();
                ((idq) obj4).h(jdqVar, iIntValue7, iIntValue8, 0.0f);
                return Unit.a;
            case 7:
                rgv rgvVar = (rgv) obj4;
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                wce wceVar6 = (wce) ((rk5) obj2);
                wceVar6.F0(-1914520728);
                j39 j39Var = (j39) wceVar6.n(lm5.h);
                Object objO2 = wceVar6.o0();
                Object obj6 = objO2;
                if (objO2 == pk5Var) {
                    kqw kqwVarD = b.d(new uug(0L), vlf.t);
                    wceVar6.R0(kqwVarD);
                    obj6 = kqwVarD;
                }
                uhl uhlVar = (uhl) obj6;
                boolean zJ2 = wceVar6.j(rgvVar);
                Object objO3 = wceVar6.o0();
                Object obj7 = objO3;
                if (zJ2 || objO3 == pk5Var) {
                    ycv ycvVar = new ycv(rgvVar, uhlVar, b4);
                    wceVar6.R0(ycvVar);
                    obj7 = ycvVar;
                }
                Function0 function0 = (Function0) obj7;
                boolean zH = wceVar6.h(j39Var);
                Object objO4 = wceVar6.o0();
                Object obj8 = objO4;
                if (zH || objO4 == pk5Var) {
                    lvb lvbVar = new lvb(j39Var, uhlVar, b3);
                    wceVar6.R0(lvbVar);
                    obj8 = lvbVar;
                }
                xe1 xe1Var = ogv.a;
                o7l o7lVarP = e78.p(o7lVar, new y7l(function0, (Function1) obj8, true ? (byte) 1 : (byte) 0));
                wceVar6.w(false);
                return o7lVarP;
            case 8:
                ((riv) obj4).h();
                return Unit.a;
            case 9:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                ((fqw) obj4).h(jdqVarS.c);
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 24));
            case 10:
                q0x q0xVar = (q0x) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((iwh) obj).getClass();
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar7, 0);
                    int iHashCode = Long.hashCode(wceVar7.T);
                    q2q q2qVarP = wceVar7.p();
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarF = e78.F(wceVar7, l7lVar2);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, x05VarA, ik5.g);
                    h7z.f(wceVar7, q2qVarP, ik5.f);
                    h7z.b(wceVar7, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar7, ik5.k);
                    h7z.f(wceVar7, o7lVarF, ik5.d);
                    chj.x(0, 1, wceVar7, null);
                    chj.i(q0xVar.b(), q0xVar.a.size(), wceVar7, 0);
                    zfx.b.getClass();
                    e78.d(wceVar7, ut3.J0(l7lVar2, 0.0f, y29.D, 0.0f, 0.0f, 13));
                    wceVar7.w(true);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 11:
                l8x l8xVar = (l8x) obj4;
                o7l o7lVar2 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar2.getClass();
                wce wceVar8 = (wce) ((rk5) obj2);
                wceVar8.F0(970646293);
                ufx ufxVar = l8xVar.a;
                if (ufxVar == null) {
                    wceVar8.F0(-1491039573);
                    wceVar8.w(false);
                } else {
                    wceVar8.F0(-1491039572);
                    objN = yg8.n(o7lVar2, ufxVar.a(wceVar8, 0).a, pwt.b(l8xVar.f));
                    wceVar8.w(false);
                }
                if (objN != null) {
                    o7lVar2 = objN;
                }
                wceVar8.w(false);
                return o7lVar2;
            case 12:
                de30 de30Var = (de30) obj4;
                Function0 function1 = (Function0) obj;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                function1.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= ((wce) rk5Var7).j(function1) ? (byte) 4 : (byte) 2;
                }
                wce wceVar9 = (wce) rk5Var7;
                if (wceVar9.t0(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    shj.L(de30Var, null, function1, wceVar9, (iIntValue10 << 6) & 896, 2);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 13:
                mby mbyVar = (mby) obj4;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar10 = (wce) rk5Var8;
                if (wceVar10.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    if (mbyVar == null) {
                        wceVar10.F0(-569265813);
                    } else {
                        wceVar10.F0(-569265812);
                        thj.x(mbyVar, wceVar10, 0);
                    }
                    wceVar10.w(false);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 14:
                eg egVar = (eg) obj4;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar11 = (wce) rk5Var9;
                if (wceVar11.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    cpy cpyVar2 = egVar.c;
                    if (cpyVar2 == null) {
                        wceVar11.F0(1547148652);
                        wceVar11.w(false);
                    } else {
                        wceVar11.F0(1547148653);
                        waj.G(cpyVar2, wceVar11, 0);
                        wceVar11.w(false);
                    }
                    waj.F(egVar.e, wceVar11, 0);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 15:
                dsj dsjVar = (dsj) obj4;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar12 = (wce) rk5Var10;
                if (wceVar12.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    cpy cpyVar3 = dsjVar.c;
                    if (cpyVar3 == null) {
                        wceVar12.F0(1684612118);
                        wceVar12.w(false);
                    } else {
                        wceVar12.F0(1684612119);
                        waj.G(cpyVar3, wceVar12, 0);
                        wceVar12.w(false);
                    }
                    cpy cpyVar4 = dsjVar.d;
                    if (cpyVar4 == null) {
                        wceVar12.F0(1684697430);
                        wceVar12.w(false);
                    } else {
                        wceVar12.F0(1684697431);
                        waj.G(cpyVar4, wceVar12, 0);
                        wceVar12.w(false);
                    }
                    waj.F(dsjVar.f, wceVar12, 0);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 16:
                yhz yhzVar = (yhz) obj4;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar13 = (wce) rk5Var11;
                if (wceVar13.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    String str2 = yhzVar.n;
                    if (str2 == null) {
                        wceVar13.F0(734657932);
                        wceVar13.w(false);
                    } else {
                        wceVar13.F0(734657933);
                        waj.G(new apy(str2), wceVar13, 0);
                        wceVar13.w(false);
                    }
                    mbj.R(yhzVar.b, yhzVar.d.c(wceVar13, 0), yhzVar.e.c(wceVar13, 0), yhzVar.f, true, wceVar13, 24576);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 17:
                z340 z340Var = (z340) obj4;
                LayoutInflater layoutInflater = (LayoutInflater) obj;
                ViewGroup viewGroup = (ViewGroup) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                layoutInflater.getClass();
                viewGroup.getClass();
                View viewInflate = layoutInflater.inflate(R.layout.trail_component_bottom_content, viewGroup, false);
                if (zBooleanValue) {
                    viewGroup.addView(viewInflate);
                }
                int i2 = R.id.bottom_content_tab_layout;
                if (((DenaliTabLayout) h7z.a(viewInflate, R.id.bottom_content_tab_layout)) != null) {
                    i2 = R.id.bottom_content_view_pager;
                    ViewPager2 viewPager2 = (ViewPager2) h7z.a(viewInflate, R.id.bottom_content_view_pager);
                    if (viewPager2 != null) {
                        objN = new fjz((LinearLayout) viewInflate, viewPager2);
                        rgz rgzVar = new rgz(z340Var, a.c(pgz.ACTIVITIES));
                        Fragment fragment = (Fragment) ((Function0) z340Var.c).invoke();
                        viewPager2.setAdapter(rgzVar);
                        jk activity = fragment.getActivity();
                        if (activity instanceof nz9) {
                        }
                    } else {
                        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
                    }
                } else {
                    k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
                }
                return objN;
            case 18:
                o7l o7lVar3 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar3.getClass();
                wce wceVar14 = (wce) ((rk5) obj2);
                wceVar14.F0(1259414696);
                float fFloatValue = ((Number) ((hb1) obj4).e()).floatValue();
                o7l o7lVarB = mwr.B(o7lVar3, fFloatValue, fFloatValue, bb20.k);
                wceVar14.w(false);
                return o7lVarB;
            case 19:
                pu00 pu00Var = (pu00) obj4;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar15 = (wce) rk5Var12;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    String str3 = pu00Var.g;
                    zfx.b.getClass();
                    mbj.W(0, wceVar15, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.C, 7), str3);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 20:
                tnt tntVar = (tnt) obj4;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((zu00) obj).getClass();
                wce wceVar16 = (wce) rk5Var13;
                if (wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    el20 el20Var = (el20) tntVar.b;
                    ol20 ol20VarA = r7j.a(wceVar16);
                    if (ol20VarA == null) {
                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return null;
                    }
                    uw00 uw00Var = (uw00) s9j.A(ol20VarA, tos.a.b(uw00.class), null, el20Var, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
                    scj.q((pu00) hvo.u((g1s) uw00Var.e.e, wceVar16, 0).getValue(), uw00Var, ut3.J0(phw.d(l7lVar, 1.0f), 0.0f, ((fp9) wceVar16.n(q7j.a)).b, 0.0f, 0.0f, 13), wceVar16, 64, 0);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 21:
                dv00 dv00Var = (dv00) obj4;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar17 = (wce) rk5Var14;
                if (wceVar17.t0(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    tfg tfgVar = dv00Var.e;
                    zfx.b.getClass();
                    shj.I(tfgVar, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.I, 7), wceVar17, 0);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 22:
                ook ookVar2 = (ook) obj;
                znk znkVar2 = (znk) obj2;
                ookVar2.getClass();
                znkVar2.getClass();
                jdq jdqVarS2 = znkVar2.S(((b96) obj3).a);
                float fFloatValue2 = ((Number) ((exx) obj4).a.e()).floatValue();
                if (fFloatValue2 > 0.0f) {
                    fFloatValue2 = 0.0f;
                }
                float f = jdqVarS2.c + fFloatValue2;
                return ook.w0(ookVar2, jdqVarS2.b, gmk.b(f >= 0.0f ? f : 0.0f), new uyc(jdqVarS2, fFloatValue2, (byte) 5));
            case 23:
                z110 z110Var = (z110) obj4;
                jdu jduVar = (jdu) obj;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue18 & 6) == 0) {
                    iIntValue18 |= ((wce) rk5Var15).h(jduVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar18 = (wce) rk5Var15;
                if (wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 19) != 18)) {
                    coj.c(jduVar, z110Var, null, 0.0f, 1, wceVar18, (iIntValue18 & 14) | 24576, 6);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 24:
                a210 a210Var = (a210) obj4;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar19 = (wce) rk5Var16;
                if (wceVar19.t0(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar19, 48);
                    int iHashCode2 = Long.hashCode(wceVar19.T);
                    q2q q2qVarP2 = wceVar19.p();
                    o7l o7lVarF2 = e78.F(wceVar19, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar19.J0();
                    if (wceVar19.S) {
                        wceVar19.o(vuhVar2);
                    } else {
                        wceVar19.U0();
                    }
                    h7z.f(wceVar19, iduVarA, ik5.g);
                    h7z.f(wceVar19, q2qVarP2, ik5.f);
                    h7z.b(wceVar19, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar19, ik5.k);
                    h7z.f(wceVar19, o7lVarF2, ik5.d);
                    h1r h1rVar = i1r.Companion;
                    i1r i1rVar = a210Var.a;
                    h1rVar.getClass();
                    h1r.a(i1rVar).a(phw.n(l7lVar, k1r.Medium.m558getHeightD9Ej5fM()), wceVar19, 0);
                    vlf.u.I(new bpy(R.string.turn_by_turn_free_preview_toast), new uvh(1.0f, true), null, m29.d, null, 0, 0, null, null, null, wceVar19, 0, 0, 1012);
                    wceVar19.w(true);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ycp ycpVar = (ycp) obj4;
                jdu jduVar2 = (jdu) obj;
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                jduVar2.getClass();
                if ((iIntValue20 & 6) == 0) {
                    iIntValue20 |= ((wce) rk5Var17).h(jduVar2) ? (byte) 4 : (byte) 2;
                }
                wce wceVar20 = (wce) rk5Var17;
                if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 19) != 18)) {
                    if (ycpVar.b) {
                        wceVar20.F0(-1155422121);
                        evg evgVar = evg.i;
                        pm9 pm9Var = ycpVar.a;
                        Object objO5 = wceVar20.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new ux00(b2);
                            wceVar20.R0(objO5);
                        }
                        evgVar.s(pm9Var, (Function0) objO5, m8g.Medium, null, wceVar20, 25008);
                        wceVar20.w(false);
                    } else {
                        wceVar20.F0(-1155218389);
                        wceVar20.w(false);
                    }
                    vlf vlfVar = vlf.u;
                    zfx.b.getClass();
                    vlfVar.I(new bpy(R.string.park_download_ui_alert_started), jduVar2.a(1.0f, ut3.J0(l7l.b, y29.C, 0.0f, 0.0f, 0.0f, 14), true), null, m29.d, null, 2, 4, null, null, null, wceVar20, 1769472, 0, 916);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ccc cccVar = (ccc) obj4;
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar21 = (wce) rk5Var18;
                if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    vlf vlfVar2 = vlf.u;
                    String displayName = cccVar.getDisplayName();
                    vlfVar2.I(yjx.g(displayName, displayName), null, null, null, null, 0, 0, null, null, null, wceVar21, 0, 0, 1022);
                } else {
                    wceVar21.w0();
                }
                return Unit.a;
            default:
                ll20 ll20Var = (ll20) obj4;
                nnl nnlVar3 = (nnl) obj;
                rk5 rk5Var19 = (rk5) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                if ((iIntValue22 & 6) == 0) {
                    iIntValue22 |= ((wce) rk5Var19).h(nnlVar3) ? (byte) 4 : (byte) 2;
                }
                wce wceVar22 = (wce) rk5Var19;
                if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 19) != 18)) {
                    tra traVarQ = waj.Q(ll20Var);
                    Object obj9 = nnlVar3.b;
                    LinkedHashMap linkedHashMap = traVarQ.c;
                    Object obj10 = linkedHashMap.get(obj9);
                    Object obj11 = obj10;
                    if (obj10 == null) {
                        ll20 ll20Var2 = new ll20();
                        linkedHashMap.put(obj9, ll20Var2);
                        obj11 = ll20Var2;
                    }
                    ll20 ll20Var3 = (ll20) obj11;
                    iqu iquVar = (iqu) wceVar22.n(n7j.a);
                    Object objO6 = wceVar22.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new ml20(iquVar, ll20Var3);
                        wceVar22.R0(objO6);
                    }
                    isg.b(r7j.a.a((ml20) objO6), szr.K(1108866301, wceVar22, new by2(nnlVar3, (byte) 3)), wceVar22, 56);
                } else {
                    wceVar22.w0();
                }
                return Unit.a;
        }
    }
}
