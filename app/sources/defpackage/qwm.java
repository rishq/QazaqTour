package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qwm extends ConnectivityManager.NetworkCallback implements fxm {
    public final vy2 b;
    public final xxg c;
    public final v2y d;
    public final AtomicReference e = new AtomicReference(null);
    public final AtomicReference f = new AtomicReference(h66.b);
    public final CopyOnWriteArrayList g = new CopyOnWriteArrayList();
    public final AtomicBoolean h = new AtomicBoolean(false);

    public qwm(vy2 vy2Var, xxg xxgVar, v2y v2yVar) {
        this.b = vy2Var;
        this.c = xxgVar;
        this.d = v2yVar;
    }

    @Override // defpackage.fxm
    public final void J0() {
        this.b.a.submit(new pwm(this, (byte) 1)).getClass();
    }

    @Override // defpackage.fxm
    public final void N(exm exmVar) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            this.g.add(exmVar);
            Object obj = this.f.get();
            obj.getClass();
            exmVar.b((k66) obj);
            Unit unit = Unit.a;
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            ((zxg) this.c).c(pwg.d, thB);
        }
    }

    public final void a(Network network) {
        synchronized (this.e) {
            this.e.set(network);
            Unit unit = Unit.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    public final void b(Network network, NetworkCapabilities networkCapabilities) {
        k66 i66Var;
        Object fctVar;
        if (Intrinsics.f(network, this.e.get())) {
            if (networkCapabilities != null) {
                boolean zHasCapability = networkCapabilities.hasCapability(12);
                boolean zHasCapability2 = networkCapabilities.hasCapability(16);
                if (!zHasCapability) {
                    i66Var = f66.b;
                } else if (networkCapabilities.hasTransport(1)) {
                    i66Var = new j66(zHasCapability2);
                } else {
                    i66Var = networkCapabilities.hasTransport(0) ? new i66(zHasCapability2) : new g66(zHasCapability2);
                }
                if (i66Var == null) {
                    i66Var = f66.b;
                }
            } else {
                i66Var = f66.b;
            }
            AtomicReference atomicReference = this.f;
            if (Intrinsics.f(atomicReference.get(), i66Var)) {
                return;
            }
            atomicReference.set(i66Var);
            Iterator it = this.g.iterator();
            it.getClass();
            while (it.hasNext()) {
                exm exmVar = (exm) it.next();
                try {
                    ect ectVar = gct.c;
                    exmVar.b(i66Var);
                    Unit unit = Unit.a;
                    fctVar = Unit.a;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    ((zxg) this.c).c(pwg.d, thB);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.a.submit(new pwm(this, (byte) 0)).getClass();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        network.getClass();
        a(network);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        b(network, networkCapabilities);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        if (network.equals(this.e.get())) {
            a(null);
            b(null, null);
        }
    }
}
