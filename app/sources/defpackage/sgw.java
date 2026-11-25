package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sgw extends rgw {
    public static final SparseIntArray G;
    public final ShimmerFrameLayout B;
    public final TextView C;
    public final ShimmerFrameLayout D;
    public final TextView E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.waypoint_close, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public sgw(View view) {
        Object[] objArrL = ek20.l(view, 12, null, G);
        super(null, view, (ConstraintLayout) objArrL[0], (ImageView) objArrL[10], (ImageView) objArrL[11], (TextView) objArrL[1], (ImageView) objArrL[5], (TextView) objArrL[6], (TextView) objArrL[4], (TextView) objArrL[7]);
        this.F = -1L;
        this.s.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrL[2];
        this.B = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        TextView textView = (TextView) objArrL[3];
        this.C = textView;
        textView.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrL[8];
        this.D = shimmerFrameLayout2;
        shimmerFrameLayout2.setTag(null);
        TextView textView2 = (TextView) objArrL[9];
        this.E = textView2;
        textView2.setTag(null);
        this.t.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        if ((j & 5) != 0) {
            this.B.setVisibility(0);
            x9j.a0(this.C, null);
            this.D.setVisibility(0);
            x9j.a0(this.E, null);
            this.t.setClickable(false);
            this.t.setVisibility(0);
            ImageView imageView = this.t;
            imageView.getClass();
            imageView.setImageResource(0);
            x9j.a0(this.v, null);
            this.v.setVisibility(0);
            this.w.setVisibility(0);
            x9j.a0(this.x, null);
            x9j.a0(this.y, null);
            x9j.a0(this.z, null);
            this.z.setVisibility(0);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.F = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
