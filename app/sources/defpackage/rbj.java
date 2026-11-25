package defpackage;

import android.location.Location;
import android.os.SystemClock;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rbj {
    public final List b;
    public final xme c;
    public final ofy d;
    public final zez e;
    public boolean f;
    public volatile pbj g;

    public rbj(List list, xme xmeVar, ofy ofyVar, zez zezVar) {
        xmeVar.getClass();
        ofyVar.getClass();
        this.b = list;
        this.c = xmeVar;
        this.d = ofyVar;
        this.e = zezVar;
        this.g = pbj.OFF;
    }

    public final void a(Location location) {
        int i;
        xty xtyVar;
        location.getClass();
        zez zezVar = this.e;
        g4y g4yVar = (g4y) zezVar.f;
        Location location2 = (Location) zezVar.g;
        if (zezVar.c <= 0 && location2 != null && location2.getLatitude() == location.getLatitude() && location2.getLongitude() == location.getLongitude()) {
            ((duy) g4yVar).getClass();
            zezVar.d = new xty(aij.D(SystemClock.elapsedRealtime()));
        }
        int i2 = zezVar.c;
        Location location3 = (Location) zezVar.g;
        if (location3 != null && location.getLatitude() == location3.getLatitude() && location.getLongitude() == location3.getLongitude()) {
            i = zezVar.c + 1;
            zezVar.c = i;
        } else {
            i = 0;
            zezVar.c = 0;
        }
        if (i2 >= 60 && i < 60) {
            xty xtyVar2 = (xty) zezVar.d;
            if (xtyVar2 != null) {
                long j = xtyVar2.a;
                ((duy) g4yVar).getClass();
                xtyVar = new xty(wu9.m(aij.D(SystemClock.elapsedRealtime()), j));
            } else {
                xtyVar = null;
            }
            tfj.h(((ofy) zezVar.e).a(), "DetectConsecutiveLocationUseCase", "Location_Provider_Duplicate_Consecutive_Points", null, sjk.e(new Pair("total_duplicate_locations", String.valueOf(i2)), new Pair("time_to_recovery_seconds", String.valueOf(xtyVar != null ? wu9.f(xtyVar.a) / 1000 : -1L))), luv.b(pfj.a), 4);
        }
        zezVar.g = location;
        if (location.getLongitude() == 0.0d && location.getLatitude() == 0.0d) {
            r01.d("NullIsland", sjk.e(new Pair("NullIslandLocation", "0,0"), new Pair("NullIslandProviderState", this.g.name())));
        }
        xme xmeVar = this.c;
        pbj pbjVar = this.g;
        v93 v93Var = (v93) xmeVar.b;
        pbjVar.getClass();
        if (pbjVar != pbj.LOW_ACCURACY) {
            for (j9j j9jVar : (List) xmeVar.d) {
                if (!j9jVar.a(location)) {
                    Object objS = ((v93) xmeVar.b).s();
                    objS.getClass();
                    v93Var.g(j9jVar.b((k9j) objS));
                    if (j9jVar instanceof i9j) {
                        tfj.c(this.d.a(), "LocationVendor", "Skipping emission of location " + location, null, 12);
                        return;
                    }
                }
            }
            Object objS2 = ((v93) xmeVar.b).s();
            objS2.getClass();
            k9j k9jVar = (k9j) objS2;
            v93Var.g(k9j.a(k9jVar, k9jVar.a + 1, 0L, 0L, 0L, 14));
        }
        for (g9j g9jVar : this.b) {
            try {
                tfj.c(this.d.a(), "LocationVendor", "Location passed filters, posting to emitters", null, 12);
                g9jVar.onLocationChanged(location);
            } catch (Exception e) {
                tfj.k(this.d.a(), "LocationVendor", "Error emitting location to " + g9jVar, e, null, null, 24);
            }
        }
    }

    public String b() {
        return "GpsBatchingLocationVendor";
    }

    public abstract Object c(pbj pbjVar, Continuation continuation);

    public abstract void d();
}
