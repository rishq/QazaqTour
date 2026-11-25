package defpackage;

import android.net.ConnectivityManager;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.record.telemetry.RecordingTelemetryFragment;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iy7 implements p61 {
    public final /* synthetic */ byte b;
    public final p28 c;

    public /* synthetic */ iy7(p28 p28Var, byte b) {
        this.b = b;
        this.c = p28Var;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                z13 z13Var = (z13) obj;
                z13Var.h = (ast) p28Var.n6.get();
                z13Var.k = (ofy) p28Var.c3.get();
                z13Var.l = (ConnectivityManager) p28Var.W2.get();
                z13Var.m = (s0o) p28Var.N3.get();
                z13Var.n = p28Var.N();
                break;
            case 1:
                ((ErrorDialog) obj).r = p28Var.N();
                break;
            case 2:
                RecordingTelemetryFragment recordingTelemetryFragment = (RecordingTelemetryFragment) obj;
                recordingTelemetryFragment.r = p28Var.N();
                recordingTelemetryFragment.u = (faj) p28Var.oa.get();
                recordingTelemetryFragment.v = (g0r) p28Var.A2.get();
                recordingTelemetryFragment.w = p28Var.P1();
                break;
            default:
                ((CollaboratorActionModalDialogFragment) obj).s = new iw4((hm2) p28Var.k3.get(), (hz0) p28Var.T2.get());
                break;
        }
    }
}
