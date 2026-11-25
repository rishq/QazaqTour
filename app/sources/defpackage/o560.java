package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.zzf;
import com.google.android.gms.wearable.zzh;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o560 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        ArrayList arrayListJ0 = null;
        ArrayList arrayListH0 = null;
        ArrayList arrayListH1 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                arrayListJ0 = al6.j0(parcel, i, zzh.CREATOR);
            } else if (c == 2) {
                arrayListH0 = al6.h0(i, parcel);
            } else if (c != 3) {
                al6.T0(i, parcel);
            } else {
                arrayListH1 = al6.h0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzf(arrayListJ0, arrayListH0, arrayListH1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzf[i];
    }
}
