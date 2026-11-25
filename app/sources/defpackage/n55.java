package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonDefaultSmall;
import com.alltrails.denali.view.DenaliButtonPrimarySmall;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n55 extends ek20 {
    public long A;
    public final ConstraintLayout s;
    public final ImageView t;
    public final LottieAnimationView u;
    public final TextView v;
    public final DenaliButtonPrimarySmall w;
    public final DenaliButtonDefaultSmall x;
    public final TextView y;
    public final ImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n55(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 8, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        ImageView imageView = (ImageView) objArrL[1];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrL[6];
        TextView textView = (TextView) objArrL[2];
        DenaliButtonPrimarySmall denaliButtonPrimarySmall = (DenaliButtonPrimarySmall) objArrL[4];
        DenaliButtonDefaultSmall denaliButtonDefaultSmall = (DenaliButtonDefaultSmall) objArrL[5];
        TextView textView2 = (TextView) objArrL[3];
        ImageView imageView2 = (ImageView) objArrL[7];
        this.s = constraintLayout;
        this.t = imageView;
        this.u = lottieAnimationView;
        this.v = textView;
        this.w = denaliButtonPrimarySmall;
        this.x = denaliButtonDefaultSmall;
        this.y = textView2;
        this.z = imageView2;
        this.A = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        lottieAnimationView.setTag(null);
        textView.setTag(null);
        denaliButtonPrimarySmall.setTag(null);
        denaliButtonDefaultSmall.setTag(null);
        textView2.setTag(null);
        imageView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        long j2 = 769 & j;
        if ((528 & j) != 0) {
            this.s.setOnClickListener(null);
        }
        if ((576 & j) != 0) {
            ImageView imageView = this.t;
            imageView.getClass();
            oy2.y(imageView, null, lv3.b);
        }
        if ((520 & j) != 0) {
            al6.Y(this.u, 0);
            z7j.V(this.u, false);
            x9j.a0(this.w, null);
            this.w.setVisibility(0);
            f6j.Z(this.w, null, false);
            x9j.a0(this.x, null);
            this.x.setVisibility(0);
            f6j.Z(this.x, null, false);
        }
        if ((544 & j) != 0) {
            x9j.a0(this.v, null);
        }
        if ((516 & j) != 0) {
            x9j.a0(this.y, null);
        }
        if ((j & 513) != 0) {
            this.z.setFocusable(false);
        }
        if (j2 != 0) {
            f6j.Z(this.z, null, false);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.A = 512L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
