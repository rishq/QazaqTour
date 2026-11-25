package defpackage;

import android.content.Context;
import android.location.Location;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q5e extends rbj implements Comparator {
    public final qvu h;
    public final ofy i;
    public final Object j;
    public long k;
    public vnh l;
    public final ArrayList m;
    public final Context n;
    public final ofy o;
    public final y4d p;
    public final tuc q;
    public final lj4 r;
    public final String s;
    public final v2y t;
    public final v2y u;
    public final v2y v;
    public final p5e w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v8, types: [p5e] */
    public q5e(Context context, List list, xme xmeVar, qvu qvuVar, ofy ofyVar, y4d y4dVar, tuc tucVar, lj4 lj4Var, zez zezVar) {
        super(list, xmeVar, ofyVar, zezVar);
        xmeVar.getClass();
        qvuVar.getClass();
        ofyVar.getClass();
        y4dVar.getClass();
        xmeVar.getClass();
        qvuVar.getClass();
        ofyVar.getClass();
        this.h = qvuVar;
        this.i = ofyVar;
        this.j = new Object();
        this.m = new ArrayList();
        this.n = context;
        this.o = ofyVar;
        this.p = y4dVar;
        this.q = tucVar;
        this.r = lj4Var;
        this.s = "FusedLocationVendor";
        this.t = myh.b(new bwc((byte) 16));
        final byte b = 0;
        this.u = myh.b(new Function0(this) { // from class: o5e
            public final /* synthetic */ q5e c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                q5e q5eVar = this.c;
                switch (b2) {
                    case 0:
                        Context context2 = q5eVar.n;
                        int i = LocationServices.a;
                        return new lu40(context2);
                    default:
                        Context context3 = q5eVar.n;
                        int i2 = LocationServices.a;
                        return new z350(context3, null, lu40.b, oh1.a0, j1f.c);
                }
            }
        });
        final byte b2 = 1;
        this.v = myh.b(new Function0(this) { // from class: o5e
            public final /* synthetic */ q5e c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                q5e q5eVar = this.c;
                switch (b3) {
                    case 0:
                        Context context2 = q5eVar.n;
                        int i = LocationServices.a;
                        return new lu40(context2);
                    default:
                        Context context3 = q5eVar.n;
                        int i2 = LocationServices.a;
                        return new z350(context3, null, lu40.b, oh1.a0, j1f.c);
                }
            }
        });
        this.w = new u9j() { // from class: p5e
            @Override // defpackage.u9j
            public final void onLocationChanged(Location location) {
                final q5e q5eVar = this.a;
                location.getClass();
                y4d y4dVar2 = q5eVar.p;
                final byte b3 = 1;
                if (!y4dVar2.c) {
                    y4dVar2.c = true;
                    y4dVar2.a.c(ykb.FirstGpsLocationReport);
                }
                if (q5eVar.l != null) {
                    synchronized (q5eVar.j) {
                        try {
                            vnh vnhVar = q5eVar.l;
                            if (vnhVar != null) {
                                jj9.dispose(vnhVar);
                                q5eVar.l = null;
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                synchronized (q5eVar.j) {
                    tfj.c(q5eVar.i.a(), "BatchingLocationVendor", Thread.currentThread().getId() + " - Adding location to list of " + q5eVar.m.size() + " items", null, 12);
                    q5eVar.m.add(location);
                }
                final byte b4 = 0;
                q5eVar.l = cn1.k0(qgn.G(100L, TimeUnit.MILLISECONDS).E(q5eVar.h).w(tvu.a), new Function1() { // from class: e93
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b5 = b4;
                        q5e q5eVar2 = q5eVar;
                        switch (b5) {
                            case 0:
                                Throwable th2 = (Throwable) obj;
                                th2.getClass();
                                tfj.k(q5eVar2.i.a(), "BatchingLocationVendor", "Error emitting locations", th2, null, null, 24);
                                return Unit.a;
                            default:
                                synchronized (q5eVar2.j) {
                                    q5eVar2.f();
                                }
                                return Unit.a;
                        }
                    }
                }, null, new Function1() { // from class: e93
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b5 = b3;
                        q5e q5eVar2 = q5eVar;
                        switch (b5) {
                            case 0:
                                Throwable th2 = (Throwable) obj;
                                th2.getClass();
                                tfj.k(q5eVar2.i.a(), "BatchingLocationVendor", "Error emitting locations", th2, null, null, 24);
                                return Unit.a;
                            default:
                                synchronized (q5eVar2.j) {
                                    q5eVar2.f();
                                }
                                return Unit.a;
                        }
                    }
                }, 2);
                if (q5eVar.f) {
                    return;
                }
                q5eVar.f = true;
                if (q5eVar.g == pbj.LOW_ACCURACY) {
                    tfj.b(q5eVar.d.a(), "FusedLocationVendor", "Initial location available - rebuilding location request", null, 12);
                    q5eVar.h(q5eVar.g, null);
                    Unit unit2 = Unit.a;
                }
            }
        };
    }

    @Override // defpackage.rbj
    public final String b() {
        return this.s;
    }

    @Override // defpackage.rbj
    public final Object c(pbj pbjVar, Continuation continuation) throws Throwable {
        bgu bguVar = new bgu(ozg.b(continuation));
        h(pbjVar, bguVar);
        Object objA = bguVar.a();
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Location location = (Location) obj;
        Location location2 = (Location) obj2;
        return (location != null ? location.getElapsedRealtimeNanos() : 0L) < (location2 != null ? location2.getElapsedRealtimeNanos() : 0L) ? -1 : 1;
    }

    @Override // defpackage.rbj
    public final void d() {
        ofy ofyVar = this.o;
        tfj.b(ofyVar.a(), "FusedLocationVendor", "shutdown", null, 12);
        tfj.b(ofyVar.a(), "FusedLocationVendor", "flush", null, 12);
        g().flushLocations().addOnCompleteListener(new n5e(this, (byte) 0));
        e();
        tfj.b(this.o.a(), "FusedLocationVendor", "unregisterListener", null, 12);
        g().removeLocationUpdates(this.w);
        pbj pbjVar = pbj.OFF;
        pbjVar.getClass();
        this.g = pbjVar;
        tfj.b(this.o.a(), "FusedLocationVendor", "unregisterListener", null, 12);
        g().removeLocationUpdates(this.w);
    }

    public final void e() {
        synchronized (this.j) {
            try {
                vnh vnhVar = this.l;
                if (vnhVar != null) {
                    jj9.dispose(vnhVar);
                }
                this.l = null;
                tfj.c(this.i.a(), "BatchingLocationVendor", "Draining locations before switching modes", null, 12);
                f();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.m;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        ofy ofyVar = this.i;
        tfj.c(ofyVar.a(), "BatchingLocationVendor", Thread.currentThread().getId() + " - Cleared buffered locations", null, 12);
        nz4.u(this, arrayList2);
        tfj.c(ofyVar.a(), "BatchingLocationVendor", Thread.currentThread().getId() + " - Emitting " + arrayList2.size() + " locations from a batch", null, 12);
        Iterator it = arrayList2.iterator();
        it.getClass();
        while (it.hasNext()) {
            Location location = (Location) it.next();
            if (location.getElapsedRealtimeNanos() < this.k) {
                tfj.h(ofyVar.a(), "BatchingLocationVendor", Thread.currentThread().getId() + " - Location going back in time, even after sorting: " + this.k + " vs " + location.getElapsedRealtimeNanos(), null, null, null, 28);
            } else {
                this.k = location.getElapsedRealtimeNanos();
                a(location);
            }
        }
    }

    public final FusedLocationProviderClient g() {
        Object value = this.u.getValue();
        value.getClass();
        return (FusedLocationProviderClient) value;
    }

    public final void h(pbj pbjVar, bgu bguVar) {
        List list = this.b;
        ofy ofyVar = this.o;
        Object fctVar = null;
        byte b = 12;
        tfj.b(ofyVar.a(), "FusedLocationVendor", "setLocationStatus - " + pbjVar, null, 12);
        try {
            ect ectVar = gct.c;
            pbj pbjVar2 = pbj.OFF;
            byte b2 = 1;
            if (pbjVar != pbjVar2) {
                y4d y4dVar = this.p;
                if (!y4dVar.b) {
                    y4dVar.b = true;
                    y4dVar.a.f(ykb.FirstGpsLocationReport);
                }
            }
            if (pbjVar == pbjVar2) {
                tfj.b(ofyVar.a(), "FusedLocationVendor", "Removing listeners", null, 12);
                e();
                tfj.b(this.o.a(), "FusedLocationVendor", "unregisterListener", null, 12);
                g().removeLocationUpdates(this.w);
                pbjVar2.getClass();
                this.g = pbjVar2;
                if (bguVar != null) {
                    fctVar = Unit.a;
                    bguVar.resumeWith(fctVar);
                }
            } else {
                if (((g9j) CollectionsKt.U(list)).b() == 0) {
                    tfj.b(ofyVar.a(), "FusedLocationVendor", "No locations emitted.  Attempting to find initial location", null, 12);
                    g().getLastLocation().addOnCompleteListener(new n5e(this, b2));
                }
                pbjVar.getClass();
                this.g = pbjVar;
                fctVar = g().flushLocations().addOnCompleteListener(new v90(this, pbjVar, bguVar, b));
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.k(ofyVar.a(), "FusedLocationVendor", "Unable to register for location updates", thB, null, null, 24);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((g9j) it.next()).a(thB.toString());
            }
            if (bguVar != null) {
                ect ectVar3 = gct.c;
                bguVar.resumeWith(new fct(thB));
            }
        }
    }
}
