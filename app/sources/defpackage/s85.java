package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s85 extends ek20 {
    public static final /* synthetic */ int C = 0;
    public di3 A;
    public long B;
    public final ImageView s;
    public final TextView t;
    public final TextView u;
    public Long v;
    public String w;
    public String x;
    public zqi y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s85(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 4, null, null);
        ImageView imageView = (ImageView) objArrL[1];
        TextView textView = (TextView) objArrL[2];
        TextView textView2 = (TextView) objArrL[3];
        this.s = imageView;
        this.t = textView;
        this.u = textView2;
        this.B = -1L;
        this.s.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        di3 di3Var;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        String str = this.x;
        zqi zqiVar = this.y;
        String str2 = this.w;
        Long l = this.v;
        long j2 = 33 & j;
        long j3 = 36 & j;
        if (j3 == 0 || zqiVar == null) {
            di3Var = null;
        } else {
            di3Var = this.A;
            if (di3Var == null) {
                di3Var = new di3((byte) 9);
                this.A = di3Var;
            }
            di3Var.c = zqiVar;
        }
        long j4 = 40 & j;
        if ((j & 48) != 0) {
            ImageView imageView = this.s;
            imageView.getClass();
            if (l != null) {
                ri1 ri1Var = ri1.a;
                Context context = imageView.getContext();
                context.getClass();
                ri1Var.getClass();
                String strA = ri1.a(context);
                long jLongValue = l.longValue();
                oy2.y(imageView, new oeg(strA, d6e.j(jLongValue, "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p, lv3.c);
            }
        }
        if (j3 != 0) {
            this.z.setOnClickListener(di3Var);
        }
        if (j4 != 0) {
            x9j.a0(this.t, str2);
        }
        if (j2 != 0) {
            x9j.a0(this.u, str);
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
            this.B = 32L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
