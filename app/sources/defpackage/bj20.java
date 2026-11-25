package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bj20 extends ek20 {
    public static final /* synthetic */ int x = 0;
    public String s;
    public zqi t;
    public final TextView u;
    public di3 v;
    public long w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj20(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 2, null, null);
        this.w = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        TextView textView = (TextView) objArrL[1];
        this.u = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        di3 di3Var;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        zqi zqiVar = this.t;
        String str = this.s;
        long j2 = 5 & j;
        if (j2 == 0 || zqiVar == null) {
            di3Var = null;
        } else {
            di3Var = this.v;
            if (di3Var == null) {
                di3Var = new di3((byte) 25);
                this.v = di3Var;
            }
            di3Var.c = zqiVar;
        }
        long j3 = j & 6;
        if (j2 != 0) {
            this.u.setOnClickListener(di3Var);
        }
        if (j3 != 0) {
            x9j.a0(this.u, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.w = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
