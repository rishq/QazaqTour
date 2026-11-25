package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xym extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xym(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.a) {
            case 1:
                ((c9j) this.b).r(network, true);
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 0:
                network.getClass();
                networkCapabilities.getClass();
                tgj.d().a(zym.a, "Network capabilities changed: " + networkCapabilities);
                yym yymVar = (yym) this.b;
                yymVar.b(zym.a(yymVar.f));
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                network.getClass();
                tgj.d().a(zym.a, "Network connection lost");
                yym yymVar = (yym) obj;
                yymVar.b(zym.a(yymVar.f));
                break;
            default:
                ((c9j) obj).r(network, false);
                break;
        }
    }
}
