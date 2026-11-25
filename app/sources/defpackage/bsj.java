package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.ui.map.MapDownloadIndicatorView;
import com.alltrails.magicimagepager.MagicImagePager;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bsj extends ek20 {
    public static final /* synthetic */ int H = 0;
    public final MaterialCardView A;
    public final ImageView B;
    public final View C;
    public final ImageView D;
    public final TextView E;
    public final ComposeView F;
    public ksj G;
    public final View s;
    public final MapDownloadIndicatorView t;
    public final ImageView u;
    public final TextView v;
    public final TextView w;
    public final MagicImagePager x;
    public final ConstraintLayout y;
    public final ImageView z;

    public bsj(y68 y68Var, View view, View view2, MapDownloadIndicatorView mapDownloadIndicatorView, ImageView imageView, TextView textView, TextView textView2, MagicImagePager magicImagePager, ConstraintLayout constraintLayout, ImageView imageView2, MaterialCardView materialCardView, ImageView imageView3, View view3, ImageView imageView4, TextView textView3, ComposeView composeView) {
        super(y68Var, view, 0);
        this.s = view2;
        this.t = mapDownloadIndicatorView;
        this.u = imageView;
        this.v = textView;
        this.w = textView2;
        this.x = magicImagePager;
        this.y = constraintLayout;
        this.z = imageView2;
        this.A = materialCardView;
        this.B = imageView3;
        this.C = view3;
        this.D = imageView4;
        this.E = textView3;
        this.F = composeView;
    }

    public abstract void u(ksj ksjVar);
}
