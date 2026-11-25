package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.location.zzed;
import com.google.android.gms.internal.location.zzef;
import com.google.android.gms.internal.location.zzeh;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.zzac;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zg50 extends e1f {
    public final obw a;
    public final obw b;
    public final obw c;

    public zg50(Context context, Looper looper, jq4 jq4Var, l06 l06Var, s4o s4oVar) {
        super(context, looper, 23, jq4Var, l06Var, s4oVar);
        this.a = new obw(0);
        this.b = new obw(0);
        this.c = new obw(0);
    }

    public final boolean b(Feature feature) {
        Feature feature2;
        Feature[] availableFeatures = getAvailableFeatures();
        if (availableFeatures != null) {
            int i = 0;
            while (true) {
                if (i >= availableFeatures.length) {
                    feature2 = null;
                    break;
                }
                feature2 = availableFeatures[i];
                if (feature.b.equals(feature2.b)) {
                    break;
                }
                i++;
            }
            if (feature2 != null && feature2.Z() >= feature.Z()) {
                return true;
            }
        }
        return false;
    }

    public final void c(zzac zzacVar, hey heyVar) {
        if (b(ov60.f)) {
            d270 d270Var = (d270) getService();
            zzed zzedVar = new zzed(5, null, new v450(heyVar, (byte) 2), null, null);
            Parcel parcelE1 = d270Var.E1();
            rq40.b(parcelE1, zzacVar);
            rq40.b(parcelE1, zzedVar);
            d270Var.n3(91, parcelE1);
            return;
        }
        d270 d270Var2 = (d270) getService();
        String packageName = getContext().getPackageName();
        Parcel parcelE2 = d270Var2.E1();
        parcelE2.writeString(packageName);
        Parcel parcelC2 = d270Var2.C2(34, parcelE2);
        LocationAvailability locationAvailability = (LocationAvailability) rq40.a(parcelC2, LocationAvailability.CREATOR);
        parcelC2.recycle();
        heyVar.b(locationAvailability);
    }

    @Override // defpackage.m33
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof d270 ? (d270) iInterfaceQueryLocalInterface : new d270(iBinder);
    }

    public final void d(LastLocationRequest lastLocationRequest, hey heyVar) {
        if (b(ov60.f)) {
            d270 d270Var = (d270) getService();
            zzed zzedVar = new zzed(4, null, new v450(heyVar, (byte) 1), null, null);
            Parcel parcelE1 = d270Var.E1();
            rq40.b(parcelE1, lastLocationRequest);
            rq40.b(parcelE1, zzedVar);
            d270Var.n3(90, parcelE1);
            return;
        }
        if (!b(ov60.c)) {
            d270 d270Var2 = (d270) getService();
            Parcel parcelC2 = d270Var2.C2(7, d270Var2.E1());
            Location location = (Location) rq40.a(parcelC2, Location.CREATOR);
            parcelC2.recycle();
            heyVar.b(location);
            return;
        }
        d270 d270Var3 = (d270) getService();
        v450 v450Var = new v450(heyVar, (byte) 1);
        Parcel parcelE2 = d270Var3.E1();
        rq40.b(parcelE2, lastLocationRequest);
        parcelE2.writeStrongBinder(v450Var);
        d270Var3.n3(82, parcelE2);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public final void e(CurrentLocationRequest currentLocationRequest, h74 h74Var, hey heyVar) {
        int i;
        boolean z = false;
        Object j370Var = null;
        if (b(ov60.f)) {
            d270 d270Var = (d270) getService();
            zzed zzedVar = new zzed(4, null, new v450(heyVar, (byte) 1), null, null);
            Parcel parcelE1 = d270Var.E1();
            rq40.b(parcelE1, currentLocationRequest);
            rq40.b(parcelE1, zzedVar);
            Parcel parcelC2 = d270Var.C2(92, parcelE1);
            IBinder strongBinder = parcelC2.readStrongBinder();
            int i2 = h6g.c;
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
                j370Var = iInterfaceQueryLocalInterface instanceof i6g ? (i6g) iInterfaceQueryLocalInterface : new j370(strongBinder, "com.google.android.gms.common.internal.ICancelToken", (byte) 0);
            }
            parcelC2.recycle();
            if (h74Var != null) {
                h74Var.a(new yg20(j370Var, (byte) 15));
                return;
            }
            return;
        }
        if (b(ov60.b)) {
            d270 d270Var2 = (d270) getService();
            v450 v450Var = new v450(heyVar, (byte) 1);
            Parcel parcelE2 = d270Var2.E1();
            rq40.b(parcelE2, currentLocationRequest);
            parcelE2.writeStrongBinder(v450Var);
            Parcel parcelC3 = d270Var2.C2(87, parcelE2);
            IBinder strongBinder2 = parcelC3.readStrongBinder();
            int i3 = h6g.c;
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
                j370Var = iInterfaceQueryLocalInterface2 instanceof i6g ? (i6g) iInterfaceQueryLocalInterface2 : new j370(strongBinder2, "com.google.android.gms.common.internal.ICancelToken", (byte) 0);
            }
            parcelC3.recycle();
            if (h74Var != null) {
                h74Var.a(new sk40(j370Var));
                return;
            }
            return;
        }
        tpi tpiVarR = o41.r(new r550(this, heyVar), "GetCurrentLocation", ro50.zza);
        rpi rpiVar = tpiVarR.b;
        Objects.requireNonNull(rpiVar);
        f000 f000Var = new f000(this, tpiVarR, heyVar);
        hey heyVar2 = new hey();
        vaj vajVar = new vaj(currentLocationRequest.d, 0L);
        vajVar.d(0L);
        long j = currentLocationRequest.e;
        cn1.o("durationMillis must be greater than 0", j > 0);
        vajVar.e = j;
        vajVar.b(currentLocationRequest.c);
        vajVar.c(currentLocationRequest.b);
        vajVar.l = currentLocationRequest.f;
        int i4 = currentLocationRequest.g;
        if (i4 != 0 && i4 != 1) {
            i = 2;
            if (i4 == 2) {
                z = true;
            }
            cn1.q(z, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i));
            vajVar.k = i4;
            vajVar.h = true;
            vajVar.m = currentLocationRequest.h;
            g(f000Var, vajVar.a(), heyVar2);
            heyVar2.a.addOnCompleteListener(new vc50(heyVar));
            if (h74Var != null) {
                h74Var.a(new ne20(this, rpiVar, (byte) 18));
            }
        }
        z = true;
        i = i4;
        cn1.q(z, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i));
        vajVar.k = i4;
        vajVar.h = true;
        vajVar.m = currentLocationRequest.h;
        g(f000Var, vajVar.a(), heyVar2);
        heyVar2.a.addOnCompleteListener(new vc50(heyVar));
        if (h74Var != null) {
            h74Var.a(new ne20(this, rpiVar, (byte) 18));
        }
    }

    public final void f(ka50 ka50Var, LocationRequest locationRequest, hey heyVar) {
        ig50 ig50Var;
        tpi tpiVarMo405b = ka50Var.mo405b();
        rpi rpiVar = tpiVarMo405b.b;
        Objects.requireNonNull(rpiVar);
        boolean zB = b(ov60.f);
        obw obwVar = this.a;
        synchronized (obwVar) {
            try {
                ig50 ig50Var2 = (ig50) obwVar.get(rpiVar);
                if (ig50Var2 == null || zB) {
                    ig50 ig50Var3 = new ig50(ka50Var);
                    obwVar.put(rpiVar, ig50Var3);
                    ig50Var = ig50Var3;
                } else {
                    ig50Var2.d.j(tpiVarMo405b);
                    ig50Var = ig50Var2;
                    ig50Var2 = null;
                }
                if (zB) {
                    ((d270) getService()).b4(new zzed(1, ig50Var2 == null ? null : ig50Var2, ig50Var, null, rpiVar.a()), locationRequest, new u650(null, heyVar));
                } else {
                    ig50 ig50Var4 = ig50Var;
                    ((d270) getService()).a4(new zzeh(1, new zzef(locationRequest, null, false, false, false, false, Long.MAX_VALUE), ig50Var4, null, null, new w850(heyVar, ig50Var4), rpiVar.a()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(ka50 ka50Var, LocationRequest locationRequest, hey heyVar) {
        ic50 ic50Var;
        tpi tpiVarMo405b = ka50Var.mo405b();
        rpi rpiVar = tpiVarMo405b.b;
        Objects.requireNonNull(rpiVar);
        boolean zB = b(ov60.f);
        obw obwVar = this.b;
        synchronized (obwVar) {
            try {
                ic50 ic50Var2 = (ic50) obwVar.get(rpiVar);
                if (ic50Var2 == null || zB) {
                    ic50 ic50Var3 = new ic50(ka50Var);
                    obwVar.put(rpiVar, ic50Var3);
                    ic50Var = ic50Var3;
                } else {
                    ic50Var2.d.j(tpiVarMo405b);
                    ic50Var = ic50Var2;
                    ic50Var2 = null;
                }
                if (zB) {
                    ((d270) getService()).b4(new zzed(2, ic50Var2 == null ? null : ic50Var2, ic50Var, null, rpiVar.a()), locationRequest, new u650(null, heyVar));
                } else {
                    ic50 ic50Var4 = ic50Var;
                    ((d270) getService()).a4(new zzeh(1, new zzef(locationRequest, null, false, false, false, false, Long.MAX_VALUE), null, ic50Var4, null, new k450(heyVar, ic50Var4), rpiVar.a()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m33
    public final Feature[] getApiFeatures() {
        return ov60.g;
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    public final void h(PendingIntent pendingIntent, LocationRequest locationRequest, hey heyVar) {
        if (b(ov60.f)) {
            ((d270) getService()).b4(zzed.Z(pendingIntent), locationRequest, new u650(null, heyVar));
            return;
        }
        d270 d270Var = (d270) getService();
        zzef zzefVar = new zzef(locationRequest, null, false, false, false, false, Long.MAX_VALUE);
        w850 w850Var = new w850((Boolean) null, heyVar);
        int iHashCode = pendingIntent.hashCode();
        d270Var.a4(new zzeh(1, zzefVar, null, null, pendingIntent, w850Var, rr4.q(new StringBuilder(String.valueOf(iHashCode).length() + 14), "PendingIntent@", iHashCode)));
    }

    public final void i(rpi rpiVar, boolean z, hey heyVar) {
        obw obwVar = this.b;
        synchronized (obwVar) {
            try {
                ic50 ic50Var = (ic50) obwVar.remove(rpiVar);
                if (ic50Var == null) {
                    heyVar.b(Boolean.FALSE);
                    return;
                }
                ic50Var.d.mo405b().b = null;
                if (!z) {
                    heyVar.b(Boolean.TRUE);
                } else if (b(ov60.f)) {
                    d270 d270Var = (d270) getService();
                    Parcelable.Creator<zzed> creator = zzed.CREATOR;
                    int iIdentityHashCode = System.identityHashCode(ic50Var);
                    StringBuilder sb = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb.append("ILocationCallback@");
                    sb.append(iIdentityHashCode);
                    zzed zzedVar = new zzed(2, null, ic50Var, null, sb.toString());
                    u650 u650Var = new u650(Boolean.TRUE, heyVar);
                    Parcel parcelE1 = d270Var.E1();
                    rq40.b(parcelE1, zzedVar);
                    parcelE1.writeStrongBinder(u650Var);
                    d270Var.n3(89, parcelE1);
                } else {
                    ((d270) getService()).a4(new zzeh(2, null, null, ic50Var, null, new w850(Boolean.TRUE, heyVar), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m33
    public final void onConnectionSuspended(int i) {
        super.onConnectionSuspended(i);
        obw obwVar = this.a;
        synchronized (obwVar) {
            obwVar.clear();
        }
        obw obwVar2 = this.b;
        synchronized (obwVar2) {
            obwVar2.clear();
        }
        obw obwVar3 = this.c;
        synchronized (obwVar3) {
            obwVar3.clear();
        }
    }

    @Override // defpackage.m33
    public final boolean usesClientTelemetry() {
        return true;
    }
}
