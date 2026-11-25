package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xs20 extends ws20 {
    public static final SparseIntArray u;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.bottomSheetHeaderInclude, 1);
        sparseIntArray.put(R.id.waypointRecycler, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public xs20(View view) {
        Object[] objArrL = ek20.l(view, 3, null, u);
        Object obj = objArrL[1];
        if (obj != null) {
            View view2 = (View) obj;
            int i = R.id.drag_handle;
            if (((ImageView) h7z.a(view2, R.id.drag_handle)) != null) {
                i = R.id.waypointLabel;
                if (((TextView) h7z.a(view2, R.id.waypointLabel)) != null) {
                }
            }
            k530.j("Missing required view with ID: ".concat(view2.getResources().getResourceName(i)));
            throw null;
        }
        super(null, view, (RecyclerView) objArrL[2]);
        this.t = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.t = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
