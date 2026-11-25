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
public final class a6q extends z5q {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.seeMoreGradient, 6);
        sparseIntArray.put(R.id.seeMoreButton, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a6q(View view) {
        Object[] objArrL = ek20.l(view, 8, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        TextView textView = (TextView) objArrL[3];
        SeeMoreView seeMoreView = (SeeMoreView) objArrL[4];
        ImageView imageView = (ImageView) objArrL[1];
        super(null, view, constraintLayout, textView, seeMoreView, imageView, (View) objArrL[6], (TextView) objArrL[5], (TextView) objArrL[2]);
        this.B = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        int i;
        String str;
        String str2;
        String str3;
        synchronized (this) {
            j = this.B;
            j2 = 0;
            this.B = 0L;
        }
        l6q l6qVar = this.z;
        long j3 = j & 3;
        boolean z = false;
        String str4 = null;
        if (j3 != 0) {
            if (l6qVar != null) {
                str2 = l6qVar.b;
                i = l6qVar.g;
                str3 = l6qVar.c;
                str = l6qVar.a;
            } else {
                i = 0;
                str = null;
                str2 = null;
                str3 = null;
            }
            z = l6qVar != null;
            if (j3 != 0) {
                j = z ? j | 8 : j | 4;
            }
        } else {
            j2 = 0;
            i = 0;
            str = null;
            str2 = null;
            str3 = null;
        }
        String str5 = ((j & 8) == j2 || l6qVar == null) ? null : l6qVar.e;
        long j4 = j & 3;
        if (j4 != j2) {
            if (!z) {
                str5 = "";
            }
            str4 = str5;
        }
        if (j4 != j2) {
            x9j.a0(this.t, str3);
            SeeMoreView seeMoreView = this.u;
            seeMoreView.getClass();
            if (str4 != null) {
                seeMoreView.p();
            }
            this.u.setVisibility(i);
            oy2.x(this.v, str);
            x9j.a0(this.x, str4);
            x9j.a0(this.y, str2);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.B = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }

    @Override // defpackage.z5q
    public final void u(l6q l6qVar) {
        this.z = l6qVar;
        synchronized (this) {
            this.B |= 1;
        }
        m(3);
        p();
    }
}
