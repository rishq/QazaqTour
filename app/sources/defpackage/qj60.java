package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qj60 extends RelativeLayout {
    public final v340 b;
    public boolean c;

    public qj60(Context context, String str, String str2, String str3) {
        super(context);
        v340 v340Var = new v340(context);
        v340Var.c = str;
        this.b = v340Var;
        v340Var.e = str2;
        v340Var.d = str3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.c) {
            return false;
        }
        this.b.a(motionEvent);
        return false;
    }
}
