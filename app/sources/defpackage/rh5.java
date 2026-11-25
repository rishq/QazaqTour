package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rh5 implements y3e {
    public final /* synthetic */ byte b;

    public /* synthetic */ rh5(byte b) {
        this.b = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        byte b2 = 2;
        l7l l7lVar = l7l.b;
        byte b3 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    vlf vlfVar = vlf.u;
                    o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, y29.C, 1);
                    bpy bpyVar = new bpy(R.string.route_directions_subtitle);
                    uiy uiyVar = uiy.Size200;
                    mx8 mx8Var = zfx.a;
                    vlfVar.I(bpyVar, o7lVarH0, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 996);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    r2j.f(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    vlf.u.I(new bpy(R.string.custom_route_details_rename_route), null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 0, 1022);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    vlf.u.I(new bpy(R.string.custom_route_details_suggest_new_trail), null, null, null, null, 0, 0, null, null, null, wceVar4, 0, 0, 1022);
                } else {
                    wceVar4.w0();
                }
                break;
            case 4:
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    vlf.u.I(new bpy(R.string.custom_route_details_delete), null, null, null, null, 0, 0, null, null, null, wceVar5, 0, 0, 1022);
                } else {
                    wceVar5.w0();
                }
                break;
            case 5:
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    vlf.u.I(new bpy(R.string.export_route_menu), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                } else {
                    wceVar6.w0();
                }
                break;
            case 6:
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    vlf.u.I(new bpy(R.string.hike_together_invite_friends), null, null, null, null, 0, 0, null, null, null, wceVar7, 0, 0, 1022);
                } else {
                    wceVar7.w0();
                }
                break;
            case 7:
                tfg tfgVar = (tfg) obj;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                tfgVar.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((wce) rk5Var8).h(tfgVar) ? 4 : 2;
                }
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    t2a t2aVar = (t2a) mri.F(tfgVar);
                    if (t2aVar == null) {
                        wceVar8.F0(1867851578);
                    } else {
                        wceVar8.F0(1867851579);
                        waj.i(t2aVar, null, wceVar8, 0, 2);
                    }
                    wceVar8.w(false);
                } else {
                    wceVar8.w0();
                }
                break;
            case 8:
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    bx9 bx9Var = biw.a;
                    jy9.G.G(6, wceVar9, phw.d(l7lVar, 1.0f), false);
                } else {
                    wceVar9.w0();
                }
                break;
            case 9:
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    bx9 bx9Var2 = biw.a;
                    jy9.G.F(phw.o(l7lVar, 48.0f, 62.0f), 0.0f, false, wceVar10, 0, 6);
                } else {
                    wceVar10.w0();
                }
                break;
            case 10:
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((wce) rk5Var11).h(ik3Var) ? 4 : 2;
                }
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    float fC = ik3Var.c();
                    vlf vlfVar2 = vlf.u;
                    bpy bpyVar2 = b600.f.b;
                    uiy uiyVar2 = uiy.Size100;
                    vlfVar2.I(bpyVar2, ik3Var.a(l7lVar, jy9.f), null, null, uiyVar2, 0, 0, null, null, null, wceVar11, 24576, 0, 1004);
                    bpy bpyVar3 = d600.f.b;
                    ka3 ka3Var = jy9.c;
                    o7l o7lVarA = ik3Var.a(l7lVar, ka3Var);
                    boolean zE = wceVar11.e(fC);
                    Object objO0 = wceVar11.o0();
                    pk5 pk5Var = qk5.a;
                    if (zE || objO0 == pk5Var) {
                        objO0 = new z24(fC, b3);
                        wceVar11.R0(objO0);
                    }
                    vlfVar2.I(bpyVar3, vbh.S(o7lVarA, (y3e) objO0), null, null, uiyVar2, 0, 0, null, null, null, wceVar11, 24576, 0, 1004);
                    bpy bpyVar4 = c600.f.b;
                    o7l o7lVarA2 = ik3Var.a(l7lVar, ka3Var);
                    boolean zE2 = wceVar11.e(fC);
                    Object objO1 = wceVar11.o0();
                    if (zE2 || objO1 == pk5Var) {
                        objO1 = new z24(fC, b2);
                        wceVar11.R0(objO1);
                    }
                    vlfVar2.I(bpyVar4, vbh.S(o7lVarA2, (y3e) objO1), null, null, uiyVar2, 0, 0, null, null, null, wceVar11, 24576, 0, 1004);
                    vlfVar2.I(e600.f.b, ik3Var.a(l7lVar, jy9.h), null, null, uiyVar2, 0, 0, null, null, null, wceVar11, 24576, 0, 1004);
                } else {
                    wceVar11.w0();
                }
                break;
            case 11:
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    zfx.b.getClass();
                    e78.d(wceVar12, phw.g(l7lVar, y29.E));
                } else {
                    wceVar12.w0();
                }
                break;
            case 12:
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    gn1.l(phw.i(l7lVar, gn1.C(wceVar13), 0.0f, 2), wceVar13, 0);
                } else {
                    wceVar13.w0();
                }
                break;
            case 13:
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    gn1.l(phw.i(l7lVar, gn1.C(wceVar14), 0.0f, 2), wceVar14, 0);
                } else {
                    wceVar14.w0();
                }
                break;
            case 14:
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((iwh) obj).getClass();
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    gn1.l(phw.i(l7lVar, gn1.C(wceVar15), 0.0f, 2), wceVar15, 0);
                } else {
                    wceVar15.w0();
                }
                break;
            case 15:
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar16 = (wce) rk5Var16;
                if (wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode = Long.hashCode(wceVar16.T);
                    q2q q2qVarP = wceVar16.p();
                    o7l o7lVarF = e78.F(wceVar16, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar16.J0();
                    if (wceVar16.S) {
                        wceVar16.o(vuhVar);
                    } else {
                        wceVar16.U0();
                    }
                    h7z.f(wceVar16, mokVarC, ik5.g);
                    h7z.f(wceVar16, q2qVarP, ik5.f);
                    h7z.b(wceVar16, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar16, ik5.k);
                    h7z.f(wceVar16, o7lVarF, ik5.d);
                    hct hctVar = hct.k;
                    mx8 mx8Var2 = zfx.a;
                    hctVar.g(0, 2, wceVar16, null, l29.d);
                    wceVar16.w(true);
                } else {
                    wceVar16.w0();
                }
                break;
            case 16:
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar17 = (wce) rk5Var17;
                if (!wceVar17.t0(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    wceVar17.w0();
                }
                break;
            case 17:
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar18 = (wce) rk5Var18;
                if (!wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    wceVar18.w0();
                }
                break;
            case 18:
                rk5 rk5Var19 = (rk5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar19 = (wce) rk5Var19;
                if (wceVar19.t0(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarW = phw.w(phw.e(l7lVar2, 1.0f), 3);
                    idu iduVarA = hdu.a(al6.b, jy9.l, wceVar19, 0);
                    int iHashCode2 = Long.hashCode(wceVar19.T);
                    q2q q2qVarP2 = wceVar19.p();
                    o7l o7lVarF2 = e78.F(wceVar19, o7lVarW);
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
                    vlf vlfVar3 = vlf.u;
                    bpy bpyVar5 = new bpy(R.string.explore_offline_empty_downloads_title);
                    riy riyVar = riy.Size500;
                    zfx.b.getClass();
                    vlfVar3.y(bpyVar5, phd.b(1.0f, ut3.J0(l7lVar2, 0.0f, y29.H, 0.0f, y29.G, 5), true), null, null, riyVar, null, null, 0, 0, null, wceVar19, 24576, 0, 1004);
                    wceVar19.w(true);
                } else {
                    wceVar19.w0();
                }
                break;
            case 19:
                rk5 rk5Var20 = (rk5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar20 = (wce) rk5Var20;
                if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    wq60.g(wceVar20, 0);
                } else {
                    wceVar20.w0();
                }
                break;
            case 20:
                rk5 rk5Var21 = (rk5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar21 = (wce) rk5Var21;
                if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    vlf.u.y(new bpy(R.string.smart_downloads_other_downloads_header), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 20.0f, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar21, 24624, 0, 1004);
                } else {
                    wceVar21.w0();
                }
                break;
            case 21:
                rk5 rk5Var22 = (rk5) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar22 = (wce) rk5Var22;
                if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    zfx.b.getClass();
                    j62.i(ut3.H0(l7lVar, 0.0f, y29.G, 1), hz8.d.d(wceVar22), 0.0f, wceVar22, 0, 12);
                } else {
                    wceVar22.w0();
                }
                break;
            case 22:
                t9v t9vVar = (t9v) obj;
                rk5 rk5Var23 = (rk5) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                t9vVar.getClass();
                if ((iIntValue23 & 6) == 0) {
                    iIntValue23 |= ((wce) rk5Var23).h(t9vVar) ? 4 : 2;
                }
                wce wceVar23 = (wce) rk5Var23;
                if (wceVar23.t0(iIntValue23 & 1, (iIntValue23 & 19) != 18)) {
                    e9j.t(t9vVar, wceVar23, iIntValue23 & 14);
                } else {
                    wceVar23.w0();
                }
                break;
            case 23:
                rk5 rk5Var24 = (rk5) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar24 = (wce) rk5Var24;
                if (wceVar24.t0(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    jy9 jy9Var = jy9.t;
                    zfx.b.getClass();
                    jy9Var.D(ut3.H0(l7lVar, 0.0f, y29.H, 1), null, 0.0f, wceVar24, 0, 6);
                } else {
                    wceVar24.w0();
                }
                break;
            case 24:
                rk5 rk5Var25 = (rk5) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar25 = (wce) rk5Var25;
                if (wceVar25.t0(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    vlf vlfVar4 = vlf.u;
                    bpy bpyVar6 = new bpy(R.string.share_guide_overflow_option);
                    mx8 mx8Var3 = zfx.a;
                    vlfVar4.I(bpyVar6, null, null, m29.d, null, 0, 0, null, null, null, wceVar25, 0, 0, 1014);
                } else {
                    wceVar25.w0();
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rk5 rk5Var26 = (rk5) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar26 = (wce) rk5Var26;
                if (wceVar26.t0(iIntValue26 & 1, (iIntValue26 & 17) != 16)) {
                    vlf vlfVar5 = vlf.u;
                    bpy bpyVar7 = new bpy(R.string.leave_feedback_guide_overflow_option);
                    mx8 mx8Var4 = zfx.a;
                    vlfVar5.I(bpyVar7, null, null, m29.d, null, 0, 0, null, null, null, wceVar26, 0, 0, 1014);
                } else {
                    wceVar26.w0();
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rk5 rk5Var27 = (rk5) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar27 = (wce) rk5Var27;
                if (wceVar27.t0(iIntValue27 & 1, (iIntValue27 & 17) != 16)) {
                    e250.v(wceVar27, 0);
                } else {
                    wceVar27.w0();
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                rk5 rk5Var28 = (rk5) obj2;
                int iIntValue28 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar28 = (wce) rk5Var28;
                if (wceVar28.t0(iIntValue28 & 1, (iIntValue28 & 17) != 16)) {
                    b39.b(sao.z((Context) wceVar28.n(AndroidCompositionLocals_androidKt.b)), false, null, doj.d, wceVar28, 3120, 4);
                } else {
                    wceVar28.w0();
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rk5 rk5Var29 = (rk5) obj2;
                int iIntValue29 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar29 = (wce) rk5Var29;
                if (wceVar29.t0(iIntValue29 & 1, (iIntValue29 & 17) != 16)) {
                    doj.s(wceVar29, 0);
                } else {
                    wceVar29.w0();
                }
                break;
            default:
                rk5 rk5Var30 = (rk5) obj2;
                int iIntValue30 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar30 = (wce) rk5Var30;
                if (wceVar30.t0(iIntValue30 & 1, (iIntValue30 & 17) != 16)) {
                    b0f.e(phw.d(l7lVar, 1.0f), 0.0f, null, false, wceVar30, 6, 14);
                } else {
                    wceVar30.w0();
                }
                break;
        }
        return Unit.a;
    }
}
