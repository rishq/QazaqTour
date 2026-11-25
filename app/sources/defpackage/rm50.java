package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.zzer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rm50 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        ConnectionConfiguration[] connectionConfigurationArr = null;
        int iG0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                iG0 = al6.G0(i, parcel);
            } else if (c != 3) {
                al6.T0(i, parcel);
            } else {
                connectionConfigurationArr = (ConnectionConfiguration[]) al6.i0(parcel, i, ConnectionConfiguration.CREATOR);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzer(iG0, connectionConfigurationArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzer[i];
    }
}
