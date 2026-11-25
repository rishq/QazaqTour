package defpackage;

import android.app.Activity;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.UserProfilePhotoFragment;
import com.qazaqtour.qazaqtour.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import com.userleap.internal.data.GenerateVideoUploadUrlPayload;
import com.userleap.internal.data.ReplayRequest;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zb10 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb10(Object obj, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String uploadId;
        String uploadId2;
        byte b = this.h;
        Continuation continuation = null;
        byte b2 = 1;
        Object obj = this.i;
        switch (b) {
            case 0:
                return (ol20) ((muz) obj).invoke();
            case 1:
                return (UserDetailsFragment) obj;
            case 2:
                return (ol20) ((zb10) obj).invoke();
            case 3:
                return (UserProfilePhotoFragment) obj;
            case 4:
                return (ol20) ((zb10) obj).invoke();
            case 5:
                ik20 ik20Var = (ik20) obj;
                ik20Var.getResetBlock().invoke(ik20Var.B);
                return Unit.a;
            case 6:
                return (WaypointListBottomSheetFragment) obj;
            case 7:
                return (ol20) ((zb10) obj).invoke();
            case 8:
                return (n2s) ((z2s) ((rf30) obj)).a.getValue();
            case 9:
                qf30 qf30Var = (qf30) obj;
                if (qf30Var.r.k()) {
                    ln1.f0(qf30Var.Q0(), null, null, new pf30(qf30Var, continuation, b2), 3);
                }
                return Unit.a;
            case 10:
                ReplayRequest replayRequest = ((tg30) obj).a;
                GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload = replayRequest.getGenerateVideoUploadUrlPayload();
                if ((generateVideoUploadUrlPayload != null && (uploadId = generateVideoUploadUrlPayload.getMediaRecordingUid()) != null) || (uploadId = replayRequest.getUploadId()) != null) {
                    return uploadId;
                }
                String responseGroupUid = replayRequest.getResponseGroupUid();
                return responseGroupUid == null ? "(no replay id)" : responseGroupUid;
            case 11:
                oi30 oi30Var = (oi30) obj;
                oi30Var.b = true;
                ai3 ai3Var = oi30Var.c;
                if (ai3Var != null) {
                    ai3Var.dismiss();
                }
                return Unit.a;
            case 12:
                ReplayRequest replayRequest2 = ((gk30) obj).a;
                GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload2 = replayRequest2.getGenerateVideoUploadUrlPayload();
                if ((generateVideoUploadUrlPayload2 != null && (uploadId2 = generateVideoUploadUrlPayload2.getMediaRecordingUid()) != null) || (uploadId2 = replayRequest2.getUploadId()) != null) {
                    return uploadId2;
                }
                String responseGroupUid2 = replayRequest2.getResponseGroupUid();
                return responseGroupUid2 == null ? "(no replay id)" : responseGroupUid2;
            case 13:
                ((cls) obj).b++;
                return Unit.a;
            default:
                WeakReference weakReference = (WeakReference) obj;
                try {
                    Activity activity = (Activity) weakReference.get();
                    if (activity == null) {
                        si30 si30Var = si30.a;
                        si30.c("Activity no longer available for survey presentation.", ezw.ERROR, 0, 4);
                        zk30.b.getClass();
                        zk30.c(zk30.s, "Activity no longer available");
                    } else {
                        zk30 zk30Var = zk30.b;
                        zk30Var.getClass();
                        if (!zk30.h(activity)) {
                            si30 si30Var2 = si30.a;
                            si30.c("Survey presentation blocked by secondary validation.", ezw.ERROR, 0, 4);
                            zk30.c(zk30.s, "Survey presentation precondition not met");
                        } else if (zk30.A(zk30Var, null, 3)) {
                            zk30.c(zk30.s, "Conversational survey blocked due to orientation");
                            zk30Var.dismissActiveSurvey();
                        } else {
                            zk30.s().removeCallbacks(zk30.N);
                            zk30.s().postDelayed(new ovx(weakReference, (byte) 14), 50L);
                        }
                    }
                    break;
                } catch (Exception e) {
                    dl30 dl30Var = zk30.n;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    dl30.i(dl30Var, "Error in presentSurvey", null, message, lza.b(e), 50);
                    si30 si30Var3 = si30.a;
                    si30.c(rr4.l("Error in presentSurvey: ", e.getMessage()), ezw.ERROR, 0, 4);
                    zk30.b.getClass();
                    zk30.c(zk30.s, "Error presenting survey");
                }
                return Unit.a;
        }
    }
}
