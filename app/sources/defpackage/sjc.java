package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.denali.view.DenaliButtonDefaultMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sjc extends ek20 {
    public static final /* synthetic */ int G = 0;
    public final ImageView A;
    public String B;
    public String C;
    public xjc D;
    public Integer E;
    public xu5 F;
    public final FrameLayout s;
    public final CardView t;
    public final LottieAnimationView u;
    public final TextView v;
    public final TextView w;
    public final DenaliButtonPrimaryMedium x;
    public final ImageView y;
    public final DenaliButtonDefaultMedium z;

    public sjc(y68 y68Var, View view, FrameLayout frameLayout, CardView cardView, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium, ImageView imageView, DenaliButtonDefaultMedium denaliButtonDefaultMedium, ImageView imageView2) {
        super(y68Var, view, 0);
        this.s = frameLayout;
        this.t = cardView;
        this.u = lottieAnimationView;
        this.v = textView;
        this.w = textView2;
        this.x = denaliButtonPrimaryMedium;
        this.y = imageView;
        this.z = denaliButtonDefaultMedium;
        this.A = imageView2;
    }

    public abstract void u(xu5 xu5Var);

    public abstract void v(Integer num);

    public abstract void w(xjc xjcVar);

    public abstract void x(String str);

    public abstract void y(String str);
}
