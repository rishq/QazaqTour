package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ta6 extends ek20 {
    public static final SparseIntArray u;
    public final ShimmerFrameLayout s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.contentCardHeaderTitle, 1);
        sparseIntArray.put(R.id.contentCardHeaderSort, 2);
    }

    public ta6(y68 y68Var, View view, ShimmerFrameLayout shimmerFrameLayout, TextView textView, TextView textView2) {
        super(y68Var, view, 0);
        this.s = shimmerFrameLayout;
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
