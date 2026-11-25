package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzbjz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fg40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String[] strArrG0 = null;
        String[] strArrG1 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strF0 = al6.f0(i, parcel);
            } else if (c == 2) {
                strArrG0 = al6.g0(i, parcel);
            } else if (c != 3) {
                al6.T0(i, parcel);
            } else {
                strArrG1 = al6.g0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzbjz(strF0, strArrG0, strArrG1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbjz[i];
    }
}
