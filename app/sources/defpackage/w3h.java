package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w3h extends v3h {
    public static final SparseIntArray y;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.photo_parent, 1);
        sparseIntArray.put(R.id.photoShimmer, 2);
        sparseIntArray.put(R.id.photo, 3);
        sparseIntArray.put(R.id.photoOutlineOverlay, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w3h(View view) {
        Object[] objArrL = ek20.l(view, 5, null, y);
        super(null, view, (ImageView) objArrL[3], (View) objArrL[4], (ConstraintLayout) objArrL[1], (ShimmerFrameLayout) objArrL[2]);
        this.x = -1L;
        ((CardView) objArrL[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.x = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
