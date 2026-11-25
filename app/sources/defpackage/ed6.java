package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alltrails.alltrails.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ed6 extends dd6 {
    public static final SparseIntArray K;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.contentListCoordinatorLayout, 3);
        sparseIntArray.put(R.id.appBarLayout, 4);
        sparseIntArray.put(R.id.toolbar_layout, 5);
        sparseIntArray.put(R.id.title, 6);
        sparseIntArray.put(R.id.toolbar, 7);
        sparseIntArray.put(R.id.app_bar_recycler, 8);
        sparseIntArray.put(R.id.contentListCoordinatorLayoutNoAppBar, 9);
        sparseIntArray.put(R.id.no_app_bar_recycler, 10);
        sparseIntArray.put(R.id.floatingMapButton, 11);
        sparseIntArray.put(R.id.mapAndDownloadButtonBar, 12);
        sparseIntArray.put(R.id.uploadingLoadingDialog, 13);
        sparseIntArray.put(R.id.uploadTooltip, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ed6(View view) {
        Object[] objArrL = ek20.l(view, 15, null, K);
        super(null, view, (AppBarLayout) objArrL[4], (RecyclerView) objArrL[8], (CoordinatorLayout) objArrL[3], (CoordinatorLayout) objArrL[9], (FrameLayout) objArrL[0], (ComposeView) objArrL[11], (ComposeView) objArrL[12], (RecyclerView) objArrL[10], (SwipeRefreshLayout) objArrL[1], (SwipeRefreshLayout) objArrL[2], (TextView) objArrL[6], (MaterialToolbar) objArrL[7], (CollapsingToolbarLayout) objArrL[5], (ComposeView) objArrL[14], (ComposeView) objArrL[13]);
        this.J = -1L;
        this.w.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        boolean z;
        boolean zR;
        yqi yqiVar;
        boolean zR2;
        synchronized (this) {
            j = this.J;
            j2 = 0;
            this.J = 0L;
        }
        n640 n640Var = this.H;
        boolean zR3 = false;
        if ((31 & j) != 0) {
            yqiVar = ((j & 24) == 0 || n640Var == null) ? null : (yqi) n640Var.c;
            if ((j & 25) != 0) {
                mtk mtkVar = n640Var != null ? (mtk) n640Var.f : null;
                t(0, mtkVar);
                zR = ek20.r(mtkVar != null ? (Boolean) mtkVar.d() : null);
            } else {
                zR = false;
            }
            if ((j & 26) != j2) {
                mtk mtkVar2 = n640Var != null ? (mtk) n640Var.e : null;
                j3 = 28;
                t(1, mtkVar2);
                zR2 = ek20.r(mtkVar2 != null ? (Boolean) mtkVar2.d() : null);
            } else {
                j3 = 28;
                zR2 = false;
            }
            if ((j & j3) != j2) {
                mtk mtkVar3 = n640Var != null ? (mtk) n640Var.d : null;
                t(2, mtkVar3);
                zR3 = ek20.r(mtkVar3 != null ? (Boolean) mtkVar3.d() : null);
            }
            z = zR3;
            zR3 = zR2;
        } else {
            j2 = 0;
            j3 = 28;
            z = false;
            zR = false;
            yqiVar = null;
        }
        if ((j & 26) != j2) {
            SwipeRefreshLayout swipeRefreshLayout = this.A;
            swipeRefreshLayout.getClass();
            swipeRefreshLayout.setEnabled(zR3);
        }
        if ((j & 24) != j2) {
            this.A.setOnRefreshListener(yqiVar);
            this.B.setOnRefreshListener(yqiVar);
        }
        if ((j & j3) != j2) {
            this.A.setRefreshing(z);
            this.B.setRefreshing(z);
        }
        if ((j & 25) != j2) {
            SwipeRefreshLayout swipeRefreshLayout2 = this.B;
            swipeRefreshLayout2.getClass();
            swipeRefreshLayout2.setEnabled(zR);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.J = 16L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 4;
        }
        return true;
    }
}
