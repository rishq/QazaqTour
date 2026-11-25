package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class znv implements ServiceConnection {
    public final Context b;
    public final lng d;
    public final z340 e;
    public final f26 g;
    public IBinder h;
    public volatile boolean i;
    public int j;
    public final ynv k;
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final HashMap f = new HashMap();

    /* JADX WARN: Type inference failed for: r2v1, types: [ynv] */
    public znv(Context context, lng lngVar, z340 z340Var, f26 f26Var) {
        context.getClass();
        this.b = context;
        lngVar.getClass();
        this.d = lngVar;
        this.e = z340Var;
        this.g = f26Var;
        this.k = new IBinder.DeathRecipient() { // from class: ynv
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                znv znvVar = this.a;
                znvVar.d.getClass();
                if (Log.isLoggable("ServiceConnection", 5)) {
                    Log.w("ServiceConnection", "Binder died for client:HealthData");
                }
                znvVar.d(new RemoteException("Binder died"));
            }
        };
    }

    public final void a(Exception exc) {
        HashSet hashSet;
        e();
        z340 z340Var = this.e;
        synchronized (((HashSet) z340Var.c)) {
            hashSet = new HashSet((HashSet) z340Var.c);
            ((HashSet) z340Var.c).clear();
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((ouv) it.next()).j(exc);
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
        for (e63 e63Var : new ArrayList(concurrentLinkedQueue)) {
            if (concurrentLinkedQueue.remove(e63Var)) {
                e63Var.c(exc);
            }
        }
    }

    public final void b() {
        if (this.i) {
            return;
        }
        try {
            Context context = this.b;
            Intent intent = new Intent().setPackage((String) this.d.c);
            this.d.getClass();
            this.i = context.bindService(intent.setAction("androidx.health.ACTION_BIND_HEALTH_DATA_SERVICE"), this, 129);
            if (this.i) {
                return;
            }
            this.d.getClass();
            wgj.H("Connection to service is not available for package '" + ((String) this.d.c) + "' and action 'androidx.health.ACTION_BIND_HEALTH_DATA_SERVICE'.");
            IllegalStateException illegalStateException = new IllegalStateException("Service not available");
            this.j = 10;
            d(illegalStateException);
        } catch (SecurityException e) {
            wgj.X("Failed to bind connection '" + this.d.j() + "', no permission or service not found.", e);
            this.i = false;
            this.h = null;
            throw e;
        }
    }

    public final void c(e63 e63Var) {
        try {
            e63Var.f(this.e);
            IBinder iBinder = this.h;
            iBinder.getClass();
            e63Var.a(iBinder);
        } catch (DeadObjectException e) {
            d(e);
        } catch (RemoteException e2) {
            e = e2;
            e63Var.c(e);
        } catch (RuntimeException e3) {
            e = e3;
            e63Var.c(e);
        }
    }

    public final synchronized void d(Exception exc) {
        IBinder iBinder = this.h;
        if (iBinder != null && iBinder.isBinderAlive()) {
            if (Log.isLoggable("ServiceConnection", 5)) {
                Log.w("ServiceConnection", "Connection is already re-established. No need to reconnect again");
            }
            return;
        }
        a(exc);
        if (this.j < 10) {
            StringBuilder sb = new StringBuilder("WCS SDK Client 'HealthData' disconnected, retrying connection. Retry attempt: ");
            this.d.getClass();
            sb.append(this.j);
            wgj.X(sb.toString(), exc);
            f26 f26Var = this.g;
            long j = 200 << this.j;
            Handler handler = f26Var.c;
            handler.sendMessageDelayed(handler.obtainMessage(2, this), j);
        } else {
            wgj.I("Connection disconnected and maximum number of retries reached.", exc);
        }
    }

    public final void e() {
        if (this.i) {
            try {
                this.b.unbindService(this);
            } catch (IllegalArgumentException e) {
                wgj.I("Failed to unbind the service. Ignoring and continuing", e);
            }
            this.i = false;
        }
        IBinder iBinder = this.h;
        if (iBinder != null) {
            try {
                iBinder.unlinkToDeath(this.k, 0);
            } catch (NoSuchElementException e2) {
                wgj.I("mDeathRecipient not linked", e2);
            }
            this.h = null;
        }
        wgj.B("ServiceConnection", "unbindService called");
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        this.d.getClass();
        wgj.H("Binding died for client 'HealthData'.");
        d(new RemoteException("Binding died"));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        this.d.getClass();
        wgj.H("Cannot bind client 'HealthData', binder is null");
        d(new IllegalStateException("Null binding"));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        wgj.B("ServiceConnection", "onServiceConnected(), componentName = " + componentName);
        if (iBinder == null) {
            wgj.H("Service connected but binder is null.");
            return;
        }
        this.j = 0;
        try {
            iBinder.linkToDeath(this.k, 0);
        } catch (RemoteException e) {
            wgj.X("Cannot link to death, binder already died. Cleaning operations.", e);
            d(e);
        }
        this.h = iBinder;
        Handler handler = this.g.c;
        handler.sendMessage(handler.obtainMessage(1, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        wgj.B("ServiceConnection", "onServiceDisconnected(), componentName = " + componentName);
    }
}
