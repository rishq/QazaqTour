package defpackage;

import android.app.Activity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class srm implements Activity.ScreenCaptureCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ srm(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.app.Activity.ScreenCaptureCallback
    public final void onScreenCaptured() {
        byte b = this.a;
        Continuation continuation = null;
        byte b2 = 3;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dsm) obj).h.B6(hzl.b);
                break;
            case 1:
                cv5 cv5Var = RecordingDetailFragment.P;
                dfs dfsVarE0 = ((RecordingDetailFragment) obj).e0();
                ln1.f0(a930.G(dfsVarE0), null, null, new res(dfsVarE0, continuation, b2), 3);
                break;
            default:
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) obj;
                wtz wtzVar = TrailDetailsFragment.A2;
                ln1.f0(nn1.H(trailDetailsFragment), null, null, new fuz((byte) 2, trailDetailsFragment, continuation), 3);
                break;
        }
    }
}
