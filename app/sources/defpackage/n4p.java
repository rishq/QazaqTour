package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n4p extends m4p {
    public static final SparseIntArray w;
    public final FrameLayout u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 1);
        sparseIntArray.put(R.id.compose_container, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n4p(View view) {
        Object[] objArrL = ek20.l(view, 3, null, w);
        ComposeView composeView = (ComposeView) objArrL[2];
        Object obj = objArrL[1];
        super(null, view, composeView, obj != null ? ei.a((View) obj) : null);
        this.v = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrL[0];
        this.u = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.v = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
