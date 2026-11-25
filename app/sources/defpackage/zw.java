package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import com.mapbox.geojson.Point;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zw implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ zw(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        fk3 fk3Var = fk3.a;
        l7l l7lVar = l7l.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9.r.E(new bpy(R.string.navigator_airplane_mode_battery_modal_cta), null, this.c, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                nw4.k(function0, (rk5) obj, p45.i0(7));
                break;
            case 2:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    jy9.r.t(new bpy(R.string.navigate), null, this.c, null, xp3.MEDIUM, false, false, null, null, 0, 0, wceVar2, 24624, 0, 4072);
                } else {
                    wceVar2.w0();
                }
                break;
            case 3:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    jy9.r.E(new bpy(R.string.saved_activities_null_cta), null, this.c, phw.e(l7lVar, 1.0f), xp3.MEDIUM, false, false, null, null, 0, 0, wceVar3, 27696, 4064);
                } else {
                    wceVar3.w0();
                }
                break;
            case 4:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    v5g.f(new w8g(R.drawable.ic_denali_question_subtle), a8g.SMALL, this.c, uq50.d0(wceVar4, R.string.observation_question_click_action), uq50.d0(wceVar4, R.string.observation_question_content_description), null, wceVar4, 48, 32);
                } else {
                    wceVar4.w0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                oy2.u(function0, (rk5) obj, p45.i0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                wx4.a(function0, (rk5) obj, p45.i0(1));
                break;
            case 7:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    jy9Var.y(new bpy(R.string.garmin_settings_upgrade_to_plus_cta), new bpy(R.string.garmin_settings_upgrade_to_plus_cta), this.c, ut3.J0(o7lVarE, 0.0f, y29.G, 0.0f, 0.0f, 13), xp3.SMALL, false, false, null, null, 0, 0, wceVar5, 24576, 4064);
                } else {
                    wceVar5.w0();
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                v5g.A(function0, (rk5) obj, p45.i0(1));
                break;
            case 9:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    jy9 jy9Var2 = jy9.r;
                    bpy bpyVar = new bpy(R.string.pro_upsell_error_purchasing_button_dialog);
                    boolean zH = wceVar6.h(function0);
                    Object objO0 = wceVar6.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new aj(function0, (byte) 26);
                        wceVar6.R0(objO0);
                    }
                    jy9Var2.E(bpyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar6, 48, 4088);
                } else {
                    wceVar6.w0();
                }
                break;
            case 10:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    jy9.r.E(new bpy(R.string.pro_upsell_error_purchasing_button_dialog), null, this.c, null, null, false, false, null, null, 0, 0, wceVar7, 48, 4088);
                } else {
                    wceVar7.w0();
                }
                break;
            case 11:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    f6j.i(R.drawable.illustration_denali_binoculars, new bpy(R.string.guide_error_null_state_title), new bpy(R.string.guide_section_error_null_state_description), new bpy(R.string.retry), yg8.n(phw.e(l7lVar, 1.0f), py8.d.d(wceVar8), bb20.k), this.c, null, 0.0f, wceVar8, 0, 192);
                } else {
                    wceVar8.w0();
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                ta20.h(function0, (rk5) obj, p45.i0(1));
                break;
            case 13:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar9.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1935373313, wceVar9, new zw(function0, (byte) 14)), wceVar9, 3072, 6);
                } else {
                    wceVar9.w0();
                }
                break;
            case 14:
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    jy9 jy9Var3 = jy9.r;
                    bpy bpyVar2 = new bpy(R.string.timeline_feed_button_text_cta);
                    bpy bpyVar3 = new bpy(R.string.timeline_feed_button_text_cta);
                    mx8 mx8Var = mx8.a;
                    jy9Var3.y(bpyVar2, bpyVar3, this.c, null, null, false, false, c9g.b, bx8.g, 0, 0, wceVar10, 12582912, 3704);
                } else {
                    wceVar10.w0();
                }
                break;
            case 15:
                j7i j7iVar = (j7i) obj2;
                ((l8i) obj).getClass();
                j7iVar.getClass();
                if (j7iVar == j7i.ON_PAUSE) {
                    function0.invoke();
                }
                break;
            case 16:
                rk5 rk5Var11 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    jy9 jy9Var4 = jy9.r;
                    bpy bpyVar4 = new bpy(R.string.challenges_cta_share_achievement);
                    bpy bpyVar5 = new bpy(R.string.challenges_cta_share_achievement);
                    o7l o7lVarO = o41.O(phw.e(fk3Var.a(l7lVar, jy9.j), 1.0f));
                    zfx.b.getClass();
                    jy9Var4.E(bpyVar4, bpyVar5, this.c, ut3.G0(o7lVarO, y29.G, y29.C), null, false, false, null, null, 0, 0, wceVar11, 0, 4080);
                } else {
                    wceVar11.w0();
                }
                break;
            case 17:
                ((Integer) obj2).getClass();
                eg4.u(function0, (rk5) obj, p45.i0(7));
                break;
            case 18:
                rk5 rk5Var12 = (rk5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    zfx.b.getClass();
                    o7l o7lVarC = b.c(phw.o(l7lVar, y29.u, auh.c), false, uq50.d0(wceVar12, R.string.accessibility_map_overlay_stack_expand), new put(0), this.c, 9);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode = Long.hashCode(wceVar12.T);
                    q2q q2qVarP = wceVar12.p();
                    o7l o7lVarF = e78.F(wceVar12, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, mokVarC, ik5.g);
                    h7z.f(wceVar12, q2qVarP, ik5.f);
                    h7z.b(wceVar12, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar12, ik5.k);
                    h7z.f(wceVar12, o7lVarF, ik5.d);
                    ofj ofjVar = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    ofjVar.o(bx8.u, null, null, m8g.ExtraSmall, l29.d, wceVar12, 3120, 4);
                    wceVar12.w(true);
                } else {
                    wceVar12.w0();
                }
                break;
            case 19:
                rk5 rk5Var13 = (rk5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    fb20.j.l(function0, wceVar13, 48);
                } else {
                    wceVar13.w0();
                }
                break;
            case 20:
                rk5 rk5Var14 = (rk5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    jy9.r.A(new bpy(R.string.live_cue_sheet_collapse_button), null, this.c, ut3.J0(o41.O(fk3Var.a(l7lVar, jy9.j)), 0.0f, 0.0f, 0.0f, y29.G, 7), null, false, null, null, 0, 0, wceVar14, 48, 4080);
                } else {
                    wceVar14.w0();
                }
                break;
            case 21:
                rk5 rk5Var15 = (rk5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    jy9.r.E(new bpy(R.string.map_overlay_limit_dialog_button), null, this.c, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar15, 3120, 4080);
                } else {
                    wceVar15.w0();
                }
                break;
            case 22:
                ((Integer) obj2).getClass();
                e9j.m(function0, (rk5) obj, p45.i0(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                e9j.b(function0, (rk5) obj, p45.i0(1));
                break;
            case 24:
                ((Boolean) obj2).booleanValue();
                ((Point) obj).getClass();
                function0.invoke();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                shj.i(function0, (rk5) obj, p45.i0(1));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                q2j.E(function0, (rk5) obj, p45.i0(1));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                chj.s(function0, (rk5) obj, p45.i0(1));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                shj.D(function0, (rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var16 = (rk5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                wce wceVar16 = (wce) rk5Var16;
                if (wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    dl5.t(this.c, null, null, null, null, null, 0L, null, wceVar16, 0, 254);
                } else {
                    wceVar16.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zw(Function0 function0, int i, byte b) {
        this.b = b;
        this.c = function0;
    }
}
