package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzfq;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xy50 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        int iG0 = 0;
        String strF0 = null;
        zzm zzmVar = null;
        int iG1 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strF0 = al6.f0(i, parcel);
            } else if (c == 2) {
                iG0 = al6.G0(i, parcel);
            } else if (c == 3) {
                zzmVar = (zzm) al6.e0(parcel, i, zzm.CREATOR);
            } else if (c != 4) {
                al6.T0(i, parcel);
            } else {
                iG1 = al6.G0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzfq(strF0, iG0, zzmVar, iG1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzfq[i];
    }
}
