package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ei3 extends ci3 {
    public static final SparseIntArray F;
    public di3 B;
    public di3 C;
    public di3 D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.dragHandle, 4);
        sparseIntArray.put(R.id.browsePhotoDivider, 5);
        sparseIntArray.put(R.id.viewFullScreenDivider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ei3(View view) {
        Object[] objArrL = ek20.l(view, 7, null, F);
        View view2 = (View) objArrL[5];
        TextView textView = (TextView) objArrL[2];
        super(null, view, view2, textView, (TextView) objArrL[1], (View) objArrL[6], (TextView) objArrL[3]);
        this.E = -1L;
        this.t.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.u.setTag(null);
        this.w.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        di3 di3Var;
        di3 di3Var2;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        zqi zqiVar = this.y;
        zqi zqiVar2 = this.x;
        zqi zqiVar3 = this.z;
        long j2 = 9 & j;
        di3 di3Var3 = null;
        if (j2 == 0 || zqiVar == null) {
            di3Var = null;
        } else {
            di3Var = this.C;
            if (di3Var == null) {
                di3Var = new di3((byte) 0);
                this.C = di3Var;
            }
            di3Var.c = zqiVar;
        }
        long j3 = 10 & j;
        if (j3 == 0 || zqiVar2 == null) {
            di3Var2 = null;
        } else {
            di3Var2 = this.D;
            if (di3Var2 == null) {
                di3Var2 = new di3((byte) 1);
                this.D = di3Var2;
            }
            di3Var2.c = zqiVar2;
        }
        long j4 = j & 12;
        if (j4 != 0 && zqiVar3 != null) {
            di3 di3Var4 = this.B;
            if (di3Var4 == null) {
                di3Var4 = new di3((byte) 2);
                this.B = di3Var4;
            }
            di3Var3 = di3Var4;
            di3Var3.c = zqiVar3;
        }
        if (j2 != 0) {
            TextView textView = this.t;
            textView.getClass();
            di3Var.getClass();
            textView.setOnClickListener(di3Var);
        }
        if (j3 != 0) {
            TextView textView2 = this.u;
            textView2.getClass();
            di3Var2.getClass();
            textView2.setOnClickListener(di3Var2);
        }
        if (j4 != 0) {
            TextView textView3 = this.w;
            textView3.getClass();
            di3Var3.getClass();
            textView3.setOnClickListener(di3Var3);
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
