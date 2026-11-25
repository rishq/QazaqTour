package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dy implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dy(owm owmVar, o7l o7lVar, int i, int i2) {
        this.b = (byte) 3;
        this.d = owmVar;
        this.e = o7lVar;
        this.c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boq boqVar;
        wce wceVar;
        byte b = this.b;
        fk3 fk3Var = fk3.a;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        boolean z = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cvt.b((gy) obj4, z, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                u84.l((o01) obj4, z, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                Function1 function1 = (Function1) obj3;
                os1 os1Var = (os1) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    vlf vlfVar = vlf.j;
                    o7l o7lVarA = fk3Var.a(l7lVar, jy9.c);
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    x8g x8gVar = bx8.D;
                    a8g a8gVar = a8g.SMALL;
                    w19 w19Var = w19.d;
                    ufx ufxVar = l29.d;
                    z7g z7gVar = x7g.b;
                    boolean zH = wceVar2.h(function1);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new q0(function1, HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    vlfVar.o(true, x8gVar, null, null, ufxVar, w19Var, a8gVar, c9g.b, z7gVar, o7lVarA, (Function0) objO0, wceVar2, 920128902, 0);
                    o7l o7lVarA2 = fk3Var.a(l7lVar, jy9.e);
                    x05 x05VarA = v05.a(new j42(y29.D, false, null), jy9.q, wceVar2, 48);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarA2);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    long jD = w19Var.d(wceVar2);
                    owt owtVar = pwt.a;
                    o7l o7lVarN = yg8.n(l7lVar, jD, owtVar);
                    x8g x8gVar2 = ex8.i;
                    String strD0 = uq50.d0(wceVar2, R.string.landmark_lens_onboarding_info_button_content_description);
                    String strD1 = uq50.d0(wceVar2, R.string.landmark_lens_onboarding_info_button_content_description);
                    boolean zH2 = wceVar2.h(function1);
                    Object objO1 = wceVar2.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new q0(function1, (byte) 14);
                        wceVar2.R0(objO1);
                    }
                    vlfVar.r(x8gVar2, strD0, strD1, o7lVarN, false, a8gVar, null, null, (Function0) objO1, wceVar2, 196608, 208);
                    if (z) {
                        wceVar2.F0(2064006578);
                        o7l o7lVarN2 = yg8.n(l7lVar, w19Var.d(wceVar2), owtVar);
                        x8g x8gVar3 = gx8.o;
                        String strD2 = uq50.d0(wceVar2, R.string.ar_finder_recenter_button_content_description);
                        String strD3 = uq50.d0(wceVar2, R.string.ar_finder_recenter_button_click_label);
                        boolean zH3 = wceVar2.h(function1);
                        Object objO2 = wceVar2.o0();
                        if (zH3 || objO2 == pk5Var) {
                            objO2 = new q0(function1, (byte) 15);
                            wceVar2.R0(objO2);
                        }
                        vlfVar.r(x8gVar3, strD2, strD3, o7lVarN2, false, a8gVar, null, null, (Function0) objO2, wceVar2, 196608, 208);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(2064674070);
                        wceVar2.w(false);
                    }
                    o2o.i(os1Var, function1, wceVar2, 0);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                ((owm) obj4).W(p45.i0(1), z ? 1 : 0, (rk5) obj, (o7l) obj3);
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                tb20.c(z, (th3) obj4, (gh5) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                ((nk6) obj4).h((tfg) obj3, z, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                ((nk6) obj4).b((zj6) obj3, z, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 7:
                w5x w5xVar = (w5x) obj4;
                Function0 function0 = (Function0) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var2;
                if (!wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wceVar3.w0();
                } else if (z) {
                    wceVar3.F0(-885650661);
                    uor uorVar = (uor) w5xVar.getValue();
                    zfx.b.getClass();
                    float f = y29.E;
                    tor.c(uorVar, function0, ut3.J0(l7l.b, f, 0.0f, f, f, 2), wceVar3, 0, 0);
                    wceVar3.w(false);
                } else {
                    wceVar3.F0(-885233587);
                    wceVar3.w(false);
                }
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                mwr.i((je8) obj4, z, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                uf30.w((x8g) obj4, z, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                cb60.e((gf30) obj4, z, (o7l) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                ra9.a((qa9) obj4, (o7l) obj3, z, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                rgb.a((o7l) obj4, z, (gh5) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                wac.d((iac) obj4, z, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                psg.n((tfg) obj4, z, (duh) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                g8g g8gVar = (g8g) obj4;
                List list = (List) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                e0t e0tVar = e0t.j;
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    int i = h8g.a[g8gVar.ordinal()];
                    if (i == 1) {
                        wceVar4.F0(154054259);
                        o7l o7lVarV0 = ut3.V0(l7lVar, czg.Min);
                        x05 x05VarA2 = v05.a(new j42(0.0f, true, new b31((byte) 25)), jy9.o, wceVar4, 6);
                        int iHashCode2 = Long.hashCode(wceVar4.T);
                        q2q q2qVarP2 = wceVar4.p();
                        o7l o7lVarF2 = e78.F(wceVar4, o7lVarV0);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar4.J0();
                        if (wceVar4.S) {
                            wceVar4.o(vuhVar2);
                        } else {
                            wceVar4.U0();
                        }
                        h7z.f(wceVar4, x05VarA2, ik5.g);
                        h7z.f(wceVar4, q2qVarP2, ik5.f);
                        h7z.b(wceVar4, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar4, ik5.k);
                        h7z.f(wceVar4, o7lVarF2, ik5.d);
                        wceVar4.F0(1774790063);
                        int i2 = 0;
                        for (Object obj5 : list) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                iz4.p();
                                throw null;
                            }
                            f8g f8gVar = (f8g) obj5;
                            boolean zF = wceVar4.f(i2);
                            Object objO3 = wceVar4.o0();
                            if (zF || objO3 == pk5Var) {
                                objO3 = new ng2(i2, (byte) 10);
                                wceVar4.R0(objO3);
                            }
                            e0tVar.r(f8gVar, yhv.c(l7lVar, false, (Function1) objO3), wceVar4, 384);
                            if (!z || i2 >= iz4.i(list)) {
                                wceVar4.F0(832746780);
                                wceVar4.w(false);
                            } else {
                                wceVar4.F0(832667017);
                                e0tVar.p(wceVar4, 6);
                                wceVar4.w(false);
                            }
                            i2 = i3;
                        }
                    } else {
                        if (i != 2) {
                            throw yjx.p(wceVar4, -1241957536, false);
                        }
                        wceVar4.F0(154887477);
                        o7l o7lVarU0 = ut3.u0(l7lVar, czg.Min);
                        idu iduVarA = hdu.a(new j42(0.0f, true, new b31((byte) 25)), jy9.l, wceVar4, 6);
                        int iHashCode3 = Long.hashCode(wceVar4.T);
                        q2q q2qVarP3 = wceVar4.p();
                        o7l o7lVarF3 = e78.F(wceVar4, o7lVarU0);
                        jk5.j0.getClass();
                        vuh vuhVar3 = ik5.b;
                        wceVar4.J0();
                        if (wceVar4.S) {
                            wceVar4.o(vuhVar3);
                        } else {
                            wceVar4.U0();
                        }
                        h7z.f(wceVar4, iduVarA, ik5.g);
                        h7z.f(wceVar4, q2qVarP3, ik5.f);
                        h7z.b(wceVar4, Integer.valueOf(iHashCode3), ik5.j);
                        h7z.e(wceVar4, ik5.k);
                        h7z.f(wceVar4, o7lVarF3, ik5.d);
                        wceVar4.F0(-1682986684);
                        int i4 = 0;
                        for (Object obj6 : list) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                iz4.p();
                                throw null;
                            }
                            f8g f8gVar2 = (f8g) obj6;
                            boolean zF2 = wceVar4.f(i4);
                            Object objO4 = wceVar4.o0();
                            if (zF2 || objO4 == pk5Var) {
                                objO4 = new ng2(i4, (byte) 11);
                                wceVar4.R0(objO4);
                            }
                            e0tVar.r(f8gVar2, yhv.c(l7lVar, false, (Function1) objO4), wceVar4, 384);
                            if (!z || i4 >= iz4.i(list)) {
                                wceVar4.F0(1174948261);
                                wceVar4.w(false);
                            } else {
                                wceVar4.F0(1174870420);
                                e0tVar.C(wceVar4, 6);
                                wceVar4.w(false);
                            }
                            i4 = i5;
                        }
                    }
                    jwo.r(wceVar4, false, true, false);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 16:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.collab_list_invite_info_dialog_confirm);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    boolean zJ = wceVar5.j(inviteInformationModalDialog);
                    Object objO5 = wceVar5.o0();
                    if (zJ || objO5 == pk5Var) {
                        objO5 = new y2e((Object) uhlVar, (Object) inviteInformationModalDialog, (byte) 20);
                        wceVar5.R0(objO5);
                    }
                    jy9Var.E(bpyVar, null, (Function0) objO5, o7lVarE, null, false, this.c, null, null, 0, 0, wceVar5, 3120, 4016);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 17:
                ith ithVar = (ith) obj4;
                Function0 function2 = (Function0) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    hj30.m(ithVar.c(), this.c, ithVar instanceof fth, function2, null, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                l3j.b(z, (a8g) obj4, (Function0) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 19:
                fc3 fc3Var = (fc3) obj4;
                tfg tfgVar = (tfg) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    o7l o7lVarV = u8o.v(phw.d(l7lVar, 1.0f), fc3Var);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode4 = Long.hashCode(wceVar7.T);
                    q2q q2qVarP4 = wceVar7.p();
                    o7l o7lVarF4 = e78.F(wceVar7, o7lVarV);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar4);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, mokVarC, ik5.g);
                    h7z.f(wceVar7, q2qVarP4, ik5.f);
                    h7z.b(wceVar7, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar7, ik5.k);
                    h7z.f(wceVar7, o7lVarF4, ik5.d);
                    if (z) {
                        wceVar7.F0(551108157);
                        Object objO6 = wceVar7.o0();
                        if (objO6 == pk5Var) {
                            objO6 = new bek((byte) 22);
                            wceVar7.R0(objO6);
                        }
                        szr.b((Function1) objO6, ut3.F0(fk3Var.a(l7lVar, jy9.k), y29.C), null, wceVar7, 6, 4);
                        wceVar7.w(false);
                    } else {
                        wceVar7.F0(551494479);
                        wceVar7.w(false);
                    }
                    isi.l(tfgVar, dlo.d, true, true, wceVar7, 27654, 0);
                    wceVar7.w(true);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                c8j.c((gso) obj4, z, (Function1) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 21:
                boq boqVar2 = (boq) obj4;
                w5x w5xVar2 = (w5x) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    foq foqVar = (foq) w5xVar2.getValue();
                    boolean zJ2 = wceVar8.j(boqVar2);
                    Object objO7 = wceVar8.o0();
                    if (zJ2 || objO7 == pk5Var) {
                        boqVar = boqVar2;
                        tam tamVar = new tam(0, boqVar, boq.class, "onShowMoreReviews", "onShowMoreReviews()V", 0, (byte) 17);
                        wceVar8.R0(tamVar);
                        objO7 = tamVar;
                    } else {
                        boqVar = boqVar2;
                    }
                    Function0 function3 = (Function0) ((dfh) objO7);
                    boolean zJ3 = wceVar8.j(boqVar);
                    Object objO8 = wceVar8.o0();
                    if (zJ3 || objO8 == pk5Var) {
                        hsk hskVar = new hsk(1, boqVar, boq.class, "onTrailClick", "onTrailClick-gfrnxcY(J)V", 0, (byte) 29);
                        wceVar8.R0(hskVar);
                        objO8 = hskVar;
                    }
                    Function1 function4 = (Function1) ((dfh) objO8);
                    boolean zJ4 = wceVar8.j(boqVar);
                    Object objO9 = wceVar8.o0();
                    if (zJ4 || objO9 == pk5Var) {
                        ijm ijmVar = new ijm(1, boqVar, boq.class, "onShowExtendedNearbyTrails", "onShowExtendedNearbyTrails(Z)V", 0, (byte) 0);
                        wceVar8.R0(ijmVar);
                        objO9 = ijmVar;
                    }
                    Function1 function5 = (Function1) ((dfh) objO9);
                    boolean zJ5 = wceVar8.j(boqVar);
                    Object objO10 = wceVar8.o0();
                    if (zJ5 || objO10 == pk5Var) {
                        ijm ijmVar2 = new ijm(1, boqVar, boq.class, "onSaveToListClick", "onSaveToListClick-gfrnxcY(J)V", 0, (byte) 1);
                        wceVar8.R0(ijmVar2);
                        objO10 = ijmVar2;
                    }
                    Function1 function6 = (Function1) ((dfh) objO10);
                    boolean zJ6 = wceVar8.j(boqVar);
                    Object objO11 = wceVar8.o0();
                    if (zJ6 || objO11 == pk5Var) {
                        wceVar = wceVar8;
                        mth mthVar = new mth(2, boqVar, boq.class, "onDownloadTrailClick", "onDownloadTrailClick-ropQjZ4(JJ)V", 0, (byte) 4);
                        wceVar.R0(mthVar);
                        objO11 = mthVar;
                    } else {
                        wceVar = wceVar8;
                    }
                    isi.t(foqVar, this.c, function3, null, function4, function5, function6, (Function2) ((dfh) objO11), null, wceVar, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                f9j.e(p45.i0(1), (rk5) obj, (Function0) obj4, (Function1) obj3, z);
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                iaj.j((vie) obj4, (vie) obj3, z, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                j61.o((agj) obj4, z, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                wpn wpnVar = (wpn) obj4;
                Function0 function7 = (Function0) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    boolean zJ7 = wceVar9.j(wpnVar);
                    Object objO12 = wceVar9.o0();
                    if (zJ7 || objO12 == pk5Var) {
                        hrm hrmVar = new hrm(0, wpnVar, wpn.class, "onUploadClick", "onUploadClick()V", 0, (byte) 17);
                        wceVar9.R0(hrmVar);
                        objO12 = hrmVar;
                    }
                    j61.q(0, wceVar9, (Function0) ((dfh) objO12), function7, z);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                syi.d((wkg) obj4, z, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                String str = (String) obj4;
                String str2 = (String) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var9;
                if (wceVar10.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    bti.A(str, str2, this.c, null, wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                a3j.g((mvp) obj4, (tfg) obj3, z, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                s7j.p((beq) obj4, (Function1) obj3, z, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ dy(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ dy(Object obj, Object obj2, boolean z, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ dy(Object obj, boolean z, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
    }

    public /* synthetic */ dy(Object obj, boolean z, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
    }

    public /* synthetic */ dy(Function1 function1, boolean z, os1 os1Var) {
        this.b = (byte) 2;
        this.e = function1;
        this.c = z;
        this.d = os1Var;
    }

    public /* synthetic */ dy(boolean z, Object obj, b4e b4eVar, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = b4eVar;
    }

    public /* synthetic */ dy(boolean z, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
    }
}
