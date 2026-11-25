package defpackage;

import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xrm implements hu5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xrm(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.hu5
    public final void Q() {
        byte b = this.b;
        Continuation continuation = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                r01.d(s39.z("Off_Track_Notification_Accepted"), null);
                ((trm) obj).invoke();
                break;
            default:
                int i = RecordingEditActivity.A;
                mgs mgsVar = (mgs) ((RecordingEditActivity) obj).z.getValue();
                uq50.O(p45.G(new xdd(new ced(new ced(new w8b(mgsVar.k, (byte) 1), new hgs((byte) 0, mgsVar, null)), new riq((Object) mgsVar, continuation, (byte) 21), (byte) 2), new igs((byte) 0, mgsVar, continuation), (byte) 0), mgsVar.i), a930.G(mgsVar));
                break;
        }
    }

    @Override // defpackage.hu5
    public final void p0() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                r01.d(s39.z("Off_Track_Notification_Suppressed"), null);
                ((dsm) obj).i.h("SUPPRESS_OFF_TRACK_FOR_RECORDING", true);
                ((trm) this.c).invoke();
                break;
            default:
                ((ConfirmationDialogFragment) obj).V(false, false);
                break;
        }
    }
}
