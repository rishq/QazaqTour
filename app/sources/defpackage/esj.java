package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class esj extends ek20 {
    public static final SparseIntArray t;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.shimmerForImagePager, 1);
        sparseIntArray.put(R.id.lineOneShimmer, 2);
        sparseIntArray.put(R.id.lineTwoShimmer, 3);
        sparseIntArray.put(R.id.lineThreeShimmer, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esj(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 5, null, t);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        this.s = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.s = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.s != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.s = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
