package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class smt extends rmt {
    public static final SparseIntArray u;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.shimmerThumbnail, 1);
        sparseIntArray.put(R.id.titleShimmer, 2);
        sparseIntArray.put(R.id.subtitleShimmer, 3);
        sparseIntArray.put(R.id.activity1Shimmer, 4);
        sparseIntArray.put(R.id.activity2Shimmer, 5);
        sparseIntArray.put(R.id.line1Shimmer, 6);
        sparseIntArray.put(R.id.line2Shimmer, 7);
        sparseIntArray.put(R.id.line3Shimmer, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public smt(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 9, null, u);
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
