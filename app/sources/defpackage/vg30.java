package defpackage;

import android.app.Activity;
import android.view.Window;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vg30 {
    public final Activity a;
    public final Window b;
    public final Function1 c;
    public final Function2 d;
    public Window.Callback e;

    public vg30(Activity activity, Window window, Function1 function1, Function2 function2) {
        window.getClass();
        this.a = activity;
        this.b = window;
        this.c = function1;
        this.d = function2;
    }

    public final void a() {
        Window window = this.b;
        if (window.getCallback() instanceof yf30) {
            return;
        }
        Window.Callback callback = window.getCallback();
        this.e = callback;
        window.setCallback(new yf30(callback, this.a, this.c, this.d));
    }

    public final void b() {
        Window.Callback callback;
        Window window = this.b;
        if ((window.getCallback() instanceof yf30) && (callback = this.e) != null) {
            window.setCallback(callback);
        }
        this.e = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vg30(Activity activity, Function1 function1, Function2 function2) {
        activity.getClass();
        Window window = activity.getWindow();
        window.getClass();
        this(activity, window, function1, function2);
    }
}
