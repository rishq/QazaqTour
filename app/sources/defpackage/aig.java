package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aig extends ek20 {
    public static final SparseIntArray y;
    public final ConstraintLayout s;
    public final TextView t;
    public emt u;
    public final ShimmerFrameLayout v;
    public final TextView w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.firstToReviewBadge, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aig(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 5, null, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        TextView textView = (TextView) objArrL[1];
        this.s = constraintLayout;
        this.t = textView;
        this.x = -1L;
        constraintLayout.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrL[2];
        this.v = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        TextView textView2 = (TextView) objArrL[3];
        this.w = textView2;
        textView2.setTag(null);
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        int i;
        int i2;
        vkt vktVar;
        int i3;
        int i4;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        emt emtVar = this.u;
        long j2 = j & 3;
        CharSequence charSequence = null;
        int i5 = 0;
        if (j2 != 0) {
            if (emtVar != null) {
                i3 = emtVar.x;
                vktVar = emtVar.n;
                i4 = emtVar.u;
            } else {
                vktVar = null;
                i3 = 0;
                i4 = 0;
            }
            if (vktVar != null) {
                charSequence = vktVar.h;
                i5 = vktVar.k;
            }
            int i6 = i3;
            i = i5;
            i5 = i4;
            i2 = i6;
        } else {
            i = 0;
            i2 = 0;
        }
        if (j2 != 0) {
            this.s.setVisibility(i5);
            this.v.setVisibility(i);
            x9j.a0(this.w, charSequence);
            x9j.a0(this.t, charSequence);
            this.t.setVisibility(i2);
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
            this.x = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
