package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bt20 extends ek20 {
    public static final SparseIntArray A;
    public final View s;
    public final TextView t;
    public final ShimmerFrameLayout u;
    public final TextView v;
    public int w;
    public String x;
    public String y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.countLabel, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt20(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 4, null, A);
        View view2 = (View) objArrL[3];
        TextView textView = (TextView) objArrL[2];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrL[0];
        TextView textView2 = (TextView) objArrL[1];
        this.s = view2;
        this.t = textView;
        this.u = shimmerFrameLayout;
        this.v = textView2;
        this.z = -1L;
        textView.setTag(null);
        shimmerFrameLayout.setTag(null);
        textView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        String str = this.x;
        String str2 = this.y;
        int i = this.w;
        long j2 = 9 & j;
        long j3 = 10 & j;
        long j4 = j & 12;
        if (j3 != 0) {
            x9j.a0(this.t, str2);
        }
        if (j4 != 0) {
            this.u.setVisibility(i);
        }
        if (j2 != 0) {
            x9j.a0(this.v, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.z = 8L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
