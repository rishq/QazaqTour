package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zzaj;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hz30 implements Parcelable.Creator<zzaj> {
    @Override // android.os.Parcelable.Creator
    public final zzaj createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        Bundle bundleB0 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            if (((char) i) != 1) {
                al6.T0(i, parcel);
            } else {
                bundleB0 = al6.b0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzaj(bundleB0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaj[] newArray(int i) {
        return new zzaj[i];
    }
}
