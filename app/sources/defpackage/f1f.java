package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class f1f {
    public static final Object a = new Object();
    public static i070 b;
    public static HandlerThread c;

    public static i070 a(Context context) {
        i070 i070Var;
        synchronized (a) {
            try {
                i070Var = b;
                if (i070Var == null) {
                    i070Var = new i070(context.getApplicationContext(), context.getMainLooper());
                    b = i070Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i070Var;
    }

    public abstract ConnectionResult b(rv60 rv60Var, gf50 gf50Var, String str, Executor executor);

    public abstract void c(rv60 rv60Var, ServiceConnection serviceConnection);
}
