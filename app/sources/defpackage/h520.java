package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.denali.view.DenaliLinkPrimaryMedium;
import com.qazaqtour.tagcloud.TagCloud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h520 extends ek20 {
    public static final /* synthetic */ int H = 0;
    public final CardView A;
    public final TextView B;
    public final View C;
    public final DenaliLinkPrimaryMedium D;
    public final ImageView E;
    public emt F;
    public skt G;
    public final TagCloud s;
    public final zhg t;
    public final aig u;
    public final DenaliLinkPrimaryMedium v;
    public final ComposeView w;
    public final ConstraintLayout x;
    public final ImageView y;
    public final ComposeView z;

    public h520(y68 y68Var, View view, TagCloud tagCloud, zhg zhgVar, aig aigVar, DenaliLinkPrimaryMedium denaliLinkPrimaryMedium, ComposeView composeView, ConstraintLayout constraintLayout, ImageView imageView, ComposeView composeView2, CardView cardView, TextView textView, View view2, DenaliLinkPrimaryMedium denaliLinkPrimaryMedium2, ImageView imageView2) {
        super(y68Var, view, 2);
        this.s = tagCloud;
        this.t = zhgVar;
        this.u = aigVar;
        this.v = denaliLinkPrimaryMedium;
        this.w = composeView;
        this.x = constraintLayout;
        this.y = imageView;
        this.z = composeView2;
        this.A = cardView;
        this.B = textView;
        this.C = view2;
        this.D = denaliLinkPrimaryMedium2;
        this.E = imageView2;
    }
}
