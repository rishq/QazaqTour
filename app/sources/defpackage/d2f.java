package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.location.LocationProvider;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d2f extends rbj implements v9j {
    public final ofy h;
    public final tuc i;
    public final to6 j;
    public final io6 k;
    public final LocationManager l;
    public final ConcurrentLinkedQueue m;
    public y1x n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2f(Context context, List list, xme xmeVar, ofy ofyVar, zez zezVar, tuc tucVar, mj6 mj6Var, io6 io6Var) {
        super(list, xmeVar, ofyVar, zezVar);
        xmeVar.getClass();
        ofyVar.getClass();
        mj6Var.getClass();
        io6Var.getClass();
        this.h = ofyVar;
        this.i = tucVar;
        this.j = mj6Var;
        this.k = io6Var;
        Object systemService = context.getSystemService("location");
        systemService.getClass();
        LocationManager locationManager = (LocationManager) systemService;
        this.l = locationManager;
        this.m = new ConcurrentLinkedQueue();
        List<String> allProviders = locationManager.getAllProviders();
        allProviders.getClass();
        List<String> list2 = allProviders;
        tfj.b(ofyVar.a(), "GpsBatchingLocationVendor", "Location providers available ".concat(CollectionsKt.b0(list2, null, null, null, null, 63)), null, 12);
        if (allProviders.contains("gps")) {
            return;
        }
        String strZ = s39.z("Gps_Requested_But_Unavailable");
        String strB0 = CollectionsKt.b0(list2, null, null, null, null, 63);
        HashMap map = new HashMap();
        String strK = fbu.k("providers", map, strB0, strZ);
        HashMap map2 = map.isEmpty() ? null : new HashMap(map);
        int i = Build.VERSION.SDK_INT;
        map2 = map2 == null ? new HashMap() : map2;
        map2.put(s39.z("api_level"), String.valueOf(i));
        uq50.e0(new s39(strK, map2));
    }

    @Override // defpackage.rbj
    public final Object c(pbj pbjVar, Continuation continuation) {
        y1x y1xVar = this.n;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        f();
        pbj pbjVar2 = pbj.OFF;
        if (pbjVar == pbjVar2) {
            tfj.b(this.h.a(), "GpsBatchingLocationVendor", "Removing listeners", null, 12);
            y9j.a(this.l, this);
            pbjVar2.getClass();
            this.g = pbjVar2;
            return Unit.a;
        }
        try {
            e();
            String strW = u84.w(this.l, pbjVar);
            if (strW != null) {
                LocationProvider provider = this.l.getProvider(strW);
                if (provider == null) {
                    return Unit.a;
                }
                tfj.b(this.h.a(), "GpsBatchingLocationVendor", "Provider info (" + strW + "): altitude: " + provider.supportsAltitude() + ",bearing: " + provider.supportsBearing() + ", speed: " + provider.supportsSpeed(), null, 12);
                g(strW, pbjVar);
                this.g = pbjVar;
                tfj tfjVarA = this.h.a();
                pbj pbjVar3 = this.g;
                StringBuilder sb = new StringBuilder("Location tracking status now ");
                sb.append(pbjVar3);
                tfj.b(tfjVarA, "GpsBatchingLocationVendor", sb.toString(), null, 12);
            }
        } catch (Exception e) {
            tfj.k(this.h.a(), "GpsBatchingLocationVendor", "Unable to register for location updates", e, null, null, 24);
        }
        return Unit.a;
    }

    @Override // defpackage.rbj
    public final void d() {
        y1x y1xVar = this.n;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        f();
        y9j.a(this.l, this);
        pbj pbjVar = pbj.OFF;
        pbjVar.getClass();
        this.g = pbjVar;
    }

    public final void e() {
        ofy ofyVar = this.h;
        if (((g9j) CollectionsKt.U(this.b)).b() == 0) {
            tfj.b(ofyVar.a(), "GpsBatchingLocationVendor", "No locations emitted.  Attempting to find initial location", null, 12);
            Location lastKnownLocation = this.l.getLastKnownLocation("passive");
            if (lastKnownLocation == null) {
                tfj.b(ofyVar.a(), "GpsBatchingLocationVendor", "No starter location available", null, 12);
                return;
            }
            if (lastKnownLocation.getTime() < System.currentTimeMillis() - CoreConstants.MILLIS_IN_ONE_HOUR) {
                lastKnownLocation.setAccuracy(1000.0f);
            }
            tfj.b(ofyVar.a(), "GpsBatchingLocationVendor", "Providing starter location: " + (System.currentTimeMillis() - lastKnownLocation.getTime()) + " old, " + lastKnownLocation.getAccuracy() + " accuracy", null, 12);
            if (this.g == pbj.HIGH_ACCURACY_DEFERRED) {
                this.m.offer(lastKnownLocation);
            } else {
                a(lastKnownLocation);
            }
        }
    }

    public final void f() {
        tfj.b(this.h.a(), "GpsBatchingLocationVendor", "drainGpsBuffer", null, 12);
        ArrayList arrayList = new ArrayList();
        ConcurrentLinkedQueue concurrentLinkedQueue = this.m;
        for (Location location = (Location) concurrentLinkedQueue.poll(); location != null; location = (Location) concurrentLinkedQueue.poll()) {
            arrayList.add(location);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a((Location) it.next());
        }
    }

    public final void g(String str, pbj pbjVar) {
        LocationManager locationManager = this.l;
        y9j.a(locationManager, this);
        dbj dbjVarA = this.i.A(pbjVar, this.f, qbj.GpsBatching);
        if (dbjVarA instanceof zaj) {
            Continuation continuation = null;
            tfj.b(this.h.a(), "GpsBatchingLocationVendor", "starting new gps batching on 15000ms", null, 12);
            y1x y1xVar = this.n;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            f();
            this.n = ln1.f0(this.j, this.k, null, new c2f((Object) this, continuation, (byte) 0), 2);
        }
        xaj xajVar = new xaj(dbjVarA.c());
        xajVar.b(dbjVarA.d().toCompatQuality());
        Long lB = dbjVarA.b();
        if (lB != null) {
            long jLongValue = lB.longValue();
            oo3.z(jLongValue, "minUpdateIntervalMillis");
            xajVar.c = jLongValue;
        }
        float fE = dbjVarA.e();
        xajVar.d = fE;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(Float.MAX_VALUE);
        if (fE < 0.0f) {
            k530.l(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", "minUpdateDistanceMeters", fValueOf, fValueOf2));
        } else if (fE > Float.MAX_VALUE) {
            k530.l(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", "minUpdateDistanceMeters", fValueOf, fValueOf2));
        } else {
            xajVar.d = fE;
            y9j.b(locationManager, str, xajVar.a(), this, Looper.getMainLooper());
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        location.getClass();
        obj objVar = pbj.Companion;
        pbj pbjVar = this.g;
        objVar.getClass();
        Continuation continuation = null;
        if (!(obj.a(pbjVar) ? Intrinsics.f(location.getProvider(), "gps") : true)) {
            tfj.b(this.h.a(), "GpsBatchingLocationVendor", "LocFixFiltered: " + location, null, 12);
            return;
        }
        if (this.g == pbj.HIGH_ACCURACY_DEFERRED) {
            this.m.offer(location);
        } else {
            a(location);
        }
        if (this.f) {
            return;
        }
        this.f = true;
        if (this.g == pbj.LOW_ACCURACY) {
            tfj.b(this.d.a(), "GpsBatchingLocationVendor", "Initial location available - rebuilding location request", null, 12);
            ln1.f0(this.j, null, null, new jn5((Object) this, continuation, (byte) 29), 3);
            Unit unit = Unit.a;
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        str.getClass();
        tfj.b(this.h.a(), "GpsBatchingLocationVendor", d6e.B("Provider ", str, " status is now disabled"), null, 12);
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        str.getClass();
        tfj.b(this.h.a(), "GpsBatchingLocationVendor", d6e.B("Provider ", str, " status is now enabled"), null, 12);
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        str.getClass();
        tfj tfjVarA = this.h.a();
        StringBuilder sbS = u.s(i, "Provider ", str, " status is now ", ".  ");
        sbS.append(bundle);
        tfj.b(tfjVarA, "GpsBatchingLocationVendor", sbS.toString(), null, 12);
    }
}
