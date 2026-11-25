package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fgp implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ fgp(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dl5.m(this.c, null, null, null, null, null, 0L, null, wceVar, 0, 254);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    e9j.o(0, wceVar2, null, function0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    jy9.r.E(new bpy(R.string.got_it), null, this.c, null, null, false, false, null, null, 0, 0, wceVar3, 48, 4088);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                scj.e(function0, (rk5) obj, p45.i0(1));
                break;
            case 4:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    zfx.b.getClass();
                    j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(j42Var, ia3Var, wceVar4, 0);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar4, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar4, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar4, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar4, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar4, o7lVarF, wa1Var4);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(al6.h, jy9.l, wceVar4, 54);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarE);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, iduVarA, wa1Var);
                    h7z.f(wceVar4, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                    uvh uvhVarC = sh5.c(wceVar4, o7lVarF2, wa1Var4, 1.0f, true);
                    x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar4, 0);
                    int iHashCode3 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP3 = wceVar4.p();
                    o7l o7lVarF3 = e78.F(wceVar4, uvhVarC);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA2, wa1Var);
                    h7z.f(wceVar4, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF3, wa1Var4);
                    vlf vlfVar = vlf.u;
                    vlfVar.J(new bpy(R.string.permit_information_reminder_title), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar4, 24576, 1006);
                    vlfVar.I(new bpy(R.string.permit_information_reminder_body), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar4, 24576, 0, 998);
                    wceVar4.w(true);
                    h1r h1rVar = i1r.Companion;
                    i1r i1rVar = i1r.Peak;
                    h1rVar.getClass();
                    h1r.a(i1rVar).e(k1r.Small, wceVar4, 6);
                    wceVar4.w(true);
                    jy9.r.t(new bpy(R.string.permit_information_choose_date), null, this.c, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar4, 3120, 0, 4080);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 5:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    jy9.r.E(new bpy(R.string.permit_reminder_set_dialog_okay), null, this.c, null, null, false, false, null, null, 0, 0, wceVar5, 48, 4088);
                } else {
                    wceVar5.w0();
                }
                break;
            case 6:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    vlf vlfVar2 = vlf.j;
                    o7l o7lVarA = fk3.a.a(ut3.F0(l7lVar, y29.C), jy9.e);
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    bx8 bx8Var = bx8.D;
                    a8g a8gVar = a8g.SMALL;
                    String strD0 = uq50.d0(wceVar6, R.string.review_accessibility_remove_photo);
                    String strD1 = uq50.d0(wceVar6, R.string.review_accessibility_remove_photo);
                    m29 m29Var = m29.d;
                    my8 my8Var = my8.d;
                    x7g x7gVar = x7g.b;
                    boolean zH = wceVar6.h(function0);
                    Object objO0 = wceVar6.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new zyp(function0, (byte) 1);
                        wceVar6.R0(objO0);
                    }
                    vlfVar2.o(true, bx8Var, strD0, strD1, m29Var, my8Var, a8gVar, c9g.b, x7gVar, o7lVarA, (Function0) objO0, wceVar6, 920125446, 0);
                } else {
                    wceVar6.w0();
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                s2j.r(function0, (rk5) obj, p45.i0(7));
                break;
            case 8:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    s2l.h.r(this.c, new bpy(R.string.accessibility_visitations_dropdown_menu_description), null, new bpy(R.string.visitations_dropdown_by_day), fu9.Small, false, null, wceVar7, 818085936);
                } else {
                    wceVar7.w0();
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                weq.b(function0, (rk5) obj, p45.i0(1));
                break;
            case 10:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    o7l o7lVarY = o41.Y(l7lVar);
                    mx8 mx8Var2 = zfx.a;
                    fk1.d(zvz.c, o7lVarY, szr.K(-790664579, wceVar8, new fgp(function0, (byte) 11)), null, py8.d.d(wceVar8), 0L, 0.0f, wceVar8, 1573254, 40);
                } else {
                    wceVar8.w0();
                }
                break;
            case 11:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    boolean zH2 = wceVar9.h(function0);
                    Object objO1 = wceVar9.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new zyp(function0, (byte) 4);
                        wceVar9.R0(objO1);
                    }
                    cn1.a((Function0) objO1, null, false, zvz.d, wceVar9, 24576, 14);
                } else {
                    wceVar9.w0();
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                l3j.a(function0, (rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                s9j.l(function0, (rk5) obj, p45.i0(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                mbj.b(function0, (rk5) obj, p45.i0(7));
                break;
            case 15:
                ((Integer) obj2).getClass();
                d3j.k(function0, (rk5) obj, p45.i0(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                vzd.e(function0, (rk5) obj, p45.i0(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                dl5.u(function0, (rk5) obj, p45.i0(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                dl5.g(function0, (rk5) obj, p45.i0(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                mbj.a(function0, (rk5) obj, p45.i0(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                qej.a(function0, (rk5) obj, p45.i0(1));
                break;
            case 21:
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    w2l.n.H0(ut3.H0(phw.v(phw.e(l7lVar, 1.0f), 3), 16.0f, 0.0f, 2), e62.a, null, Integer.valueOf(R.string.tagalong_tooltip_title), Integer.valueOf(R.string.tagalong_tooltip_subtitle), null, null, this.c, null, wceVar10, 3126, 5748);
                } else {
                    wceVar10.w0();
                }
                break;
            case 22:
                ((Integer) obj2).getClass();
                chj.w(function0, (rk5) obj, p45.i0(1));
                break;
            case 23:
                rk5 rk5Var11 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    vlf vlfVar3 = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    vlfVar3.G(bx8.D, uq50.d0(wceVar11, R.string.close_button_content_description), "Close", u2j.C(l7lVar, "upsell_close_button", wceVar11), false, a8g.SMALL, null, y7g.b, this.c, wceVar11, 12779904, 80);
                } else {
                    wceVar11.w0();
                }
                break;
            case 24:
                ((Integer) obj2).getClass();
                x2j.r(function0, (rk5) obj, p45.i0(1));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                x2j.v(function0, (rk5) obj, p45.i0(1));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rk5 rk5Var12 = (rk5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    jy9.r.B(new bpy(R.string.spotty_service_dialog_dont_show_again_cta), null, this.c, phw.e(l7lVar, 1.0f), null, false, false, null, 0, 0, wceVar12, 3120, 4080);
                } else {
                    wceVar12.w0();
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                zfj.y(function0, (rk5) obj, p45.i0(1));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rk5 rk5Var13 = (rk5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    jy9.r.B(new bpy(R.string.button_cancel), null, this.c, u2j.C(phw.e(l7lVar, 1.0f), "live_share_turn_off_cancel_button", wceVar13), null, false, false, null, 0, 0, wceVar13, 48, 4080);
                } else {
                    wceVar13.w0();
                }
                break;
            default:
                rk5 rk5Var14 = (rk5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    w2l w2lVar = w2l.n;
                    o7l o7lVarV = phw.v(phw.e(l7lVar, 1.0f), 3);
                    zfx.b.getClass();
                    w2lVar.H0(ut3.H0(o7lVarV, y29.E, 0.0f, 2), g62.a, null, Integer.valueOf(R.string.upload_route_tooltip), null, null, null, this.c, null, wceVar14, 3120, 6004);
                } else {
                    wceVar14.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ fgp(Function0 function0, int i, byte b) {
        this.b = b;
        this.c = function0;
    }
}
