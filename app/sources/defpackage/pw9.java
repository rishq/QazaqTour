package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pw9 implements dj20 {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TextView c;
    public final DenaliButtonPrimaryMedium d;
    public final LottieAnimationView e;
    public final DenaliButtonFlatMedium f;
    public final LottieAnimationView g;
    public final TextView h;

    public pw9(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium, LottieAnimationView lottieAnimationView, DenaliButtonFlatMedium denaliButtonFlatMedium, LottieAnimationView lottieAnimationView2, TextView textView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
        this.d = denaliButtonPrimaryMedium;
        this.e = lottieAnimationView;
        this.f = denaliButtonFlatMedium;
        this.g = lottieAnimationView2;
        this.h = textView2;
    }

    public static pw9 a(View view) {
        int i = R.id.image;
        ImageView imageView = (ImageView) h7z.a(view, R.id.image);
        if (imageView != null) {
            i = R.id.message;
            TextView textView = (TextView) h7z.a(view, R.id.message);
            if (textView != null) {
                i = R.id.primaryActionButton;
                DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) h7z.a(view, R.id.primaryActionButton);
                if (denaliButtonPrimaryMedium != null) {
                    i = R.id.primaryButtonLoading;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) h7z.a(view, R.id.primaryButtonLoading);
                    if (lottieAnimationView != null) {
                        i = R.id.secondaryActionButton;
                        DenaliButtonFlatMedium denaliButtonFlatMedium = (DenaliButtonFlatMedium) h7z.a(view, R.id.secondaryActionButton);
                        if (denaliButtonFlatMedium != null) {
                            i = R.id.secondaryButtonLoading;
                            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) h7z.a(view, R.id.secondaryButtonLoading);
                            if (lottieAnimationView2 != null) {
                                i = R.id.title;
                                TextView textView2 = (TextView) h7z.a(view, R.id.title);
                                if (textView2 != null) {
                                    return new pw9((ConstraintLayout) view, imageView, textView, denaliButtonPrimaryMedium, lottieAnimationView, denaliButtonFlatMedium, lottieAnimationView2, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
