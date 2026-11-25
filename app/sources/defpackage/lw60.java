package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zzno;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lw60 implements Parcelable.Creator<zzno> {
    @Override // android.os.Parcelable.Creator
    public final zzno createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        long jH0 = 0;
        int iG0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strF0 = al6.f0(i, parcel);
            } else if (c == 2) {
                jH0 = al6.H0(i, parcel);
            } else if (c != 3) {
                al6.T0(i, parcel);
            } else {
                iG0 = al6.G0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzno(iG0, jH0, strF0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzno[] newArray(int i) {
        return new zzno[i];
    }
}
