package defpackage;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.qazaqtour.trails.ui.flyoverroutedetails.FlyoverRouteDetailsComponent;
import com.qazaqtour.trails.ui.playpause.PlayPauseComponent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nm00 extends ek20 {
    public static final /* synthetic */ int y = 0;
    public final ImageButton s;
    public final FlyoverAnimationView t;
    public final FlyoverRouteDetailsComponent u;
    public final ProgressBar v;
    public final View w;
    public final PlayPauseComponent x;

    public nm00(y68 y68Var, View view, ImageButton imageButton, FlyoverAnimationView flyoverAnimationView, FlyoverRouteDetailsComponent flyoverRouteDetailsComponent, ProgressBar progressBar, View view2, PlayPauseComponent playPauseComponent) {
        super(y68Var, view, 0);
        this.s = imageButton;
        this.t = flyoverAnimationView;
        this.u = flyoverRouteDetailsComponent;
        this.v = progressBar;
        this.w = view2;
        this.x = playPauseComponent;
    }
}
