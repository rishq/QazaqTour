package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l71 extends ConnectivityManager.NetworkCallback {
    public static final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public final ConnectivityManager a;
    public final WeakReference b;
    public gu50 c;

    public l71(m71 m71Var, ConnectivityManager connectivityManager) {
        this.a = connectivityManager;
        this.b = new WeakReference(m71Var);
    }

    public final void a(NetworkRequest networkRequest) {
        this.a.registerNetworkCallback(networkRequest, this);
        d.add(this);
    }

    public final void b() {
        d.remove(this);
        this.a.unregisterNetworkCallback(this);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        network.getClass();
        WeakReference weakReference = this.b;
        m71 m71Var = (m71) weakReference.get();
        if (m71Var == null) {
            try {
                ect ectVar = gct.c;
                b();
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            m71Var = null;
        }
        if (m71Var == null) {
            return;
        }
        NetworkCapabilities networkCapabilities = this.a.getNetworkCapabilities(network);
        boolean z = true;
        if (networkCapabilities != null && (!networkCapabilities.hasCapability(16) || !networkCapabilities.hasCapability(12))) {
            z = false;
        }
        this.c = new gu50(network, weakReference, z);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z) {
        network.getClass();
        m71 m71Var = (m71) this.b.get();
        if (m71Var == null) {
            try {
                ect ectVar = gct.c;
                b();
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            m71Var = null;
        }
        gu50 gu50Var = m71Var != null ? this.c : null;
        if (gu50Var != null) {
            gu50.d(gu50Var, network, false, z, 2);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        m71 m71Var = (m71) this.b.get();
        if (m71Var == null) {
            try {
                ect ectVar = gct.c;
                b();
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            m71Var = null;
        }
        gu50 gu50Var = m71Var != null ? this.c : null;
        if (gu50Var != null) {
            gu50.d(gu50Var, network, networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(12), false, 4);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        m71 m71Var = (m71) this.b.get();
        if (m71Var == null) {
            try {
                ect ectVar = gct.c;
                b();
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            m71Var = null;
        }
        gu50 gu50Var = m71Var != null ? this.c : null;
        if (gu50Var != null) {
            gu50.d(gu50Var, network, false, false, 4);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        m71 m71Var = (m71) this.b.get();
        if (m71Var == null) {
            try {
                ect ectVar = gct.c;
                b();
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            m71Var = null;
        }
        if (m71Var != null) {
            va0 va0Var = m71Var.a;
            va0Var.f().debug("AndroidNetworkListener, onNetworkUnavailable.");
            va0Var.a.p = Boolean.TRUE;
        }
    }
}
