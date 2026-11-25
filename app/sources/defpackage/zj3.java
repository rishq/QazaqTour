package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zj3 {
    public int a;
    public boolean b;
    public final Serializable c;
    public Object d;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Serializable, uw30[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [ebz[], java.io.Serializable] */
    public zj3(int i, byte b) {
        switch (b) {
            case 2:
                this.c = new uw30[i];
                this.b = false;
                break;
            default:
                this.c = new ebz[i];
                this.b = false;
                break;
        }
    }

    public void a() {
        this.a = 0;
        this.b = true;
    }

    public void b(t040 t040Var, boolean z) {
        MotionEvent motionEvent = (MotionEvent) t040Var.e;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a = t040Var.d;
            this.b = false;
        } else if ((action == 1 || action == 2) && z) {
            a();
        }
        ((GestureDetector) this.d).onTouchEvent(motionEvent);
    }

    public zj3(Context context, r31 r31Var) {
        this.c = r31Var;
        this.a = 0;
        this.d = new GestureDetector(context, new kjg(this));
    }
}
