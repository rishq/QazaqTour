package defpackage;

import android.R;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nvd extends ek20 {
    public static final SparseIntArray x;
    public final ComposeView s;
    public final FrameLayout t;
    public final ProgressBar u;
    public final ComposeView v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.list_container, 1);
        sparseIntArray.put(com.alltrails.alltrails.R.id.pbLoadingSpinner, 2);
        sparseIntArray.put(com.alltrails.alltrails.R.id.upsellContainer, 3);
        sparseIntArray.put(com.alltrails.alltrails.R.id.compose_toast, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nvd(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 5, null, x);
        ComposeView composeView = (ComposeView) objArrL[4];
        FrameLayout frameLayout = (FrameLayout) objArrL[1];
        ProgressBar progressBar = (ProgressBar) objArrL[2];
        ComposeView composeView2 = (ComposeView) objArrL[3];
        this.s = composeView;
        this.t = frameLayout;
        this.u = progressBar;
        this.v = composeView2;
        this.w = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        view.setTag(com.alltrails.alltrails.R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.w = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.w = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
