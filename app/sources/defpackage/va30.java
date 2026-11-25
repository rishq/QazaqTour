package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class va30 {
    public static final va30 b;
    public a61 a;

    static {
        va30 va30Var = new va30();
        va30Var.a = null;
        b = va30Var;
    }

    public static a61 a(Context context) {
        a61 a61Var;
        va30 va30Var = b;
        synchronized (va30Var) {
            try {
                a61Var = va30Var.a;
                if (a61Var == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    a61Var = new a61(context, (byte) 2);
                    va30Var.a = a61Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a61Var;
    }
}
