package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vgw extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vgw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ta20.M().post(new m62(this, true, (byte) 2));
                break;
            case 1:
            default:
                super.onAvailable(network);
                break;
            case 2:
                ((lp40) obj).o.set(true);
                break;
            case 3:
                ((rt50) obj).f(true);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 1:
                synchronized (z340.class) {
                    ((z340) this.b).c = networkCapabilities;
                    break;
                }
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.a) {
            case 0:
                ta20.M().post(new m62(this, false, (byte) 2));
                return;
            case 1:
                synchronized (z340.class) {
                    ((z340) this.b).c = null;
                    break;
                }
                return;
            case 2:
                ((lp40) this.b).o.set(false);
                return;
            default:
                ((rt50) this.b).f(false);
                return;
        }
    }
}
