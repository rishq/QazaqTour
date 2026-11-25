package defpackage;

import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j630 {
    static {
        myh.a(f2i.NONE, qp.K);
    }

    public static final Window a(View view) {
        Field field;
        view.getClass();
        xvh xvhVar = g630.a;
        View rootView = view.getRootView();
        rootView.getClass();
        Class cls = (Class) g630.a.getValue();
        if (cls != null && cls.isInstance(rootView) && (field = (Field) g630.b.getValue()) != null) {
            Object obj = field.get(rootView);
            if (obj != null) {
                return (Window) obj;
            }
            k530.j("null cannot be cast to non-null type android.view.Window");
        }
        return null;
    }
}
