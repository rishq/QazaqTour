package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qc9 extends pc9 {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.imageContainer, 1);
        sparseIntArray.put(R.id.dialogBackground, 2);
        sparseIntArray.put(R.id.confirmationTitle, 3);
        sparseIntArray.put(R.id.subtitle, 4);
        sparseIntArray.put(R.id.confirmButton, 5);
        sparseIntArray.put(R.id.buttonSeparator, 6);
        sparseIntArray.put(R.id.denyButton, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qc9(View view) {
        i94 i94Var;
        Object[] objArrL = ek20.l(view, 8, null, B);
        View view2 = (View) objArrL[6];
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL[5];
        TextView textView = (TextView) objArrL[3];
        DenaliButtonFlatMedium denaliButtonFlatMedium = (DenaliButtonFlatMedium) objArrL[7];
        View view3 = (View) objArrL[2];
        Object obj = objArrL[1];
        if (obj != null) {
            View view4 = (View) obj;
            int i = R.id.animation;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) h7z.a(view4, R.id.animation);
            if (lottieAnimationView != null) {
                i = R.id.image;
                ImageView imageView = (ImageView) h7z.a(view4, R.id.image);
                i94Var = imageView != null ? new i94((ConstraintLayout) view4, lottieAnimationView, imageView, (byte) 1) : i94Var;
            }
            k530.j("Missing required view with ID: ".concat(view4.getResources().getResourceName(i)));
            throw null;
        }
        i94Var = null;
        super(null, view, view2, denaliButtonPrimaryMedium, textView, denaliButtonFlatMedium, view3, i94Var, (TextView) objArrL[4]);
        this.A = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.A = 0L;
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
            this.A = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
