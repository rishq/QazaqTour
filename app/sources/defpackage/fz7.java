package defpackage;

import android.net.ConnectivityManager;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import com.alltrails.alltrails.ui.map.EditWaypointActivity;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fz7 implements p61 {
    public final /* synthetic */ byte b;
    public final p28 c;

    public /* synthetic */ fz7(p28 p28Var, byte b) {
        this.b = b;
        this.c = p28Var;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                EditWaypointActivity editWaypointActivity = (EditWaypointActivity) obj;
                editWaypointActivity.h = (ast) p28Var.n6.get();
                editWaypointActivity.k = (ofy) p28Var.c3.get();
                editWaypointActivity.l = (ConnectivityManager) p28Var.W2.get();
                editWaypointActivity.m = (s0o) p28Var.N3.get();
                editWaypointActivity.n = p28Var.N();
                break;
            case 1:
                MapShareFragment mapShareFragment = (MapShareFragment) obj;
                mapShareFragment.b = p28Var.N();
                mapShareFragment.f = (k8r) p28Var.b6.get();
                mapShareFragment.g = (p5w) p28Var.O9.get();
                mapShareFragment.h = (ConnectivityManager) p28Var.W2.get();
                mapShareFragment.i = (hz0) p28Var.T2.get();
                mapShareFragment.s = (sfk) p28Var.E5.get();
                mapShareFragment.t = (t8k) p28Var.Z3.get();
                mapShareFragment.u = (ba20) p28Var.U3.get();
                mapShareFragment.v = (hm2) p28Var.U2.get();
                break;
            default:
                CollabListActionModalDialogFragment collabListActionModalDialogFragment = (CollabListActionModalDialogFragment) obj;
                collabListActionModalDialogFragment.s = (hz0) p28Var.T2.get();
                collabListActionModalDialogFragment.t = (s9) p28Var.V2.get();
                break;
        }
    }
}
