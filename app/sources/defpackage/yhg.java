package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonDefaultSmall;
import com.alltrails.denali.view.DenaliButtonDestructiveSmall;
import com.alltrails.denali.view.DenaliButtonPrimarySmall;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yhg extends ek20 {
    public final DenaliButtonDestructiveSmall s;
    public final LottieAnimationView t;
    public final DenaliButtonPrimarySmall u;
    public final DenaliButtonDefaultSmall v;
    public long w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yhg(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 5, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        DenaliButtonDestructiveSmall denaliButtonDestructiveSmall = (DenaliButtonDestructiveSmall) objArrL[3];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrL[4];
        DenaliButtonPrimarySmall denaliButtonPrimarySmall = (DenaliButtonPrimarySmall) objArrL[1];
        DenaliButtonDefaultSmall denaliButtonDefaultSmall = (DenaliButtonDefaultSmall) objArrL[2];
        this.s = denaliButtonDestructiveSmall;
        this.t = lottieAnimationView;
        this.u = denaliButtonPrimarySmall;
        this.v = denaliButtonDefaultSmall;
        this.w = -1L;
        constraintLayout.setTag(null);
        denaliButtonDestructiveSmall.setTag(null);
        lottieAnimationView.setTag(null);
        denaliButtonPrimarySmall.setTag(null);
        denaliButtonDefaultSmall.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        if ((j & 3) != 0) {
            x9j.a0(this.s, null);
            this.s.setVisibility(0);
            f6j.Z(this.s, null, false);
            al6.Y(this.t, 0);
            z7j.V(this.t, false);
            x9j.a0(this.u, null);
            this.u.setVisibility(0);
            f6j.Z(this.u, null, false);
            x9j.a0(this.v, null);
            this.v.setVisibility(0);
            f6j.Z(this.v, null, false);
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
            this.w = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
