package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.denali.view.DenaliButtonDefaultSmall;
import com.qazaqtour.denali.view.DenaliButtonPrimarySmall;
import com.qazaqtour.multiuseravatar.MultiUserAvatar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gan extends ek20 {
    public static final /* synthetic */ int C = 0;
    public ian A;
    public xu5 B;
    public final AppCompatImageView s;
    public final LottieAnimationView t;
    public final TextView u;
    public final ConstraintLayout v;
    public final DenaliButtonPrimarySmall w;
    public final DenaliButtonDefaultSmall x;
    public final MultiUserAvatar y;
    public final ImageView z;

    public gan(y68 y68Var, View view, AppCompatImageView appCompatImageView, LottieAnimationView lottieAnimationView, TextView textView, ConstraintLayout constraintLayout, DenaliButtonPrimarySmall denaliButtonPrimarySmall, DenaliButtonDefaultSmall denaliButtonDefaultSmall, MultiUserAvatar multiUserAvatar, ImageView imageView) {
        super(y68Var, view, 0);
        this.s = appCompatImageView;
        this.t = lottieAnimationView;
        this.u = textView;
        this.v = constraintLayout;
        this.w = denaliButtonPrimarySmall;
        this.x = denaliButtonDefaultSmall;
        this.y = multiUserAvatar;
        this.z = imageView;
    }
}
