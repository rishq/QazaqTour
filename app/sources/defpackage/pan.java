package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonDefaultSmall;
import com.qazaqtour.denali.view.DenaliButtonPrimarySmall;
import com.qazaqtour.multiuseravatar.MultiUserAvatar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pan extends ek20 {
    public static final SparseIntArray z;
    public final AppCompatImageView s;
    public final LottieAnimationView t;
    public final DenaliButtonPrimarySmall u;
    public final DenaliButtonDefaultSmall v;
    public final MultiUserAvatar w;
    public final ImageView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.message, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pan(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 8, null, z);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrL[2];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrL[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        DenaliButtonPrimarySmall denaliButtonPrimarySmall = (DenaliButtonPrimarySmall) objArrL[3];
        DenaliButtonDefaultSmall denaliButtonDefaultSmall = (DenaliButtonDefaultSmall) objArrL[4];
        MultiUserAvatar multiUserAvatar = (MultiUserAvatar) objArrL[1];
        ImageView imageView = (ImageView) objArrL[6];
        this.s = appCompatImageView;
        this.t = lottieAnimationView;
        this.u = denaliButtonPrimarySmall;
        this.v = denaliButtonDefaultSmall;
        this.w = multiUserAvatar;
        this.x = imageView;
        this.y = -1L;
        appCompatImageView.setTag(null);
        lottieAnimationView.setTag(null);
        constraintLayout.setTag(null);
        denaliButtonPrimarySmall.setTag(null);
        denaliButtonDefaultSmall.setTag(null);
        multiUserAvatar.setTag(null);
        imageView.setTag(null);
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
        long j2 = 6 & j;
        boolean z2 = j2 != 0;
        if ((j & 5) != 0) {
            this.s.setVisibility(0);
            s9j.u(this.w, null);
        }
        if (j2 != 0) {
            al6.Y(this.t, 0);
            this.t.setVisibility(0);
            x9j.a0(this.u, null);
            this.u.setVisibility(0);
            f6j.Z(this.u, null, false);
            x9j.a0(this.v, null);
            this.v.setVisibility(0);
            f6j.Z(this.v, null, false);
            this.x.setClickable(z2);
            this.x.setFocusable(z2);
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
            this.y = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
