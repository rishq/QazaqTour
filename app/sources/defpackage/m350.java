package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.wearable.Asset;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m350 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        byte[] bArrC0 = null;
        String strF0 = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        Uri uri = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                bArrC0 = al6.c0(i, parcel);
            } else if (c == 3) {
                strF0 = al6.f0(i, parcel);
            } else if (c == 4) {
                parcelFileDescriptor = (ParcelFileDescriptor) al6.e0(parcel, i, ParcelFileDescriptor.CREATOR);
            } else if (c != 5) {
                al6.T0(i, parcel);
            } else {
                uri = (Uri) al6.e0(parcel, i, Uri.CREATOR);
            }
        }
        al6.n0(iZ0, parcel);
        return new Asset(bArrC0, strF0, parcelFileDescriptor, uri);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new Asset[i];
    }
}
