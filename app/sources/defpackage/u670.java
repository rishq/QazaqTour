package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.location.LastLocationRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u670 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        zzd zzdVar = null;
        int iG0 = 0;
        boolean zC0 = false;
        long jH0 = Long.MAX_VALUE;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                jH0 = al6.H0(i, parcel);
            } else if (c == 2) {
                iG0 = al6.G0(i, parcel);
            } else if (c == 3) {
                zC0 = al6.C0(i, parcel);
            } else if (c != 5) {
                al6.T0(i, parcel);
            } else {
                zzdVar = (zzd) al6.e0(parcel, i, zzd.CREATOR);
            }
        }
        al6.n0(iZ0, parcel);
        return new LastLocationRequest(jH0, iG0, zC0, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new LastLocationRequest[i];
    }
}
