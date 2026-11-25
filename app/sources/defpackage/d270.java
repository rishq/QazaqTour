package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.location.zzed;
import com.google.android.gms.internal.location.zzeh;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d270 extends gq30 {
    public d270(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 1);
    }

    public final void E3(LocationSettingsRequest locationSettingsRequest, v450 v450Var) {
        Parcel parcelE1 = E1();
        rq40.b(parcelE1, locationSettingsRequest);
        parcelE1.writeStrongBinder(v450Var);
        parcelE1.writeString(null);
        n3(63, parcelE1);
    }

    public final void a4(zzeh zzehVar) {
        Parcel parcelE1 = E1();
        rq40.b(parcelE1, zzehVar);
        n3(59, parcelE1);
    }

    public final void b4(zzed zzedVar, LocationRequest locationRequest, u650 u650Var) {
        Parcel parcelE1 = E1();
        rq40.b(parcelE1, zzedVar);
        rq40.b(parcelE1, locationRequest);
        parcelE1.writeStrongBinder(u650Var);
        n3(88, parcelE1);
    }
}
