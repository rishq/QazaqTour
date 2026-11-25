package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fyd extends ek20 {
    public static final /* synthetic */ int y = 0;
    public final TextInputEditText s;
    public final ComposeView t;
    public final TextView u;
    public ihs v;
    public rht w;
    public x3s x;

    public fyd(y68 y68Var, View view, TextInputEditText textInputEditText, ComposeView composeView, TextView textView) {
        super(y68Var, view, 2);
        this.s = textInputEditText;
        this.t = composeView;
        this.u = textView;
    }

    public abstract void u(rht rhtVar);

    public abstract void v(x3s x3sVar);

    public abstract void w(ihs ihsVar);
}
