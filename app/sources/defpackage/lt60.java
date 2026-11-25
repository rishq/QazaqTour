package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.internal.zzk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lt60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        byte bD0 = 0;
        byte bD1 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                bD0 = al6.D0(i, parcel);
            } else if (c == 3) {
                bD1 = al6.D0(i, parcel);
            } else if (c != 4) {
                al6.T0(i, parcel);
            } else {
                strF0 = al6.f0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzk(bD0, bD1, strF0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzk[i];
    }
}
