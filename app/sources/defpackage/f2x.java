package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f2x extends h33 {
    public final GestureDetector i;

    public f2x(Context context, dr5 dr5Var) {
        super(context, dr5Var);
        this.i = new GestureDetector(context, new d2x(this));
    }

    @Override // defpackage.h33
    public final boolean a(MotionEvent motionEvent) {
        return this.i.onTouchEvent(motionEvent);
    }
}
