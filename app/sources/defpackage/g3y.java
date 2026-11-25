package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g3y implements ComponentCallbacks2 {
    public final WeakReference b;
    public Context c;
    public uxm d;
    public boolean e;
    public boolean f = true;

    public g3y(u1s u1sVar) {
        this.b = new WeakReference(u1sVar);
    }

    public final synchronized void a() {
        uxm ga6Var;
        try {
            u1s u1sVar = (u1s) this.b.get();
            if (u1sVar == null) {
                b();
            } else if (this.d == null) {
                if (u1sVar.h.b) {
                    Context context = u1sVar.a;
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                    if (connectivityManager == null || szr.n(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                        ga6Var = new ga6();
                    } else {
                        try {
                            ga6Var = new c9j(connectivityManager, this);
                        } catch (Exception unused) {
                            ga6Var = new ga6();
                        }
                    }
                } else {
                    ga6Var = new ga6();
                }
                this.d = ga6Var;
                this.f = ga6Var.e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.e) {
                return;
            }
            this.e = true;
            Context context = this.c;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            uxm uxmVar = this.d;
            if (uxmVar != null) {
                uxmVar.shutdown();
            }
            this.b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        if (((u1s) this.b.get()) == null) {
            b();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int i) {
        u1s u1sVar = (u1s) this.b.get();
        if (u1sVar != null) {
            y1s y1sVar = (y1s) u1sVar.c.getValue();
            if (y1sVar != null) {
                y1sVar.a.b(i);
                y1sVar.b.b(i);
            }
        } else {
            b();
        }
    }
}
