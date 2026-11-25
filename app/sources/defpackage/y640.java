package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzazt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y640 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        boolean zC0 = false;
        boolean zC1 = false;
        boolean zC2 = false;
        long jH0 = 0;
        ParcelFileDescriptor parcelFileDescriptor = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) al6.e0(parcel, i, ParcelFileDescriptor.CREATOR);
            } else if (c == 3) {
                zC0 = al6.C0(i, parcel);
            } else if (c == 4) {
                zC1 = al6.C0(i, parcel);
            } else if (c == 5) {
                jH0 = al6.H0(i, parcel);
            } else if (c != 6) {
                al6.T0(i, parcel);
            } else {
                zC2 = al6.C0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzazt(parcelFileDescriptor, zC0, zC1, jH0, zC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzazt[i];
    }
}
