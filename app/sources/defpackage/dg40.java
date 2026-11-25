package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.internal.zzbj;
import com.google.android.gms.wearable.internal.zzbu;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dg40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        int iG0 = 0;
        int iG1 = 0;
        zzbu zzbuVar = null;
        int iG2 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                zzbuVar = (zzbu) al6.e0(parcel, i, zzbu.CREATOR);
            } else if (c == 3) {
                iG0 = al6.G0(i, parcel);
            } else if (c == 4) {
                iG2 = al6.G0(i, parcel);
            } else if (c != 5) {
                al6.T0(i, parcel);
            } else {
                iG1 = al6.G0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzbj(zzbuVar, iG0, iG2, iG1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbj[i];
    }
}
