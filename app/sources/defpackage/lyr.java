package defpackage;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lyr implements dj20 {
    public final ConstraintLayout a;
    public final ProgressBar b;
    public final ProgressBar c;
    public final ProgressBar d;
    public final ProgressBar e;
    public final ProgressBar f;
    public final ComposeView g;
    public final TextView h;
    public final TextView i;

    public lyr(ConstraintLayout constraintLayout, ProgressBar progressBar, ProgressBar progressBar2, ProgressBar progressBar3, ProgressBar progressBar4, ProgressBar progressBar5, ComposeView composeView, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = progressBar;
        this.c = progressBar2;
        this.d = progressBar3;
        this.e = progressBar4;
        this.f = progressBar5;
        this.g = composeView;
        this.h = textView;
        this.i = textView2;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
