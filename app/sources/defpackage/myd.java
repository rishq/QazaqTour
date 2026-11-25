package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class myd extends ek20 {
    public static final /* synthetic */ int z = 0;
    public final LottieAnimationView s;
    public final DenaliButtonPrimaryMedium t;
    public final yxd u;
    public final ImageView v;
    public final TextView w;
    public final TextView x;
    public sb60 y;

    public myd(y68 y68Var, View view, LottieAnimationView lottieAnimationView, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium, yxd yxdVar, ImageView imageView, TextView textView, TextView textView2) {
        super(y68Var, view, 5);
        this.s = lottieAnimationView;
        this.t = denaliButtonPrimaryMedium;
        this.u = yxdVar;
        this.v = imageView;
        this.w = textView;
        this.x = textView2;
    }
}
