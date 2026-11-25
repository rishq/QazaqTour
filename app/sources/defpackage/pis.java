package defpackage;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pis extends ffl {
    public final p03 a;
    public final Context b;

    /* JADX WARN: Illegal instructions before constructor call */
    public pis(p03 p03Var) {
        ConstraintLayout constraintLayout = (ConstraintLayout) p03Var.b;
        super(constraintLayout);
        this.a = p03Var;
        this.b = constraintLayout.getContext();
    }
}
