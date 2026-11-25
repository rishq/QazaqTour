package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m7t implements ComponentCallbacks2, i8i {
    public static final q7t l;
    public final a b;
    public final Context c;
    public final l7i d;
    public final wgw e;
    public final o7t f;
    public final cey g;
    public final vd h;
    public final e66 i;
    public final CopyOnWriteArrayList j;
    public final q7t k;

    static {
        q7t q7tVar = (q7t) new q7t().c(Bitmap.class);
        q7tVar.o = true;
        l = q7tVar;
        ((q7t) new q7t().c(oze.class)).o = true;
    }

    public m7t(a aVar, l7i l7iVar, o7t o7tVar, Context context) {
        q7t q7tVar;
        wgw wgwVar = new wgw((byte) 10);
        cv5 cv5Var = aVar.h;
        this.g = new cey();
        vd vdVar = new vd(this, (byte) 21);
        this.h = vdVar;
        this.b = aVar;
        this.d = l7iVar;
        this.f = o7tVar;
        this.e = wgwVar;
        this.c = context;
        Context applicationContext = context.getApplicationContext();
        l7t l7tVar = new l7t(this, wgwVar);
        cv5Var.getClass();
        boolean z = szr.n(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        e66 wl8Var = z ? new wl8(applicationContext, l7tVar) : new ben();
        this.i = wl8Var;
        synchronized (aVar.i) {
            if (aVar.i.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            aVar.i.add(this);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            l7iVar.b(this);
        } else {
            ta20.M().post(vdVar);
        }
        l7iVar.b(wl8Var);
        this.j = new CopyOnWriteArrayList(aVar.e.d);
        e0f e0fVar = aVar.e;
        synchronized (e0fVar) {
            q7tVar = e0fVar.h;
            if (q7tVar == null) {
                q7tVar = new q7t();
                q7tVar.o = true;
                e0fVar.h = q7tVar;
            }
        }
        synchronized (this) {
            q7t q7tVar2 = (q7t) q7tVar.clone();
            if (q7tVar2.o && !q7tVar2.p) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            q7tVar2.p = true;
            q7tVar2.o = true;
            this.k = q7tVar2;
        }
    }

    public final w6t b(Class cls) {
        return new w6t(this.b, this, cls, this.c);
    }

    public final w6t f() {
        return b(Bitmap.class).a(l);
    }

    public final void j(ydy ydyVar) {
        if (ydyVar == null) {
            return;
        }
        boolean zM = m(ydyVar);
        o6t request = ydyVar.getRequest();
        if (zM) {
            return;
        }
        a aVar = this.b;
        synchronized (aVar.i) {
            try {
                Iterator it = aVar.i.iterator();
                while (it.hasNext()) {
                    if (((m7t) it.next()).m(ydyVar)) {
                        return;
                    }
                }
                if (request != null) {
                    ydyVar.h(null);
                    request.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void k() {
        wgw wgwVar = this.e;
        wgwVar.c = true;
        for (o6t o6tVar : ta20.K((Set) wgwVar.d)) {
            if (o6tVar.isRunning()) {
                o6tVar.pause();
                ((HashSet) wgwVar.e).add(o6tVar);
            }
        }
    }

    public final synchronized void l() {
        wgw wgwVar = this.e;
        wgwVar.c = false;
        for (o6t o6tVar : ta20.K((Set) wgwVar.d)) {
            if (!o6tVar.b() && !o6tVar.isRunning()) {
                o6tVar.j();
            }
        }
        ((HashSet) wgwVar.e).clear();
    }

    public final synchronized boolean m(ydy ydyVar) {
        o6t request = ydyVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.e.l(request)) {
            return false;
        }
        this.g.b.remove(ydyVar);
        ydyVar.h(null);
        return true;
    }

    @Override // defpackage.i8i
    public final synchronized void onDestroy() {
        try {
            this.g.onDestroy();
            Iterator it = ta20.K(this.g.b).iterator();
            while (it.hasNext()) {
                j((ydy) it.next());
            }
            this.g.b.clear();
            wgw wgwVar = this.e;
            Iterator it2 = ta20.K((Set) wgwVar.d).iterator();
            while (it2.hasNext()) {
                wgwVar.l((o6t) it2.next());
            }
            ((HashSet) wgwVar.e).clear();
            this.d.A(this);
            this.d.A(this.i);
            ta20.M().removeCallbacks(this.h);
            a aVar = this.b;
            synchronized (aVar.i) {
                if (!aVar.i.contains(this)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                aVar.i.remove(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.i8i
    public final synchronized void onStart() {
        l();
        this.g.onStart();
    }

    @Override // defpackage.i8i
    public final synchronized void onStop() {
        k();
        this.g.onStop();
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.e + ", treeNode=" + this.f + "}";
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }
}
