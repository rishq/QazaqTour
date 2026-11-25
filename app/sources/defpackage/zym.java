package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class zym {
    public static final String a = tgj.f("NetworkStateTracker");

    public static final uym a(ConnectivityManager connectivityManager) {
        boolean zB;
        connectivityManager.getClass();
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            NetworkCapabilities networkCapabilitiesA = iwm.a(connectivityManager, jwm.a(connectivityManager));
            zB = networkCapabilitiesA != null ? iwm.b(networkCapabilitiesA, 16) : false;
        } catch (SecurityException e) {
            tgj.d().c(a, "Unable to validate active network", e);
        }
        return new uym(z, zB, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
