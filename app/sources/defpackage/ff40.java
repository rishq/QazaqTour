package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zzbe;
import com.google.android.gms.measurement.internal.zzbf;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ff40 implements Parcelable.Creator<zzbf> {
    @Override // android.os.Parcelable.Creator
    public final zzbf createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        zzbe zzbeVar = null;
        String strF1 = null;
        long jH0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                strF0 = al6.f0(i, parcel);
            } else if (c == 3) {
                zzbeVar = (zzbe) al6.e0(parcel, i, zzbe.CREATOR);
            } else if (c == 4) {
                strF1 = al6.f0(i, parcel);
            } else if (c != 5) {
                al6.T0(i, parcel);
            } else {
                jH0 = al6.H0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzbf(strF0, zzbeVar, strF1, jH0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbf[] newArray(int i) {
        return new zzbf[i];
    }
}
