package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.HandlerThread;
import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rz implements s0o {
    public final to6 a;
    public final q0b b;
    public final ConnectivityManager c;
    public final d03 d;
    public final tfj e;
    public final boolean f;
    public final mxt g;
    public final wvh h;
    public final AtomicBoolean i;
    public final e6x j;
    public final g1s k;
    public final g1s l;
    public final qhn m;
    public final v2y n;
    public final lz o;

    public rz(to6 to6Var, q0b q0bVar, ConnectivityManager connectivityManager, d03 d03Var, tfj tfjVar, boolean z, mxt mxtVar, wvh wvhVar, rmj rmjVar) {
        Object obj;
        ycd nfVar;
        to6Var.getClass();
        connectivityManager.getClass();
        d03Var.getClass();
        tfjVar.getClass();
        wvhVar.getClass();
        rmjVar.getClass();
        this.a = to6Var;
        this.b = q0bVar;
        this.c = connectivityManager;
        this.d = d03Var;
        this.e = tfjVar;
        this.f = z;
        this.g = mxtVar;
        this.h = wvhVar;
        this.i = new AtomicBoolean(false);
        Network[] allNetworks = connectivityManager.getAllNetworks();
        allNetworks.getClass();
        int length = allNetworks.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = hxm.c;
                break;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(allNetworks[i]);
            if (networkCapabilities != null) {
                if (this.f && !networkCapabilities.hasCapability(37) && networkCapabilities.hasTransport(10)) {
                    obj = kxm.c;
                    break;
                } else if (networkCapabilities.hasCapability(12)) {
                    obj = jxm.c;
                    break;
                }
            }
            i++;
        }
        e6x e6xVarO = al6.O(obj);
        this.j = e6xVarO;
        if (rmjVar instanceof qmj) {
            nfVar = new nf(new qm(new iz((lxm) e6xVarO.getValue(), (lxm) e6xVarO.getValue()), new nfd(e6xVarO, this.d.g, new fd(3, (Continuation) null, (byte) 1)), new jz(this, null), (byte) 5), (byte) 1);
        } else {
            nfVar = e6xVarO;
        }
        to6 to6Var2 = this.a;
        Object value = e6xVarO.getValue();
        c56 c56Var = i5w.a;
        g1s g1sVarU = oo3.U(nfVar, to6Var2, c56Var, value);
        this.k = g1sVarU;
        this.l = oo3.U(new qz(g1sVarU, (byte) 0), this.a, c56Var, Boolean.valueOf(((lxm) g1sVarU.b.getValue()).c()));
        this.m = cn1.j(b(0L), h.b).E(this.b);
        this.n = myh.b(new u6(HttpConstants.CR));
        this.o = new lz(this);
    }

    @Override // defpackage.s0o
    public final boolean a() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = this.c;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(1);
    }

    @Override // defpackage.s0o
    public final ycd b(long j) {
        return j740.v(new ced(o41.t(this.l, j), new kz(this, null, (byte) 1)));
    }

    @Override // defpackage.s0o
    public final ycd c() {
        return j740.v(new ced(o41.t(this.k, 0L), new kz(this, null, (byte) 0)));
    }

    @Override // defpackage.s0o
    public final qhn d() {
        qhn qhnVar = this.m;
        qhnVar.getClass();
        return qhnVar;
    }

    @Override // defpackage.s0o
    public final boolean isConnected() {
        return ((lxm) this.k.b.getValue()).c();
    }

    @Override // defpackage.s0o
    public final void start() {
        if (this.i.compareAndSet(false, true)) {
            HandlerThread handlerThread = new HandlerThread("OfflineControllerCallbackThread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            lz lzVar = this.o;
            boolean z = this.f;
            ConnectivityManager connectivityManager = this.c;
            if (z) {
                connectivityManager.registerBestMatchingNetworkCallback((NetworkRequest) this.n.getValue(), lzVar, handler);
            } else {
                connectivityManager.registerDefaultNetworkCallback(lzVar, handler);
            }
        }
    }
}
