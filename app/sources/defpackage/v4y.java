package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v4y implements View.OnLayoutChangeListener {
    public final /* synthetic */ View b;
    public final /* synthetic */ w4y c;

    public v4y(w4y w4yVar, View view) {
        this.c = w4yVar;
        this.b = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2 = this.b;
        if (view2.getVisibility() == 0) {
            this.c.c(view2);
        }
    }
}
