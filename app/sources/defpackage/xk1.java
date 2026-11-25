package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xk1 {
    public static final wk1 b = new wk1(new pg9((byte) 3));
    public static final int c = -100;
    public static x7j d = null;
    public static x7j e = null;
    public static Boolean f = null;
    public static boolean g = false;
    public static final o52 h = new o52(0);
    public static final Object i = new Object();
    public static final Object j = new Object();

    public static boolean c(Context context) {
        if (f == null) {
            try {
                int i2 = qo1.b;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) qo1.class), po1.a() | 128).metaData;
                if (bundle != null) {
                    f = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f = Boolean.FALSE;
            }
        }
        return f.booleanValue();
    }

    public static void f(il1 il1Var) {
        synchronized (i) {
            try {
                o52 o52Var = h;
                o52Var.getClass();
                h52 h52Var = new h52(o52Var);
                while (h52Var.hasNext()) {
                    xk1 xk1Var = (xk1) ((WeakReference) h52Var.next()).get();
                    if (xk1Var == il1Var || xk1Var == null) {
                        h52Var.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean g(int i2);

    public abstract void h(int i2);

    public abstract void i(View view);

    public abstract void k(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void l(CharSequence charSequence);

    public abstract rc m(qc qcVar);
}
