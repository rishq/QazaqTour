package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.location.LocationProvider;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import ch.qos.logback.core.CoreConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i2f extends rbj implements v9j {
    public final ofy h;
    public final LocationManager i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2f(Context context, List list, xme xmeVar, ofy ofyVar, zez zezVar) {
        super(list, xmeVar, ofyVar, zezVar);
        xmeVar.getClass();
        ofyVar.getClass();
        this.h = ofyVar;
        Object systemService = context.getSystemService("location");
        systemService.getClass();
        LocationManager locationManager = (LocationManager) systemService;
        this.i = locationManager;
        List<String> allProviders = locationManager.getAllProviders();
        allProviders.getClass();
        List<String> list2 = allProviders;
        tfj.b(ofyVar.a(), "GpsOnlyLocationVendor", "Location providers available ".concat(CollectionsKt.b0(list2, null, null, null, null, 63)), null, 12);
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
    public final String b() {
        return "GpsOnlyLocationVendor";
    }

    @Override // defpackage.rbj
    public final Object c(pbj pbjVar, Continuation continuation) {
        f(pbjVar);
        return Unit.a;
    }

    @Override // defpackage.rbj
    public final void d() {
        f(pbj.OFF);
    }

    public final void e() {
        if (((g9j) CollectionsKt.U(this.b)).b() == 0) {
            ofy ofyVar = this.h;
            tfj.b(ofyVar.a(), "GpsOnlyLocationVendor", "No locations emitted.  Attempting to find initial location", null, 12);
            Location lastKnownLocation = this.i.getLastKnownLocation("passive");
            if (lastKnownLocation == null) {
                tfj.b(ofyVar.a(), "GpsOnlyLocationVendor", "No starter location available", null, 12);
                return;
            }
            if (lastKnownLocation.getTime() < System.currentTimeMillis() - CoreConstants.MILLIS_IN_ONE_HOUR) {
                lastKnownLocation.setAccuracy(1000.0f);
            }
            tfj.b(ofyVar.a(), "GpsOnlyLocationVendor", "Providing starter location: " + (System.currentTimeMillis() - lastKnownLocation.getTime()) + " old, " + lastKnownLocation.getAccuracy() + " accuracy", null, 12);
            a(lastKnownLocation);
        }
    }

    public final void f(pbj pbjVar) {
        LocationProvider provider;
        if (pbjVar == pbj.OFF) {
            tfj.b(this.h.a(), "GpsOnlyLocationVendor", "Removing listeners", null, 12);
            y9j.a(this.i, this);
            return;
        }
        try {
            e();
            String strB = dl5.B(this.i, pbjVar);
            if (strB != null && (provider = this.i.getProvider(strB)) != null) {
                tfj.b(this.h.a(), "GpsOnlyLocationVendor", "Provider info (" + strB + "): altitude: " + provider.supportsAltitude() + ",bearing: " + provider.supportsBearing() + ", speed: " + provider.supportsSpeed(), null, 12);
                y9j.a(this.i, this);
                LocationManager locationManager = this.i;
                xaj xajVar = new xaj(0L);
                xajVar.b(100);
                oo3.z(1L, "minUpdateIntervalMillis");
                xajVar.c = 1L;
                y9j.b(locationManager, strB, xajVar.a(), this, Looper.getMainLooper());
                pbjVar.getClass();
                this.g = pbjVar;
                tfj.b(this.h.a(), "GpsOnlyLocationVendor", "Location tracking status now " + this.g, null, 12);
            }
        } catch (Exception e) {
            tfj.k(this.h.a(), "GpsOnlyLocationVendor", "Unable to register for location updates", e, null, null, 24);
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        location.getClass();
        obj objVar = pbj.Companion;
        pbj pbjVar = this.g;
        objVar.getClass();
        if (obj.a(pbjVar) ? Intrinsics.f(location.getProvider(), "gps") : true) {
            a(location);
            return;
        }
        tfj.b(this.h.a(), "GpsOnlyLocationVendor", "LocFixFiltered: " + location, null, 12);
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        str.getClass();
        tfj.b(this.h.a(), "GpsOnlyLocationVendor", d6e.B("Provider ", str, " status is now disabled"), null, 12);
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        str.getClass();
        tfj.b(this.h.a(), "GpsOnlyLocationVendor", d6e.B("Provider ", str, " status is now enabled"), null, 12);
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        str.getClass();
        tfj tfjVarA = this.h.a();
        StringBuilder sbS = u.s(i, "Provider ", str, " status is now ", ".  ");
        sbS.append(bundle);
        tfj.b(tfjVarA, "GpsOnlyLocationVendor", sbS.toString(), null, 12);
    }
}
