package defpackage;

import android.util.Log;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xc6 implements ga4 {
    public final /* synthetic */ ContentListFragment a;

    public xc6(ContentListFragment contentListFragment) {
        this.a = contentListFragment;
    }

    @Override // defpackage.ga4
    public final void a(h hVar) {
        f4h f4hVar = this.a.R;
        if (f4hVar != null) {
            if (!f4hVar.m.hasDragFlag(f4hVar.r, hVar)) {
                Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
                return;
            }
            if (hVar.itemView.getParent() != f4hVar.r) {
                Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
                return;
            }
            VelocityTracker velocityTracker = f4hVar.t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            f4hVar.t = VelocityTracker.obtain();
            f4hVar.i = 0.0f;
            f4hVar.h = 0.0f;
            f4hVar.n(hVar, 2);
        }
    }
}
