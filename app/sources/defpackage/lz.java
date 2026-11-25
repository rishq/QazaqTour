package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lz extends ConnectivityManager.NetworkCallback {
    public boolean a;
    public final /* synthetic */ rz b;

    public lz(rz rzVar) {
        this.b = rzVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        boolean z;
        Object obj;
        String str;
        network.getClass();
        networkCapabilities.getClass();
        boolean zHasCapability = networkCapabilities.hasCapability(12);
        rz rzVar = this.b;
        if (rzVar.f) {
            z = !networkCapabilities.hasCapability(37) && networkCapabilities.hasTransport(10);
            lxm lxmVar = (lxm) rzVar.j.getValue();
            lxmVar.getClass();
            if (z != (lxmVar instanceof kxm)) {
                rzVar.g.y(z);
            }
        } else {
            z = false;
        }
        e6x e6xVar = rzVar.j;
        if (z) {
            obj = kxm.c;
        } else {
            obj = zHasCapability ? jxm.c : hxm.c;
        }
        e6xVar.l(obj);
        boolean zHasCapability2 = networkCapabilities.hasCapability(16);
        if (zHasCapability2 != this.a) {
            this.a = zHasCapability2;
            d03 d03Var = this.b.d;
            synchronized (d03Var.d) {
                d03Var.m = zHasCapability2;
                Unit unit = Unit.a;
            }
        }
        boolean zHasCapability3 = networkCapabilities.hasCapability(17);
        if (networkCapabilities.hasTransport(1)) {
            str = "wifi";
        } else if (networkCapabilities.hasTransport(0)) {
            str = "cellular";
        } else {
            str = (rzVar.f && networkCapabilities.hasTransport(10)) ? "satellite" : "other";
        }
        tfj tfjVar = rzVar.e;
        StringBuilder sbE = phd.e("onCapabilitiesChanged: internet=", zHasCapability, " | validated=", zHasCapability2, " | portal=");
        cy3.r(" | satellite=", " | transport=", sbE, zHasCapability3, z);
        sbE.append(str);
        tfj.b(tfjVar, "AllBandwidthsOfflineController", sbE.toString(), null, 12);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        rz rzVar = this.b;
        lxm lxmVar = (lxm) rzVar.j.getValue();
        lxmVar.getClass();
        boolean z = lxmVar instanceof kxm;
        rzVar.j.l(hxm.c);
        if (this.a) {
            this.a = false;
            d03 d03Var = this.b.d;
            synchronized (d03Var.d) {
                d03Var.m = false;
                Unit unit = Unit.a;
            }
        }
        tfj.b(rzVar.e, "AllBandwidthsOfflineController", "onLost: " + network + " - user offline", null, 12);
        if (z) {
            rzVar.g.y(false);
        }
    }
}
