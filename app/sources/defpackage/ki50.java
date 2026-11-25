package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.internal.location.zzef;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ki50 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        long jH0 = Long.MAX_VALUE;
        LocationRequest locationRequest = null;
        ArrayList arrayListJ0 = null;
        boolean zC0 = false;
        boolean zC1 = false;
        boolean zC2 = false;
        boolean zC3 = false;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                locationRequest = (LocationRequest) al6.e0(parcel, i, LocationRequest.CREATOR);
            } else if (c == 5) {
                arrayListJ0 = al6.j0(parcel, i, ClientIdentity.CREATOR);
            } else if (c == '\b') {
                zC0 = al6.C0(i, parcel);
            } else if (c != '\t') {
                switch (c) {
                    case 11:
                        zC2 = al6.C0(i, parcel);
                        break;
                    case '\f':
                        zC3 = al6.C0(i, parcel);
                        break;
                    case '\r':
                        al6.f0(i, parcel);
                        break;
                    case 14:
                        jH0 = al6.H0(i, parcel);
                        break;
                    default:
                        al6.T0(i, parcel);
                        break;
                }
            } else {
                zC1 = al6.C0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzef(locationRequest, arrayListJ0, zC0, zC1, zC2, zC3, jH0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzef[i];
    }
}
