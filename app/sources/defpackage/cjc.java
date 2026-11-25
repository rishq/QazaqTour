package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.denali.view.DenaliButtonDefaultSmall;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class cjc extends ek20 {
    public static final /* synthetic */ int y = 0;
    public final ComposeView s;
    public final DenaliButtonDefaultSmall t;
    public final ComposeView u;
    public final ConstraintLayout v;
    public final TextView w;
    public final TextView x;

    public cjc(y68 y68Var, View view, ComposeView composeView, DenaliButtonDefaultSmall denaliButtonDefaultSmall, ComposeView composeView2, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(y68Var, view, 0);
        this.s = composeView;
        this.t = denaliButtonDefaultSmall;
        this.u = composeView2;
        this.v = constraintLayout;
        this.w = textView;
        this.x = textView2;
    }
}
