package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bxw implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ View c;
    public final /* synthetic */ z930 d;

    public /* synthetic */ bxw(z930 z930Var, View view, byte b) {
        this.b = b;
        this.d = z930Var;
        this.c = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.b;
        View view = this.c;
        z930 z930Var = this.d;
        switch (b) {
            case 0:
                if (((qfu) z930Var.d).m()) {
                    return false;
                }
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            default:
                if (((qfu) ((dxw) z930Var).d).m()) {
                    return false;
                }
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
        }
    }
}
