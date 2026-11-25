package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.tooling.PreviewActivity;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.report.issue.ReportIssueActivity;
import com.alltrails.alltrails.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n8q implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n8q(o7l o7lVar, hg20 hg20Var, gh5 gh5Var, int i) {
        this.b = (byte) 3;
        this.c = o7lVar;
        this.d = hg20Var;
        this.e = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.c;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                syi.f(p45.i0(1), (rk5) obj, (tfg) obj5, (o7l) obj3, (Function1) obj4);
                break;
            case 1:
                ((Integer) obj2).getClass();
                syi.e((m8q) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 2:
                PlusEducationHubActivity plusEducationHubActivity = (PlusEducationHubActivity) obj5;
                dol dolVar = (dol) obj3;
                Function1 function1 = (Function1) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = PlusEducationHubActivity.f;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zJ = wceVar.j(plusEducationHubActivity);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        xyp xypVar = new xyp(0, plusEducationHubActivity, PlusEducationHubActivity.class, "closeEducationHub", "closeEducationHub()V", 0, (byte) 10);
                        wceVar.R0(xypVar);
                        objO0 = xypVar;
                    }
                    dfh dfhVar = (dfh) objO0;
                    SnapshotStateList snapshotStateList = plusEducationHubActivity.s().h;
                    skq skqVarS = plusEducationHubActivity.s();
                    boolean zJ2 = wceVar.j(skqVarS);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        xyp xypVar2 = new xyp(0, skqVarS, skq.class, "releaseVideo", "releaseVideo()V", 0, (byte) 11);
                        wceVar.R0(xypVar2);
                        objO1 = xypVar2;
                    }
                    dfh dfhVar2 = (dfh) objO1;
                    skq skqVarS2 = plusEducationHubActivity.s();
                    boolean zJ3 = wceVar.j(skqVarS2);
                    Object objO2 = wceVar.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        wyp wypVar = new wyp(1, skqVarS2, skq.class, "getVideoPlayer", "getVideoPlayer(Lcom/alltrails/onboarding/ui/education/PlusEducationDetailContent;)Lcom/alltrails/infra/ui/exoplayer/VideoPlayer;", 0, (byte) 8);
                        wceVar.R0(wypVar);
                        objO2 = wypVar;
                    }
                    dfh dfhVar3 = (dfh) objO2;
                    skq skqVarS3 = plusEducationHubActivity.s();
                    boolean zJ4 = wceVar.j(skqVarS3);
                    Object objO3 = wceVar.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        xyp xypVar3 = new xyp(0, skqVarS3, skq.class, "onMenuScreenViewed", "onMenuScreenViewed()V", 0, (byte) 12);
                        wceVar.R0(xypVar3);
                        objO3 = xypVar3;
                    }
                    dfh dfhVar4 = (dfh) objO3;
                    skq skqVarS4 = plusEducationHubActivity.s();
                    boolean zJ5 = wceVar.j(skqVarS4);
                    Object objO4 = wceVar.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        wyp wypVar2 = new wyp(1, skqVarS4, skq.class, "onPageViewed", "onPageViewed(Lcom/alltrails/onboarding/ui/education/PlusEducationViewModel$TopicWithPage;)V", 0, (byte) 9);
                        wceVar.R0(wypVar2);
                        objO4 = wypVar2;
                    }
                    gfj.t(dolVar, (Function0) dfhVar, snapshotStateList, (Function0) dfhVar2, (Function1) dfhVar3, (Function0) dfhVar4, function1, (Function1) ((dfh) objO4), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                pgj.h((o7l) obj3, (hg20) obj5, (gh5) obj4, (rk5) obj, p45.i0(385));
                break;
            case 4:
                ((Integer) obj2).getClass();
                tsi.n((jlq) obj5, (o7l) obj3, (Function0) obj4, (rk5) obj, p45.i0(1));
                break;
            case 5:
                v1o v1oVar = (v1o) obj5;
                Function0 function0 = (Function0) obj4;
                c39 c39Var = (c39) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                e3o e3oVar = e3o.u;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Function0 function2 = v1oVar.d;
                    if (function2 != null) {
                        wceVar2.F0(-889927256);
                        e3oVar.e(hwy.a, function0, null, c39Var, null, null, null, function2, false, null, szr.K(-1980624776, wceVar2, new pqg((Object) v1oVar, (byte) 21)), wceVar2, 24582, 868);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-889443191);
                        bpy bpyVar = v1oVar.a;
                        mx8 mx8Var = mx8.a;
                        ax8 ax8Var = ax8.A;
                        Function0 function3 = v1oVar.c;
                        e3oVar.f(bpyVar, function0, null, c39Var, ax8Var, null, function3 != null ? new xoy(R.string.offline_mode_toast_refresh_underlined) : null, null, null, function3, null, false, wceVar2, 0, 0, 3492);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                j2r.a((n2r) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 7:
                String str = (String) obj5;
                String str2 = (String) obj4;
                Object[] objArr = (Object[]) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i2 = PreviewActivity.d;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    j62.N(str, str2, wceVar3, Arrays.copyOf(objArr, 0));
                } else {
                    wceVar3.w0();
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                fti.s((b7r) obj5, (a) obj3, (Function1) obj4, (rk5) obj, p45.i0(385));
                break;
            case 9:
                PrivacySettingsFragment privacySettingsFragment = (PrivacySettingsFragment) obj5;
                w5x w5xVar = (w5x) obj4;
                w5x w5xVar2 = (w5x) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                vs5 vs5Var = PrivacySettingsFragment.h;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    a aVar = (a) w5xVar.getValue();
                    if (aVar == null) {
                        wceVar4.F0(-236436664);
                        wceVar4.w(false);
                    } else {
                        wceVar4.F0(-236436663);
                        ss4 ss4Var = ss4.i;
                        bpy bpyVar2 = new bpy(R.string.settings_privacy_waypoints_apply_existing_title);
                        bpy bpyVar3 = new bpy(R.string.settings_privacy_waypoints_apply_existing_description);
                        bpy bpyVar4 = new bpy(R.string.settings_privacy_waypoints_apply_existing_new_only);
                        m9r m9rVarT = privacySettingsFragment.T();
                        boolean zJ6 = wceVar4.j(m9rVarT);
                        Object objO5 = wceVar4.o0();
                        if (zJ6 || objO5 == pk5Var) {
                            objO5 = new xyp(0, m9rVarT, m9r.class, "onApplyToExistingWaypointsDismissed", "onApplyToExistingWaypointsDismissed()V", 0, (byte) 16);
                            wceVar4.R0(objO5);
                        }
                        tb60 tb60Var = new tb60(bpyVar4, (Function0) ((dfh) objO5));
                        bpy bpyVar5 = new bpy(R.string.settings_privacy_waypoints_apply_existing_all);
                        boolean zJ7 = wceVar4.j(privacySettingsFragment) | wceVar4.j(aVar);
                        Object objO6 = wceVar4.o0();
                        if (zJ7 || objO6 == pk5Var) {
                            objO6 = new o0o(privacySettingsFragment, aVar, (byte) 27);
                            wceVar4.R0(objO6);
                        }
                        tb60 tb60Var2 = new tb60(bpyVar5, (Function0) objO6);
                        m9r m9rVarT2 = privacySettingsFragment.T();
                        boolean zJ8 = wceVar4.j(m9rVarT2);
                        Object objO7 = wceVar4.o0();
                        if (zJ8 || objO7 == pk5Var) {
                            objO7 = new xyp(0, m9rVarT2, m9r.class, "onApplyToExistingWaypointsDismissed", "onApplyToExistingWaypointsDismissed()V", 0, (byte) 17);
                            wceVar4.R0(objO7);
                        }
                        ss4Var.a(bpyVar2, tb60Var, tb60Var2, null, null, bpyVar3, null, (Function0) ((dfh) objO7), null, null, wceVar4, 0, 0, 856);
                        wceVar4.w(false);
                    }
                    if (((Boolean) w5xVar2.getValue()).booleanValue()) {
                        wceVar4.F0(-235398783);
                        e3o e3oVar2 = e3o.u;
                        bpy bpyVar6 = new bpy(R.string.privacy_preference_snackbar_error);
                        m9r m9rVarT3 = privacySettingsFragment.T();
                        boolean zJ9 = wceVar4.j(m9rVarT3);
                        Object objO8 = wceVar4.o0();
                        if (zJ9 || objO8 == pk5Var) {
                            objO8 = new xyp(0, m9rVarT3, m9r.class, "onApplyToExistingWaypointsErrorDismissed", "onApplyToExistingWaypointsErrorDismissed()V", 0, (byte) 18);
                            wceVar4.R0(objO8);
                        }
                        e3oVar2.f(bpyVar6, (Function0) ((dfh) objO8), null, c39.SHORT, null, null, null, null, mwy.b, null, null, false, wceVar4, 100666368, 0, 3828);
                        wceVar4.w(false);
                    } else {
                        wceVar4.F0(-235010539);
                        wceVar4.w(false);
                    }
                } else {
                    wceVar4.w0();
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                lwi.s((v9r) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                break;
            case 11:
                ((Integer) obj2).getClass();
                ifr.a((jfr) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(393));
                break;
            case 12:
                ((Integer) obj2).getClass();
                str.b((List) obj5, (Function2) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((vlf) obj5).H(p45.i0(1), (rk5) obj, (o7l) obj3, (Function0) obj4);
                break;
            case 14:
                String str3 = (String) obj5;
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                cv5 cv5Var = RecordingDetailFragment.P;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    boolean z = ((ecs) uhlVar.getValue()).i;
                    boolean zJ10 = wceVar5.j(recordingDetailFragment);
                    Object objO9 = wceVar5.o0();
                    if (zJ10 || objO9 == pk5Var) {
                        jsn jsnVar = new jsn(0, recordingDetailFragment, p9q.class, "launchPhotoPicker", "launchPhotoPicker(Landroidx/fragment/app/Fragment;Z)V", 1, (byte) 11);
                        wceVar5.R0(jsnVar);
                        objO9 = jsnVar;
                    }
                    Function0 function4 = (Function0) objO9;
                    boolean zJ11 = wceVar5.j(recordingDetailFragment);
                    Object objO10 = wceVar5.o0();
                    if (zJ11 || objO10 == pk5Var) {
                        pbs pbsVar = new pbs(0, recordingDetailFragment, RecordingDetailFragment.class, "onBannerImageClicked", "onBannerImageClicked()V", 0, (byte) 3);
                        wceVar5.R0(pbsVar);
                        objO10 = pbsVar;
                    }
                    p2j.q(str3, z, function4, (Function0) ((dfh) objO10), null, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                break;
            case 15:
                u4q u4qVar = (u4q) obj5;
                RecordingDetailFragment recordingDetailFragment2 = (RecordingDetailFragment) obj4;
                w5x w5xVar3 = (w5x) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                cv5 cv5Var2 = RecordingDetailFragment.P;
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    List list = ((t4q) u4qVar).a;
                    List list2 = ((h5q) w5xVar3.getValue()).b;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(((o4q) it.next()).a));
                    }
                    Set setQ0 = CollectionsKt.Q0(arrayList);
                    g5q g5qVarC0 = recordingDetailFragment2.c0();
                    boolean zJ12 = wceVar6.j(g5qVarC0);
                    Object objO11 = wceVar6.o0();
                    if (zJ12 || objO11 == pk5Var) {
                        objO11 = new wyp(1, g5qVarC0, g5q.class, "editPet", "editPet(J)V", 0, (byte) 26);
                        wceVar6.R0(objO11);
                    }
                    Function1 function5 = (Function1) ((dfh) objO11);
                    g5q g5qVarC1 = recordingDetailFragment2.c0();
                    boolean zJ13 = wceVar6.j(g5qVarC1);
                    Object objO12 = wceVar6.o0();
                    if (zJ13 || objO12 == pk5Var) {
                        objO12 = new ux4(1, g5qVarC1, g5q.class, "tagExistingPet", "tagExistingPet(J)Lkotlinx/coroutines/Job;", 8, (byte) 14);
                        wceVar6.R0(objO12);
                    }
                    Function1 function6 = (Function1) objO12;
                    g5q g5qVarC2 = recordingDetailFragment2.c0();
                    boolean zJ14 = wceVar6.j(g5qVarC2);
                    Object objO13 = wceVar6.o0();
                    if (zJ14 || objO13 == pk5Var) {
                        objO13 = new wyp(1, g5qVarC2, g5q.class, "confirmRemovePet", "confirmRemovePet(J)V", 0, (byte) 27);
                        wceVar6.R0(objO13);
                    }
                    Function1 function7 = (Function1) ((dfh) objO13);
                    g5q g5qVarC3 = recordingDetailFragment2.c0();
                    boolean zJ15 = wceVar6.j(g5qVarC3);
                    Object objO14 = wceVar6.o0();
                    if (zJ15 || objO14 == pk5Var) {
                        objO14 = new xyp(0, g5qVarC3, g5q.class, "addNewPet", "addNewPet()V", 0, (byte) 29);
                        wceVar6.R0(objO14);
                    }
                    Function0 function8 = (Function0) ((dfh) objO14);
                    g5q g5qVarC4 = recordingDetailFragment2.c0();
                    boolean zJ16 = wceVar6.j(g5qVarC4);
                    Object objO15 = wceVar6.o0();
                    if (zJ16 || objO15 == pk5Var) {
                        objO15 = new pbs(0, g5qVarC4, g5q.class, "hideSheet", "hideSheet()V", 0, (byte) 0);
                        wceVar6.R0(objO15);
                    }
                    zfx.b.getClass();
                    qri.j(list, setQ0, function5, function6, function7, function8, (Function0) ((dfh) objO15), ut3.H0(l7lVar, y29.G, 0.0f, 2), wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                s9j.k((drs) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(9));
                break;
            case 17:
                ((Integer) obj2).getClass();
                iaj.z((apy) obj5, (nnx) obj3, (Function1) obj4, (rk5) obj, p45.i0(385));
                break;
            case 18:
                ((Integer) obj2).getClass();
                mbj.P((zus) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                break;
            case 19:
                dol dolVar2 = (dol) obj5;
                ReportConditionsActivity reportConditionsActivity = (ReportConditionsActivity) obj4;
                w5x w5xVar4 = (w5x) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int i3 = ReportConditionsActivity.f;
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    q3t q3tVar = q3t.INSTANCE;
                    i5t i5tVar = (i5t) w5xVar4.getValue();
                    h5t h5tVarS = reportConditionsActivity.s();
                    boolean zJ17 = wceVar7.j(h5tVarS);
                    Object objO16 = wceVar7.o0();
                    if (zJ17 || objO16 == pk5Var) {
                        sfs sfsVar = new sfs(1, h5tVarS, h5t.class, "selectConditions", "selectConditions(Ljava/util/List;)V", 0, HttpConstants.CR);
                        wceVar7.R0(sfsVar);
                        objO16 = sfsVar;
                    }
                    Function1 function9 = (Function1) ((dfh) objO16);
                    h5t h5tVarS2 = reportConditionsActivity.s();
                    boolean zJ18 = wceVar7.j(h5tVarS2);
                    Object objO17 = wceVar7.o0();
                    if (zJ18 || objO17 == pk5Var) {
                        pbs pbsVar2 = new pbs(0, h5tVarS2, h5t.class, "saveConditions", "saveConditions()V", 0, (byte) 9);
                        wceVar7.R0(pbsVar2);
                        objO17 = pbsVar2;
                    }
                    Function0 function10 = (Function0) ((dfh) objO17);
                    h5t h5tVarS3 = reportConditionsActivity.s();
                    boolean zJ19 = wceVar7.j(h5tVarS3);
                    Object objO18 = wceVar7.o0();
                    if (zJ19 || objO18 == pk5Var) {
                        pbs pbsVar3 = new pbs(0, h5tVarS3, h5t.class, "navigateBack", "navigateBack()V", 0, (byte) 10);
                        wceVar7.R0(pbsVar3);
                        objO18 = pbsVar3;
                    }
                    Function0 function11 = (Function0) ((dfh) objO18);
                    h5t h5tVarS4 = reportConditionsActivity.s();
                    boolean zJ20 = wceVar7.j(h5tVarS4);
                    Object objO19 = wceVar7.o0();
                    if (zJ20 || objO19 == pk5Var) {
                        pbs pbsVar4 = new pbs(0, h5tVarS4, h5t.class, "dismissToastError", "dismissToastError()V", 0, (byte) 11);
                        wceVar7.R0(pbsVar4);
                        objO19 = pbsVar4;
                    }
                    fti.u(dolVar2, q3tVar, i5tVar, function9, function10, function11, (Function0) ((dfh) objO19), wceVar7, 48);
                } else {
                    wceVar7.w0();
                }
                break;
            case 20:
                ((Integer) obj2).getClass();
                m4t.a((y4t) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 21:
                ReportIssueActivity reportIssueActivity = (ReportIssueActivity) obj5;
                v2y v2yVar = reportIssueActivity.r;
                w5x w5xVar5 = (w5x) obj4;
                w5x w5xVar6 = (w5x) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                int i4 = ReportIssueActivity.s;
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    x5t x5tVar = (x5t) w5xVar5.getValue();
                    l5t l5tVar = (l5t) w5xVar6.getValue();
                    s5t s5tVar = (s5t) v2yVar.getValue();
                    boolean zJ21 = wceVar8.j(s5tVar);
                    Object objO20 = wceVar8.o0();
                    if (zJ21 || objO20 == pk5Var) {
                        objO20 = new mth(2, s5tVar, s5t.class, "sendReport", "sendReport(Ljava/lang/String;Ljava/util/List;)V", 0, (byte) 22);
                        wceVar8.R0(objO20);
                    }
                    Function2 function12 = (Function2) ((dfh) objO20);
                    s5t s5tVar2 = (s5t) v2yVar.getValue();
                    boolean zJ22 = wceVar8.j(s5tVar2);
                    Object objO21 = wceVar8.o0();
                    if (zJ22 || objO21 == pk5Var) {
                        objO21 = new pbs(0, s5tVar2, s5t.class, "onBackClick", "onBackClick()V", 0, (byte) 12);
                        wceVar8.R0(objO21);
                    }
                    Function0 function13 = (Function0) ((dfh) objO21);
                    s5t s5tVar3 = (s5t) v2yVar.getValue();
                    boolean zJ23 = wceVar8.j(s5tVar3);
                    Object objO22 = wceVar8.o0();
                    if (zJ23 || objO22 == pk5Var) {
                        objO22 = new pbs(0, s5tVar3, s5t.class, "resetErrorDialog", "resetErrorDialog()V", 0, HttpConstants.CR);
                        wceVar8.R0(objO22);
                    }
                    Function0 function14 = (Function0) ((dfh) objO22);
                    boolean zH = wceVar8.h(w5xVar5) | wceVar8.j(reportIssueActivity);
                    Object objO23 = wceVar8.o0();
                    if (zH || objO23 == pk5Var) {
                        objO23 = new ngr(reportIssueActivity, w5xVar5, (byte) 9);
                        wceVar8.R0(objO23);
                    }
                    lwi.w(x5tVar, l5tVar, function12, function13, function14, (Function0) objO23, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                break;
            case 22:
                x5t x5tVar2 = (x5t) obj5;
                Function0 function15 = (Function0) obj4;
                l5t l5tVar2 = (l5t) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    ka3 ka3Var = jy9.f;
                    mx8 mx8Var2 = zfx.a;
                    o7l o7lVarE = phw.e(yg8.n(l7lVar, py8.d.d(wceVar9), bb20.k), 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarG0 = ut3.G0(o7lVarE, y29.G, y29.E);
                    mok mokVarC = rj3.c(ka3Var, false);
                    int iHashCode = Long.hashCode(wceVar9.T);
                    q2q q2qVarP = wceVar9.p();
                    o7l o7lVarF = e78.F(wceVar9, o7lVarG0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar9.J0();
                    if (wceVar9.S) {
                        wceVar9.o(vuhVar);
                    } else {
                        wceVar9.U0();
                    }
                    h7z.f(wceVar9, mokVarC, ik5.g);
                    h7z.f(wceVar9, q2qVarP, ik5.f);
                    h7z.b(wceVar9, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar9, ik5.k);
                    h7z.f(wceVar9, o7lVarF, ik5.d);
                    vlf vlfVar = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    bx8 bx8Var = bx8.D;
                    String strD0 = uq50.d0(wceVar9, R.string.button_back_content_description);
                    String strD1 = uq50.d0(wceVar9, R.string.button_back_on_click_label);
                    a8g a8gVar = a8g.SMALL;
                    boolean zH2 = wceVar9.h(x5tVar2) | wceVar9.h(function15);
                    Object objO24 = wceVar9.o0();
                    if (zH2 || objO24 == pk5Var) {
                        objO24 = new ngr(x5tVar2, function15, (byte) 10);
                        wceVar9.R0(objO24);
                    }
                    vlfVar.r(bx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) objO24, wceVar9, 196608, 216);
                    vlf.u.y(l5tVar2.a, ut3.H0(phw.e(l7lVar, 1.0f), a8gVar.m11getManualPaddingD9Ej5fM(), 0.0f, 2), new uhy(3), l29.d, riy.Size200, null, null, 0, 0, Boolean.TRUE, wceVar9, 805330944, 0, 480);
                    wceVar9.w(true);
                } else {
                    wceVar9.w0();
                }
                break;
            case 23:
                ((Integer) obj2).getClass();
                wgj.r((zkt) obj5, (Function0) obj3, (Function1) obj4, (rk5) obj, p45.i0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                fti.m((bpy) obj5, (bpy) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                a3j.o((utt) obj5, (o7l) obj3, (gh5) obj4, (rk5) obj, p45.i0(433));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                mcj.r((br7) obj5, (lf7) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                egj.B((o5u) obj5, (lf7) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                ghj.p((bbu) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                shj.t((cbu) obj5, (lf7) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ n8q(PlusEducationHubActivity plusEducationHubActivity, dol dolVar, Function1 function1) {
        this.b = (byte) 2;
        this.d = plusEducationHubActivity;
        this.c = dolVar;
        this.e = function1;
    }

    public /* synthetic */ n8q(Object obj, Object obj2, b4e b4eVar, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
        this.e = b4eVar;
    }

    public /* synthetic */ n8q(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }

    public /* synthetic */ n8q(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }
}
