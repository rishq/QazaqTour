package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.reviewedit.RecordingReviewEditBottomSheet;
import com.qazaqtour.qazaqtour.ui.report.issue.ReportIssueActivity;
import com.qazaqtour.qazaqtour.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.qazaqtour.growth.plus.upsell.ui.dialog.PurchaseErrorDialogFragment;
import com.qazaqtour.onboarding.ui.education.PlusEducationHubActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeFragment;
import com.qazaqtour.progresstrackerwidget.ProgressTrackerCompose;
import com.qazaqtour.report.conditions.ui.ReportConditionsActivity;
import com.qazaqtour.shared.premium.upsell.ui.embedded.i;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f8q implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f8q(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Continuation continuation = null;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        byte b2 = 9;
        byte b3 = 2;
        byte b4 = 1;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                iyi.e((l61) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((adq) obj3).e((rk5) obj, p45.i0(7));
                break;
            case 2:
                ((Integer) obj2).getClass();
                s7j.g((vgc) obj3, (rk5) obj, p45.i0(9));
                break;
            case 3:
                ((Integer) obj2).getClass();
                s7j.d((oa3) obj3, (rk5) obj, p45.i0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                s7j.c((x0) obj3, (rk5) obj, p45.i0(9));
                break;
            case 5:
                ((Integer) obj2).getClass();
                s7j.o((zdq) obj3, (rk5) obj, p45.i0(1));
                break;
            case 6:
                PlusEducationHubActivity plusEducationHubActivity = (PlusEducationHubActivity) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = PlusEducationHubActivity.f;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dol dolVarP = ghj.P(new vwl[0], wceVar);
                    boolean zH = wceVar.h(plusEducationHubActivity.s());
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new agm((Object) plusEducationHubActivity, (Object) dolVarP, (byte) 28);
                        wceVar.R0(objO0);
                    }
                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1618391145, wceVar, new n8q(plusEducationHubActivity, dolVarP, (Function1) objO0)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 7:
                ei20 ei20Var = (ei20) obj3;
                j7i j7iVar = (j7i) obj2;
                ((l8i) obj).getClass();
                j7iVar.getClass();
                if (j7iVar == j7i.ON_PAUSE) {
                    ei20Var.e();
                }
                if (j7iVar == j7i.ON_RESUME) {
                    ei20Var.c();
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                ((PlusWelcomeFragment) obj3).Content((rk5) obj, p45.i0(1));
                break;
            case 9:
                g1m g1mVar = (g1m) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    g1mVar.a(uiy.Size100, wceVar2, 70);
                } else {
                    wceVar2.w0();
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                isi.x((dws) obj3, (rk5) obj, p45.i0(1));
                break;
            case 11:
                b7r b7rVar = (b7r) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    zfx.b.getClass();
                    j42 j42Var = new j42(y29.A, true, new b31((byte) 25));
                    o7l o7lVarH0 = ut3.H0(l7lVar, y29.D, 0.0f, 2);
                    x05 x05VarA = v05.a(j42Var, jy9.o, wceVar3, 0);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarH0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    vlf vlfVar = vlf.u;
                    vlfVar.I(new bpy(b7rVar.a), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar3, 24576, 0, 1006);
                    vlfVar.I(new bpy(b7rVar.b), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar3, 24576, 0, 998);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                break;
            case 12:
                PrivacySettingsFragment privacySettingsFragment = (PrivacySettingsFragment) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                vs5 vs5Var = PrivacySettingsFragment.h;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar4.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1083589363, wceVar4, new n8q(privacySettingsFragment, ut3.d0(privacySettingsFragment.T().n, wceVar4, 0), ut3.d0(privacySettingsFragment.T().p, wceVar4, 0), b2)), wceVar4, 3072, 6);
                } else {
                    wceVar4.w0();
                }
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((PrivateContentsInListModalDialog) obj3).d0((rk5) obj, p45.i0(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                ((i) obj3).a(l7lVar, (rk5) obj, p45.i0(49));
                break;
            case 15:
                ((Integer) obj2).getClass();
                int i2 = ProgressTrackerCompose.m;
                ((ProgressTrackerCompose) obj3).a((rk5) obj, p45.i0(1));
                break;
            case 16:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((ypr) obj3).e.h(fFloatValue);
                break;
            case 17:
                ((Integer) obj2).getClass();
                ((PurchaseErrorDialogFragment) obj3).d0((rk5) obj, p45.i0(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                baj.p((krr) obj3, (rk5) obj, p45.i0(9));
                break;
            case 19:
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((pur) obj3).b.h(fFloatValue2);
                break;
            case 20:
                RecordingEditFragment recordingEditFragment = (RecordingEditFragment) obj3;
                Bundle bundle = (Bundle) obj2;
                ((String) obj).getClass();
                bundle.getClass();
                Serializable serializable = bundle.getSerializable("privacy_preference_result");
                r6r r6rVar = serializable instanceof r6r ? (r6r) serializable : null;
                if (r6rVar != null) {
                    e6x e6xVar = recordingEditFragment.b0().l;
                    e6xVar.getClass();
                    ngs ngsVar = (ngs) e6xVar.getValue();
                    ngsVar.getClass();
                    e6xVar.m(null, ngs.a(ngsVar, null, null, null, null, false, r6rVar.c, false, 223));
                }
                break;
            case 21:
                RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = (RecordingReviewEditBottomSheet) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ycd ycdVarQ = p9q.q(recordingReviewEditBottomSheet.c0().f);
                    l8i viewLifecycleOwner = recordingReviewEditBottomSheet.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    l8i viewLifecycleOwner2 = recordingReviewEditBottomSheet.getViewLifecycleOwner();
                    viewLifecycleOwner2.getClass();
                    Float f = (Float) hvo.t(ycdVarQ, null, viewLifecycleOwner, null, vbh.B(viewLifecycleOwner2.getLifecycle()).c, wceVar5, 48, 4).getValue();
                    if (f == null) {
                        wceVar5.F0(1950739530);
                        wceVar5.w(false);
                    } else {
                        wceVar5.F0(1950739531);
                        b39.a(sao.z((Context) wceVar5.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(2042074380, wceVar5, new bng(f.floatValue(), recordingReviewEditBottomSheet, b4)), wceVar5, 3072, 6);
                        wceVar5.w(false);
                    }
                } else {
                    wceVar5.w0();
                }
                break;
            case 22:
                RecordingSaveFlowFragment recordingSaveFlowFragment = (RecordingSaveFlowFragment) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ycd ycdVarQ2 = p9q.q(((aot) recordingSaveFlowFragment.x.getValue()).e);
                    l8i viewLifecycleOwner3 = recordingSaveFlowFragment.getViewLifecycleOwner();
                    viewLifecycleOwner3.getClass();
                    l8i viewLifecycleOwner4 = recordingSaveFlowFragment.getViewLifecycleOwner();
                    viewLifecycleOwner4.getClass();
                    Float f2 = (Float) hvo.t(ycdVarQ2, null, viewLifecycleOwner3, null, vbh.B(viewLifecycleOwner4.getLifecycle()).c, wceVar6, 48, 4).getValue();
                    if (f2 == null) {
                        wceVar6.F0(-621853851);
                        wceVar6.w(false);
                    } else {
                        wceVar6.F0(-621853850);
                        b39.a(sao.z((Context) wceVar6.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1145914048, wceVar6, new bng(f2.floatValue(), recordingSaveFlowFragment, b3)), wceVar6, 3072, 6);
                        wceVar6.w(false);
                    }
                } else {
                    wceVar6.w0();
                }
                break;
            case 23:
                ((Integer) obj2).getClass();
                iaj.A((yss) obj3, (rk5) obj, p45.i0(9));
                break;
            case 24:
                ReportConditionsActivity reportConditionsActivity = (ReportConditionsActivity) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int i3 = ReportConditionsActivity.f;
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    dol dolVarP2 = ghj.P(new vwl[0], wceVar7);
                    b39.a(sao.z((Context) wceVar7.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1367535313, wceVar7, new n8q((Object) dolVarP2, (Object) reportConditionsActivity, (Object) hvo.u(reportConditionsActivity.s().c.d, wceVar7, 0), (byte) 19)), wceVar7, 3072, 6);
                    h5t h5tVarS = reportConditionsActivity.s();
                    boolean zJ = wceVar7.j(reportConditionsActivity) | wceVar7.j(dolVarP2);
                    Object objO1 = wceVar7.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new cbq(reportConditionsActivity, dolVarP2, continuation, (byte) 26);
                        wceVar7.R0(objO1);
                    }
                    isg.k(wceVar7, h5tVarS, (Function2) objO1);
                } else {
                    wceVar7.w0();
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                bti.p((z4t) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ReportIssueActivity reportIssueActivity = (ReportIssueActivity) obj3;
                v2y v2yVar = reportIssueActivity.r;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                int i4 = ReportIssueActivity.s;
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar8.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(819623886, wceVar8, new n8q((Object) reportIssueActivity, (Object) ut3.d0(((s5t) v2yVar.getValue()).f, wceVar8, 0), (Object) ut3.d0(((s5t) v2yVar.getValue()).g, wceVar8, 0), (byte) 21)), wceVar8, 3072, 6);
                } else {
                    wceVar8.w0();
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                gfj.d((tjt) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                cpt cptVar = (cpt) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.ic_denali_star_filled, wceVar9, 0), null, phw.n(l7lVar, cptVar.e), null, null, 0.0f, new ee3(cptVar.d.a(wceVar9, 0).a, 5), wceVar9, 56, 56);
                } else {
                    wceVar9.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                waj.u((br7) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ f8q(Object obj, int i, byte b) {
        this.b = b;
        this.c = obj;
    }
}
