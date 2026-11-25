package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g4j implements dj20 {
    public final ConstraintLayout a;
    public final TextView b;
    public final ComposeView c;
    public final p03 d;

    public g4j(ConstraintLayout constraintLayout, TextView textView, ComposeView composeView, p03 p03Var) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = composeView;
        this.d = p03Var;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
