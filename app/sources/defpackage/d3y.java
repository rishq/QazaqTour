package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d3y implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public d3y(wt40 wt40Var, do40 do40Var) {
        this.c = do40Var;
        this.d = wt40Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ViewGroup) obj2).addView((b3y) obj, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ((wt40) obj).t(view, (do40) obj2, 10);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.b) {
            case 0:
                ((ViewGroup) this.c).addView((b3y) this.d, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    public d3y(ViewGroup viewGroup, b3y b3yVar) {
        this.c = viewGroup;
        this.d = b3yVar;
    }

    private final void a(View view) {
    }
}
