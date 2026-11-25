package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r55 extends ek20 {
    public static final /* synthetic */ int I = 0;
    public zqi A;
    public zqi B;
    public zqi C;
    public final View D;
    public di3 E;
    public di3 F;
    public di3 G;
    public long H;
    public final TextView s;
    public final ImageView t;
    public final TextView u;
    public final TextView v;
    public final ImageView w;
    public String x;
    public String y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r55(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 7, null, null);
        TextView textView = (TextView) objArrL[5];
        ImageView imageView = (ImageView) objArrL[1];
        TextView textView2 = (TextView) objArrL[2];
        TextView textView3 = (TextView) objArrL[3];
        ImageView imageView2 = (ImageView) objArrL[6];
        this.s = textView;
        this.t = imageView;
        this.u = textView2;
        this.v = textView3;
        this.w = imageView2;
        this.H = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        View view2 = (View) objArrL[4];
        this.D = view2;
        view2.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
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
            j = this.H;
            this.H = 0L;
        }
        String str = this.z;
        zqi zqiVar = this.B;
        String str2 = this.y;
        String str3 = this.x;
        zqi zqiVar2 = this.A;
        zqi zqiVar3 = this.C;
        long j2 = 129 & j;
        long j3 = 130 & j;
        di3 di3Var3 = null;
        if (j3 == 0 || zqiVar == null) {
            di3Var = null;
        } else {
            di3Var = this.E;
            if (di3Var == null) {
                di3Var = new di3((byte) 8);
                this.E = di3Var;
            }
            di3Var.c = zqiVar;
        }
        long j4 = 132 & j;
        long j5 = 136 & j;
        long j6 = j & 160;
        if (j6 == 0 || zqiVar2 == null) {
            di3Var2 = null;
        } else {
            di3Var2 = this.F;
            if (di3Var2 == null) {
                di3Var2 = new di3((byte) 6);
                this.F = di3Var2;
            }
            di3Var2.c = zqiVar2;
        }
        long j7 = j & 192;
        if (j7 != 0 && zqiVar3 != null) {
            di3 di3Var4 = this.G;
            if (di3Var4 == null) {
                di3Var4 = new di3((byte) 7);
                this.G = di3Var4;
            }
            di3Var3 = di3Var4;
            di3Var3.c = zqiVar3;
        }
        if (j6 != 0) {
            this.s.setOnClickListener(di3Var2);
        }
        if (j5 != 0) {
            oy2.x(this.t, str3);
        }
        if (j7 != 0) {
            this.D.setOnClickListener(di3Var3);
        }
        if (j4 != 0) {
            x9j.a0(this.u, str2);
        }
        if (j2 != 0) {
            x9j.a0(this.v, str);
        }
        if (j3 != 0) {
            this.w.setOnClickListener(di3Var);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.H = 128L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
