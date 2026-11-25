package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzbsv;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ql40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        IBinder iBinderF0 = null;
        IBinder iBinderF1 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iBinderF0 = al6.F0(i, parcel);
            } else if (c != 2) {
                al6.T0(i, parcel);
            } else {
                iBinderF1 = al6.F0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzbsv(iBinderF0, iBinderF1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbsv[i];
    }
}
