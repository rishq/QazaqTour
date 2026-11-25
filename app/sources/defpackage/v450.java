package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v450 extends dn30 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ hey d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v450(hey heyVar, byte b) {
        super("com.google.android.gms.location.internal.ISettingsCallbacks", (byte) 3);
        this.c = b;
        switch (b) {
            case 1:
                this.d = heyVar;
                super("com.google.android.gms.location.internal.ILocationStatusCallback", (byte) 3);
                break;
            case 2:
                this.d = heyVar;
                super("com.google.android.gms.location.internal.ILocationAvailabilityStatusCallback", (byte) 3);
                break;
            default:
                this.d = heyVar;
                break;
        }
    }

    @Override // defpackage.dn30
    public final boolean d2(int i, Parcel parcel) {
        byte b = this.c;
        hey heyVar = this.d;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                LocationSettingsResult locationSettingsResult = (LocationSettingsResult) rq40.a(parcel, LocationSettingsResult.CREATOR);
                rq40.c(parcel);
                Status status = locationSettingsResult.b;
                hbj hbjVar = new hbj();
                hbjVar.a = locationSettingsResult;
                e78.R(status, hbjVar, heyVar);
                return true;
            case 1:
                if (i != 1) {
                    return false;
                }
                Status status2 = (Status) rq40.a(parcel, Status.CREATOR);
                Location location = (Location) rq40.a(parcel, Location.CREATOR);
                rq40.c(parcel);
                e78.R(status2, location, heyVar);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                Status status3 = (Status) rq40.a(parcel, Status.CREATOR);
                LocationAvailability locationAvailability = (LocationAvailability) rq40.a(parcel, LocationAvailability.CREATOR);
                rq40.c(parcel);
                e78.R(status3, locationAvailability, heyVar);
                return true;
        }
    }
}
