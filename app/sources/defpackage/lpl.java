package defpackage;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lpl implements View.OnLayoutChangeListener {
    public final /* synthetic */ ch3 b;

    public lpl(ch3 ch3Var) {
        this.b = ch3Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        mz2 mz2Var;
        ch3 ch3Var = this.b;
        ImageView imageView = ch3Var.l;
        if (imageView.getVisibility() != 0 || (mz2Var = ch3Var.C) == null) {
            return;
        }
        zi3.R(mz2Var, imageView);
    }
}
