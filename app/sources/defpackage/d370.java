package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class d370 extends dn30 implements w370 {
    public static final /* synthetic */ int c = 0;

    @Override // defpackage.dn30
    public final boolean d2(int i, Parcel parcel) {
        if (i == 1) {
            LocationResult locationResult = (LocationResult) rq40.a(parcel, LocationResult.CREATOR);
            rq40.c(parcel);
            ((ic50) this).n3(locationResult);
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            ((ic50) this).d();
            return true;
        }
        LocationAvailability locationAvailability = (LocationAvailability) rq40.a(parcel, LocationAvailability.CREATOR);
        rq40.c(parcel);
        ((ic50) this).E3(locationAvailability);
        return true;
    }
}
