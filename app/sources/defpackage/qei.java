package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qei extends pei {
    public static final SparseIntArray F;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.thumbnail, 9);
        sparseIntArray.put(R.id.imageBarrier, 10);
        sparseIntArray.put(R.id.iconBarrier, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qei(View view) {
        Object[] objArrL = ek20.l(view, 12, null, F);
        ImageView imageView = (ImageView) objArrL[7];
        ImageView imageView2 = (ImageView) objArrL[6];
        TextView textView = (TextView) objArrL[5];
        ComposeView composeView = (ComposeView) objArrL[8];
        ImageView imageView3 = (ImageView) objArrL[3];
        super(null, view, imageView, imageView2, textView, composeView, imageView3, (CardView) objArrL[2], (ImageView) objArrL[1], (ConstraintLayout) objArrL[0], (TextView) objArrL[4], (ImageView) objArrL[9]);
        this.E = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        String str2;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iC;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        rei reiVar = this.C;
        long j2 = 9 & j;
        boolean z2 = false;
        if (j2 != 0) {
            if (reiVar != null) {
                i2 = reiVar.f;
                i3 = reiVar.d;
                String str3 = reiVar.b;
                String str4 = reiVar.a;
                boolean z3 = reiVar.h;
                if (!z3 && reiVar.j) {
                    z2 = true;
                }
                i5 = reiVar.l;
                int i6 = reiVar.e;
                iC = doy.c(z3);
                i4 = i6;
                z = z2;
                z2 = z3;
                str2 = str4;
                str = str3;
            } else {
                str = null;
                str2 = null;
                z = false;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                iC = 0;
            }
            z2 = !z2;
            i = iC;
        } else {
            str = null;
            str2 = null;
            z = false;
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (j2 != 0) {
            z7j.V(this.s, z);
            this.t.setVisibility(i);
            x9j.a0(this.u, str);
            this.v.setVisibility(i5);
            this.w.setVisibility(i2);
            this.w.setImageResource(i4);
            this.x.setVisibility(i3);
            this.y.setVisibility(i);
            this.z.setClickable(z2);
            x9j.a0(this.A, str2);
        }
        if ((j & 10) != 0) {
            this.t.setOnClickListener(null);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.E = 8L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
