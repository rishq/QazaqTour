package defpackage;

import android.util.Log;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.y;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ad9 implements nzn {
    public final /* synthetic */ DialogFragment b;

    public ad9(DialogFragment dialogFragment) {
        this.b = dialogFragment;
    }

    @Override // defpackage.nzn
    public final void a(Object obj) {
        if (((l8i) obj) != null) {
            DialogFragment dialogFragment = this.b;
            if (dialogFragment.i) {
                View viewRequireView = dialogFragment.requireView();
                if (viewRequireView.getParent() != null) {
                    k530.f("DialogFragment can not be attached to a container view");
                    return;
                }
                if (dialogFragment.m != null) {
                    if (y.P(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + dialogFragment.m);
                    }
                    dialogFragment.m.setContentView(viewRequireView);
                }
            }
        }
    }
}
