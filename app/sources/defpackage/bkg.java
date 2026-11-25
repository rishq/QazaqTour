package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ScrollView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bkg extends ScrollView {
    public final /* synthetic */ ckg b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkg(ckg ckgVar, Context context) {
        super(context);
        this.b = ckgVar;
    }

    public final void a(int i) {
        int height = getChildAt(0).getHeight() - getHeight();
        if (height < 0) {
            height = 0;
        }
        smoothScrollTo(0, ixr.d(i, 0, height));
    }

    @Override // android.widget.ScrollView
    public final void fling(int i) {
        ckg ckgVar = this.b;
        int i2 = ckgVar.b;
        if (getChildCount() == 0) {
            return;
        }
        a(ixr.d((((i2 / 2) + getScrollY()) / i2) + gmk.b(i / 1000.0f), 0, ckgVar.g.size() - 1) * i2);
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return zOnTouchEvent;
        }
        float scrollY = getScrollY();
        int i = this.b.b;
        a(gmk.b(scrollY / i) * i);
        return zOnTouchEvent;
    }
}
