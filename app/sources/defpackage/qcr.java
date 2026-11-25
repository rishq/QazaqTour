package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonDefaultMedium;
import com.qazaqtour.denali.view.DenaliButtonDestructiveMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qcr extends ek20 {
    public static final SparseIntArray y;
    public final ConstraintLayout s;
    public final DenaliButtonDestructiveMedium t;
    public final LottieAnimationView u;
    public final DenaliButtonPrimaryMedium v;
    public final DenaliButtonDefaultMedium w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.headerPrimaryButton, 1);
        sparseIntArray.put(R.id.headerSecondaryButton, 2);
        sparseIntArray.put(R.id.headerDestructiveButton, 3);
        sparseIntArray.put(R.id.headerIsLoading, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qcr(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 5, null, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        DenaliButtonDestructiveMedium denaliButtonDestructiveMedium = (DenaliButtonDestructiveMedium) objArrL[3];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrL[4];
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL[1];
        DenaliButtonDefaultMedium denaliButtonDefaultMedium = (DenaliButtonDefaultMedium) objArrL[2];
        this.s = constraintLayout;
        this.t = denaliButtonDestructiveMedium;
        this.u = lottieAnimationView;
        this.v = denaliButtonPrimaryMedium;
        this.w = denaliButtonDefaultMedium;
        this.x = -1L;
        this.s.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.x = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
