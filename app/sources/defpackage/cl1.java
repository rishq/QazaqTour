package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cl1 {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, il1 il1Var) {
        Objects.requireNonNull(il1Var);
        bi1 bi1Var = new bi1(il1Var, (byte) 1);
        pt3.j(obj).registerOnBackInvokedCallback(1000000, bi1Var);
        return bi1Var;
    }

    public static void c(Object obj, Object obj2) {
        pt3.j(obj).unregisterOnBackInvokedCallback(pt3.i(obj2));
    }
}
