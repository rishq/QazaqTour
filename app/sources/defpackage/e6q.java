package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.seemoreview.SeeMoreView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e6q extends ek20 {
    public static final SparseIntArray z;
    public final TextView s;
    public final SeeMoreView t;
    public final ImageView u;
    public final View v;
    public final TextView w;
    public final TextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.seeMoreGradient, 6);
        sparseIntArray.put(R.id.seeMoreButton, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6q(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 8, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        TextView textView = (TextView) objArrL[3];
        SeeMoreView seeMoreView = (SeeMoreView) objArrL[4];
        ImageView imageView = (ImageView) objArrL[1];
        View view2 = (View) objArrL[6];
        TextView textView2 = (TextView) objArrL[5];
        TextView textView3 = (TextView) objArrL[2];
        this.s = textView;
        this.t = seeMoreView;
        this.u = imageView;
        this.v = view2;
        this.w = textView2;
        this.x = textView3;
        this.y = -1L;
        constraintLayout.setTag(null);
        textView.setTag(null);
        seeMoreView.setTag(null);
        imageView.setTag(null);
        textView2.setTag(null);
        textView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.y;
            this.y = 0L;
        }
        long j2 = j & 3;
        if (j2 != 0 && j2 != 0) {
            j |= 4;
        }
        long j3 = j & 3;
        String str = j3 != 0 ? "" : null;
        if (j3 != 0) {
            x9j.a0(this.s, null);
            SeeMoreView seeMoreView = this.t;
            seeMoreView.getClass();
            if (str != null) {
                seeMoreView.p();
            }
            this.t.setVisibility(0);
            oy2.x(this.u, null);
            x9j.a0(this.w, str);
            x9j.a0(this.x, null);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.y = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
