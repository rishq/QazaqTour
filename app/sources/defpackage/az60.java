package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cloudmessaging.zzt;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class az60 implements ServiceConnection {
    public byte b = 0;
    public final Messenger c;
    public fzq d;
    public final ArrayDeque e;
    public final SparseArray f;
    public final /* synthetic */ b470 g;

    public az60(b470 b470Var) {
        this.g = b470Var;
        jq30 jq30Var = new jq30(Looper.getMainLooper(), new wu60(this, (byte) 0));
        Looper.getMainLooper();
        this.c = new Messenger(jq30Var);
        this.e = new ArrayDeque();
        this.f = new SparseArray();
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            byte b = this.b;
            if (b == 0) {
                throw new IllegalStateException();
            }
            if (b != 1 && b != 2) {
                if (b != 3) {
                    return;
                }
                this.b = (byte) 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.b = (byte) 4;
            d36.b().c((Context) this.g.b, this);
            zzt zztVar = new zzt(str, securityException);
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                ((z070) it.next()).b(zztVar);
            }
            this.e.clear();
            int i = 0;
            while (true) {
                int size = this.f.size();
                SparseArray sparseArray = this.f;
                if (i >= size) {
                    sparseArray.clear();
                    return;
                } else {
                    ((z070) sparseArray.valueAt(i)).b(zztVar);
                    i++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.b == 2 && this.e.isEmpty() && this.f.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.b = (byte) 3;
                d36.b().c((Context) this.g.b, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized boolean d(z070 z070Var) {
        byte b = this.b;
        Object[] objArr = 0;
        byte b2 = 1;
        if (b != 0) {
            if (b == 1) {
                this.e.add(z070Var);
                return true;
            }
            if (b != 2) {
                return false;
            }
            this.e.add(z070Var);
            ((ScheduledExecutorService) this.g.c).execute(new op60(this, objArr == true ? 1 : 0));
            return true;
        }
        this.e.add(z070Var);
        cn1.A(this.b == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.b = (byte) 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (d36.b().a((Context) this.g.b, intent, this, 1)) {
                ((ScheduledExecutorService) this.g.c).schedule(new op60(this, b2), 30L, TimeUnit.SECONDS);
            } else {
                a("Unable to bind to service");
            }
        } catch (SecurityException e) {
            b("Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.g.c).execute(new g050(this, iBinder, (byte) 15));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.g.c).execute(new kd50((Object) this, (byte) 23));
    }
}
