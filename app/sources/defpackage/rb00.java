package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.alltrails.alltrails.ui.map.MapDownloadIndicatorView;
import com.alltrails.denali.view.DenaliLinkPrimarySmall;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rb00 extends ek20 {
    public static final /* synthetic */ int E = 0;
    public final ImageView A;
    public final TextView B;
    public final TextView C;
    public final CardView D;
    public final DenaliLinkPrimarySmall s;
    public final ImageView t;
    public final TextView u;
    public final ImageView v;
    public final ImageView w;
    public final MapDownloadIndicatorView x;
    public final ImageView y;
    public final TextView z;

    public rb00(y68 y68Var, View view, DenaliLinkPrimarySmall denaliLinkPrimarySmall, ImageView imageView, TextView textView, ImageView imageView2, ImageView imageView3, MapDownloadIndicatorView mapDownloadIndicatorView, ImageView imageView4, TextView textView2, ImageView imageView5, TextView textView3, TextView textView4, CardView cardView) {
        super(y68Var, view, 0);
        this.s = denaliLinkPrimarySmall;
        this.t = imageView;
        this.u = textView;
        this.v = imageView2;
        this.w = imageView3;
        this.x = mapDownloadIndicatorView;
        this.y = imageView4;
        this.z = textView2;
        this.A = imageView5;
        this.B = textView3;
        this.C = textView4;
        this.D = cardView;
    }
}
