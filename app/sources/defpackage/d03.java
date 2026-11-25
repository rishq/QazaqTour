package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d03 {
    public final ConnectivityManager a;
    public final ofy b;
    public final ijc c;
    public final Object d;
    public final v2y e;
    public final e6x f;
    public final g1s g;
    public final e6x h;
    public double i;
    public int j;
    public int k;
    public final x42 l;
    public boolean m;
    public int n;

    public d03(ConnectivityManager connectivityManager, ofy ofyVar, ijc ijcVar) {
        connectivityManager.getClass();
        ofyVar.getClass();
        this.a = connectivityManager;
        this.b = ofyVar;
        this.c = ijcVar;
        this.d = new Object();
        this.e = myh.b(new u8(this, (byte) 24));
        e6x e6xVarO = al6.O(g03.a);
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
        this.h = al6.O(new yz2(null, 0, 0, 0, y9a.b));
        this.i = Double.NaN;
        this.l = new x42();
        e();
    }

    public final void a(nxm nxmVar) {
        nxmVar.getClass();
        synchronized (this.d) {
            if (nxmVar != nxm.HostName || this.m) {
                tfj.i(this.b.a(), "BandwidthMonitor", "Adding bandwidth HTTP failure", null, 12);
                this.k++;
                f();
                Unit unit = Unit.a;
                return;
            }
            this.n++;
            tfj.i(this.b.a(), "BandwidthMonitor", "Ignoring host name failure during network link warmup", null, 12);
            double d = this.i;
            g(Double.isNaN(d) ? null : Double.valueOf(d));
        }
    }

    public final void b(double d, String str) {
        if (!Double.isNaN(this.i)) {
            int i = this.j;
            int iB = d().b();
            ofy ofyVar = this.b;
            if (i > iB) {
                double d2 = this.i;
                double dI = 1.0d - d().i();
                double dExp = Math.exp((Math.log(d) * d().i()) + (Math.log(d2) * dI));
                tfj.i(ofyVar.a(), "BandwidthMonitor", "Added " + d + " kbps from " + str + "\nNew bandwidth average kbps: " + dExp, null, 12);
                d = dExp;
            } else {
                double dI2 = 1.0d - d().i();
                double d3 = this.j;
                double d4 = (dI2 * d3) / (d3 + 1.0d);
                d = Math.exp((Math.log(d) * (1.0d - d4)) + (Math.log(this.i) * d4));
                tfj.i(ofyVar.a(), "BandwidthMonitor", "Warmup bandwidth average kbps: " + d, null, 12);
            }
        }
        this.i = d;
        this.j++;
    }

    public final void c() {
        synchronized (this.d) {
            h();
            e6x e6xVar = this.f;
            g03 g03Var = g03.a;
            e6xVar.getClass();
            e6xVar.m(null, g03Var);
            double d = this.i;
            Double dValueOf = Double.valueOf(d);
            if (Double.isNaN(d)) {
                dValueOf = null;
            }
            g(dValueOf);
            tfj.i(this.b.a(), "BandwidthMonitor", "Bandwidth force-reset to Normal", null, 12);
            Unit unit = Unit.a;
        }
    }

    public final rz2 d() {
        return (rz2) this.e.getValue();
    }

    public final void e() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = this.a;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        Double dValueOf = null;
        if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
            int linkDownstreamBandwidthKbps = networkCapabilities.getLinkDownstreamBandwidthKbps();
            Integer numValueOf = Integer.valueOf(linkDownstreamBandwidthKbps);
            if (linkDownstreamBandwidthKbps <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                dValueOf = Double.valueOf(numValueOf.intValue());
            }
        }
        if (dValueOf != null) {
            double dDoubleValue = dValueOf.doubleValue();
            if (dDoubleValue < d().f()) {
                return;
            }
            this.i = dDoubleValue;
            this.j = 1;
        }
    }

    public final void f() {
        e6x e6xVar;
        Object value;
        Object obj;
        g(Double.valueOf(this.i));
        if (this.k >= d().d() || this.j >= d().a()) {
            double d = this.i;
            do {
                e6xVar = this.f;
                value = e6xVar.getValue();
                obj = (h03) value;
                int i = this.k;
                int iD = d().d();
                Object obj2 = e03.a;
                ofy ofyVar = this.b;
                if (i >= iD) {
                    tfj.i(ofyVar.a(), "BandwidthMonitor", "Bandwidth dropped to Low due to failures", null, 12);
                    h();
                } else if (this.j < d().a()) {
                    tfj.i(ofyVar.a(), "BandwidthMonitor", "Not enough samples yet", null, 12);
                } else {
                    boolean z = obj instanceof e03;
                    if (z || d >= d().c()) {
                        boolean z2 = obj instanceof g03;
                        obj2 = f03.a;
                        if (z2 && d < d().j()) {
                            tfj.i(ofyVar.a(), "BandwidthMonitor", "Bandwidth dropped to Moderate", null, 12);
                        } else if (z && d > d().e()) {
                            tfj.i(ofyVar.a(), "BandwidthMonitor", "Bandwidth climbed to Moderate", null, 12);
                            this.k = 0;
                        } else if (!z2 && d > d().g()) {
                            tfj.i(ofyVar.a(), "BandwidthMonitor", "Bandwidth climbed to Normal", null, 12);
                            this.k = 0;
                            obj = g03.a;
                        }
                    } else {
                        tfj.i(ofyVar.a(), "BandwidthMonitor", "Bandwidth dropped to Low", null, 12);
                    }
                }
                obj = obj2;
            } while (!e6xVar.k(value, obj));
        }
    }

    public final void g(Double d) {
        yz2 yz2Var = new yz2(d, this.j, this.k, this.n, CollectionsKt.M0(this.l));
        e6x e6xVar = this.h;
        e6xVar.getClass();
        e6xVar.m(null, yz2Var);
    }

    public final void h() {
        synchronized (this.d) {
            this.i = Double.NaN;
            this.j = 0;
            this.k = 0;
            this.n = 0;
            this.l.clear();
            e();
            Unit unit = Unit.a;
        }
    }
}
