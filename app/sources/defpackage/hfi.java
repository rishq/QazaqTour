package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hfi extends gfi {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.reviewsAppBarLayout, 2);
        sparseIntArray.put(R.id.reviewsCollapsingToolbarLayout, 3);
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.recycler, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hfi(View view) {
        Object[] objArrL = ek20.l(view, 6, null, B);
        RecyclerView recyclerView = (RecyclerView) objArrL[5];
        AppBarLayout appBarLayout = (AppBarLayout) objArrL[2];
        super(null, view, recyclerView, appBarLayout, (CoordinatorLayout) objArrL[0], (SwipeRefreshLayout) objArrL[1], (MaterialToolbar) objArrL[4]);
        this.A = -1L;
        this.u.setTag(null);
        this.v.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        boolean z = this.x;
        yqi yqiVar = this.y;
        long j2 = 5 & j;
        if ((j & 6) != 0) {
            this.v.setOnRefreshListener(yqiVar);
        }
        if (j2 != 0) {
            SwipeRefreshLayout swipeRefreshLayout = this.v;
            swipeRefreshLayout.getClass();
            swipeRefreshLayout.setEnabled(z);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.A = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }

    @Override // defpackage.gfi
    public final void u(boolean z) {
        this.x = z;
        synchronized (this) {
            this.A |= 1;
        }
        m(15);
        p();
    }
}
