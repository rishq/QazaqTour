package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzfmt;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mq20 implements i33, j33 {
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;

    public mq20(Context context, Looper looper) {
        this.d = new g620((Object) context.getApplicationContext(), (byte) 1);
        this.e = new n3y(new Handler(looper, null));
        this.f = new n3y(new Handler(Looper.getMainLooper(), null));
    }

    public void a(final boolean z, final boolean z2) {
        n3y n3yVar = (n3y) this.e;
        if (z && z2) {
            n3yVar.e(new Runnable() { // from class: kq20
                @Override // java.lang.Runnable
                public final void run() {
                    ((g620) this.b.d).m(z, z2);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        n3y n3yVar2 = (n3y) this.f;
        n3yVar2.a.postDelayed(new w0v(this, atomicBoolean, (byte) 21), 1000L);
        n3yVar.e(new Runnable() { // from class: lq20
            @Override // java.lang.Runnable
            public final void run() {
                atomicBoolean.set(false);
                ((g620) this.b.d).m(z, z2);
            }
        });
    }

    public void b(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        if (this.b) {
            a(true, z);
        }
    }

    public synchronized void c(Context context) {
        try {
            if (this.b) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            this.f = applicationContext;
            if (applicationContext == null) {
                this.f = context;
            } else {
                context = applicationContext;
            }
            xa40.a(context);
            qa40 qa40Var = xa40.M3;
            qb40 qb40Var = qb40.d;
            this.c = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            if (!((Boolean) qb40Var.c.a(xa40.Fa)).booleanValue() || Build.VERSION.SDK_INT < 33) {
                ((Context) this.f).registerReceiver((fl1) this.d, intentFilter);
            } else {
                ((Context) this.f).registerReceiver((fl1) this.d, intentFilter, 4);
            }
            this.b = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d() {
        synchronized (this.f) {
            try {
                if (((bw50) this.d).isConnected() || ((bw50) this.d).isConnecting()) {
                    ((bw50) this.d).disconnect();
                }
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void e(Context context, fl1 fl1Var) {
        if (this.c) {
            ((WeakHashMap) this.e).remove(fl1Var);
        } else {
            context.unregisterReceiver(fl1Var);
        }
    }

    @Override // defpackage.i33
    public void h0(Bundle bundle) {
        synchronized (this.f) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                try {
                    iw50 iw50Var = (iw50) ((bw50) this.d).getService();
                    zzfmt zzfmtVar = new zzfmt(1, ((xv50) this.e).c());
                    Parcel parcelL0 = iw50Var.l0();
                    m540.c(parcelL0, zzfmtVar);
                    iw50Var.E1(2, parcelL0);
                } catch (Exception unused) {
                } finally {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i33
    public void g0(int i) {
    }

    @Override // defpackage.j33
    public void l0(ConnectionResult connectionResult) {
    }

    public mq20(Context context, Looper looper, xv50 xv50Var) {
        this.f = new Object();
        this.b = false;
        this.c = false;
        this.e = xv50Var;
        this.d = new bw50(12800000, this, this, context, looper);
    }

    public mq20() {
        this.b = false;
        this.e = new WeakHashMap();
        this.d = new fl1(this, (byte) 12);
    }
}
