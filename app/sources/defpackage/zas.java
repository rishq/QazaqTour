package defpackage;

import android.os.Bundle;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.map.RecordingTrailSubmitDialogFragment;
import com.alltrails.alltrails.ui.photo.PhotoGalleryActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.model.MapIdentifier;
import com.alltrails.shared.tooltips.domain.Tooltip;
import com.alltrails.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zas implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingDetailFragment c;

    public /* synthetic */ zas(RecordingDetailFragment recordingDetailFragment, byte b) {
        this.b = b;
        this.c = recordingDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        wq10 user;
        byte b = this.b;
        RecordingDetailFragment recordingDetailFragment = this.c;
        switch (b) {
            case 0:
                b40 b40Var = (b40) obj;
                cv5 cv5Var = RecordingDetailFragment.P;
                b40Var.getClass();
                recordingDetailFragment.j0(b40Var);
                return Unit.a;
            case 1:
                b40 b40Var2 = (b40) obj;
                cv5 cv5Var2 = RecordingDetailFragment.P;
                b40Var2.getClass();
                String name = b40Var2.getName();
                if (name == null) {
                    name = "";
                }
                Bundle bundle = new Bundle();
                bundle.putString("starting_input_key", name);
                RecordingTrailSubmitDialogFragment recordingTrailSubmitDialogFragment = new RecordingTrailSubmitDialogFragment();
                recordingTrailSubmitDialogFragment.setArguments(bundle);
                recordingTrailSubmitDialogFragment.b0(recordingDetailFragment.getChildFragmentManager(), "RecordingTrailSubmitDialogFragment");
                return Unit.a;
            case 2:
                b40 b40Var3 = (b40) obj;
                cv5 cv5Var3 = RecordingDetailFragment.P;
                b40Var3.getClass();
                recordingDetailFragment.j0(b40Var3);
                return Unit.a;
            case 3:
                b40 b40Var4 = (b40) obj;
                cv5 cv5Var4 = RecordingDetailFragment.P;
                b40Var4.getClass();
                jb6 jb6Var = (jb6) recordingDetailFragment.E.getValue();
                long remoteId = b40Var4.getRemoteId();
                long localId = b40Var4.getLocalId();
                jb6Var.getClass();
                return jb6Var.b(new MapIdentifier(Long.valueOf(remoteId), Long.valueOf(localId), null, null));
            case 4:
                nsy nsyVar = (nsy) obj;
                cv5 cv5Var5 = RecordingDetailFragment.P;
                recordingDetailFragment.a0().H.d(nsyVar.a, nsyVar.b, nsyVar.c);
                return Unit.a;
            case 5:
                b40 b40Var5 = (b40) obj;
                cv5 cv5Var6 = RecordingDetailFragment.P;
                b40Var5.getClass();
                wq10 user2 = b40Var5.getUser();
                if (user2 != null) {
                    long remoteId2 = user2.getRemoteId();
                    Long lL0 = x2j.l0(b40Var5.getRemoteId());
                    if (lL0 != null) {
                        long jLongValue = lL0.longValue();
                        hz0 hz0Var = recordingDetailFragment.n;
                        if (hz0Var == null) {
                            Intrinsics.l("analyticsLogger");
                            throw null;
                        }
                        hz0Var.b(new xh6(String.valueOf(jLongValue), ar0.Activity, String.valueOf(remoteId2), cr0.ThirdPartyProfile));
                    }
                    dfs dfsVarE0 = recordingDetailFragment.e0();
                    g1s g1sVar = dfsVarE0.y;
                    b40 b40Var6 = ((ecs) g1sVar.b.getValue()).c;
                    Long lValueOf = b40Var6 != null ? Long.valueOf(b40Var6.getRemoteId()) : null;
                    b40 b40Var7 = ((ecs) g1sVar.b.getValue()).c;
                    Long lValueOf2 = (b40Var7 == null || (user = b40Var7.getUser()) == null) ? null : Long.valueOf(user.getRemoteId());
                    if (lValueOf != null && lValueOf2 != null) {
                        long jLongValue2 = lValueOf2.longValue();
                        dfsVarE0.h.a.b(new xh6(String.valueOf(lValueOf.longValue()), ar0.Activity, String.valueOf(jLongValue2), cr0.ActivityDetails));
                        c06.b(dfsVarE0.i, jLongValue2, null, 6);
                        Unit unit = Unit.a;
                    }
                    ReportAndBlockPostConfirmationDialogFragment reportAndBlockPostConfirmationDialogFragment = new ReportAndBlockPostConfirmationDialogFragment();
                    y parentFragmentManager = recordingDetailFragment.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    reportAndBlockPostConfirmationDialogFragment.e0(parentFragmentManager, new zas(recordingDetailFragment, (byte) 11));
                }
                return Unit.a;
            case 6:
                long jLongValue3 = ((Long) obj).longValue();
                cv5 cv5Var7 = RecordingDetailFragment.P;
                q activity = recordingDetailFragment.getActivity();
                if (activity != null) {
                    v2y v2yVar = gn.a;
                    gn.e(activity, bi6.ChallengeUi, String.valueOf(jLongValue3), bpg.ChallengeActivityCard, false);
                }
                return Unit.a;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                cv5 cv5Var8 = RecordingDetailFragment.P;
                zt9 zt9Var = recordingDetailFragment.e0().v;
                sh shVar = (sh) ((e6x) zt9Var.g).getValue();
                if (shVar instanceof qh) {
                    uh uhVar = (uh) CollectionsKt.W(iIntValue, ((qh) shVar).a);
                    if (uhVar != null) {
                        qd4 qd4Var = (qd4) zt9Var.d;
                        long j = uhVar.a;
                        String str = uhVar.b;
                        String str2 = uhVar.d;
                        th thVar = uhVar.g;
                        int i = thVar.a;
                        int i2 = thVar.b;
                        boolean z = uhVar.f;
                        str.getClass();
                        str2.getClass();
                        qd4Var.a.b(new hf4(i2, String.valueOf(j), str2, i, str, z));
                    }
                    Unit unit2 = Unit.a;
                }
                return Unit.a;
            case 8:
                guh guhVar = (guh) obj;
                cv5 cv5Var9 = RecordingDetailFragment.P;
                guhVar.getClass();
                ((q5z) recordingDetailFragment.B.getValue()).y6(a.c(Tooltip.RecordingDetail.CropRecording.INSTANCE), guhVar, new d4z());
                return Unit.a;
            case 9:
                v30 v30Var = (v30) obj;
                cv5 cv5Var10 = RecordingDetailFragment.P;
                q activity2 = recordingDetailFragment.getActivity();
                if (activity2 != null) {
                    gn.n(activity2, v30Var.a);
                }
                return Unit.a;
            case 10:
                String str3 = (String) obj;
                cv5 cv5Var11 = RecordingDetailFragment.P;
                str3.getClass();
                recordingDetailFragment.e0().M6();
                recordingDetailFragment.i0(str3, "application/x-mpegURL");
                return Unit.a;
            case 11:
                cv5 cv5Var12 = RecordingDetailFragment.P;
                ((xkg) obj).getClass();
                q qVarRequireActivity = recordingDetailFragment.requireActivity();
                qVarRequireActivity.getClass();
                recordingDetailFragment.requireActivity().startActivity(gn.a(qVarRequireActivity, null, true, wd0.Unknown));
                return Unit.a;
            case 12:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                aa9 aa9Var = recordingDetailFragment.o;
                if (aa9Var != null) {
                    aa9.a(aa9Var, zBooleanValue);
                    return Unit.a;
                }
                Intrinsics.l("logOfflineNotificationShownUseCase");
                throw null;
            case 13:
                rn rnVar = (rn) obj;
                cv5 cv5Var13 = RecordingDetailFragment.P;
                rnVar.getClass();
                String strX = nw4.x(rnVar);
                if (strX != null) {
                    String str4 = rnVar instanceof pn ? "application/x-mpegURL" : null;
                    recordingDetailFragment.e0().M6();
                    recordingDetailFragment.i0(strX, str4);
                }
                return Unit.a;
            case 14:
                b40 b40Var8 = (b40) obj;
                cv5 cv5Var14 = RecordingDetailFragment.P;
                b40Var8.getClass();
                a8k a8kVar = (a8k) CollectionsKt.firstOrNull(b40Var8.getMapPhotos());
                if (a8kVar != null) {
                    recordingDetailFragment.requireActivity().startActivity(PhotoGalleryActivity.H(recordingDetailFragment.requireContext(), b40Var8.getLocalId(), a8kVar.getLocalId()));
                }
                return Unit.a;
            default:
                dyd dydVar = (dyd) obj;
                cv5 cv5Var15 = RecordingDetailFragment.P;
                dydVar.getClass();
                dydVar.H.setMapDownloadIndicatorListener(null);
                zjg zjgVar = recordingDetailFragment.L;
                if (zjgVar != null) {
                    dydVar.U.getViewTreeObserver().removeOnScrollChangedListener(zjgVar);
                }
                recordingDetailFragment.L = null;
                return Unit.a;
        }
    }
}
