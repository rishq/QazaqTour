package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ri3 extends ek20 {
    public static final SparseIntArray z;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.map_statistics_bar, 7);
        sparseIntArray.put(R.id.trail_stat_three_layout, 8);
        sparseIntArray.put(R.id.elevation_graph, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri3(View view) {
        super(null, view, 6);
        Object[] objArrL = ek20.l(view, 10, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        TextView textView = (TextView) objArrL[2];
        TextView textView2 = (TextView) objArrL[1];
        TextView textView3 = (TextView) objArrL[6];
        TextView textView4 = (TextView) objArrL[5];
        TextView textView5 = (TextView) objArrL[4];
        TextView textView6 = (TextView) objArrL[3];
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = textView4;
        this.w = textView5;
        this.x = textView6;
        this.y = -1L;
        constraintLayout.setTag(null);
        textView.setTag(null);
        textView2.setTag(null);
        textView3.setTag(null);
        textView4.setTag(null);
        textView5.setTag(null);
        textView6.setTag(null);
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
        if ((255 & j) != 0) {
            if ((j & 193) != 0) {
                t(0, null);
            }
            if ((j & 194) != 0) {
                t(1, null);
            }
            if ((j & 196) != 0) {
                t(2, null);
            }
            if ((j & 200) != 0) {
                t(3, null);
            }
            if ((j & 208) != 0) {
                t(4, null);
            }
            if ((j & 224) != 0) {
                t(5, null);
            }
        }
        if ((194 & j) != 0) {
            x9j.a0(this.s, null);
        }
        if ((196 & j) != 0) {
            x9j.a0(this.t, null);
        }
        if ((208 & j) != 0) {
            x9j.a0(this.u, null);
        }
        if ((j & 200) != 0) {
            x9j.a0(this.v, null);
        }
        if ((j & 193) != 0) {
            x9j.a0(this.w, null);
        }
        if ((j & 224) != 0) {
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
            this.y = 128L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i == 3) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 8;
            }
            return true;
        }
        if (i == 4) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 16;
            }
            return true;
        }
        if (i != 5) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 32;
        }
        return true;
    }
}
