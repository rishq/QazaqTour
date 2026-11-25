package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mx50 extends lx50 {
    public static mx50 i;

    public static final mx50 f(Context context) {
        mx50 mx50Var;
        synchronized (mx50.class) {
            try {
                mx50Var = i;
                if (mx50Var == null) {
                    mx50Var = new mx50(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
                    i = mx50Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mx50Var;
    }
}
