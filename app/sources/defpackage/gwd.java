package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gwd extends ek20 {
    public final TextView s;
    public final TextView t;
    public final ei u;
    public vge v;

    public gwd(y68 y68Var, View view, TextView textView, TextView textView2, ei eiVar) {
        super(y68Var, view, 0);
        this.s = textView;
        this.t = textView2;
        this.u = eiVar;
    }

    public static gwd u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (gwd) z68.c(layoutInflater, R.layout.fragment_gdpr_email_signup, viewGroup, false);
    }

    public abstract void v(vge vgeVar);
}
