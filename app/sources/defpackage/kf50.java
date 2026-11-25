package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.location.zzd;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kf50 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        String strF2 = null;
        ArrayList arrayListJ0 = null;
        zzd zzdVar = null;
        int iG0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iG0 = al6.G0(i, parcel);
            } else if (c == 3) {
                strF0 = al6.f0(i, parcel);
            } else if (c == 4) {
                strF1 = al6.f0(i, parcel);
            } else if (c == 6) {
                strF2 = al6.f0(i, parcel);
            } else if (c == 7) {
                zzdVar = (zzd) al6.e0(parcel, i, zzd.CREATOR);
            } else if (c != '\b') {
                al6.T0(i, parcel);
            } else {
                arrayListJ0 = al6.j0(parcel, i, Feature.CREATOR);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzd(iG0, strF0, strF1, strF2, arrayListJ0, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzd[i];
    }
}
