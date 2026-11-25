package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zay;
import com.google.android.gms.signin.internal.zak;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wo30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        ConnectionResult connectionResult = null;
        int iG0 = 0;
        zay zayVar = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iG0 = al6.G0(i, parcel);
            } else if (c == 2) {
                connectionResult = (ConnectionResult) al6.e0(parcel, i, ConnectionResult.CREATOR);
            } else if (c != 3) {
                al6.T0(i, parcel);
            } else {
                zayVar = (zay) al6.e0(parcel, i, zay.CREATOR);
            }
        }
        al6.n0(iZ0, parcel);
        return new zak(iG0, connectionResult, zayVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zak[i];
    }
}
