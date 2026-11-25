package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ds60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        Bundle bundleB0 = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int iG0 = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                bundleB0 = al6.b0(i, parcel);
            } else if (c == 2) {
                featureArr = (Feature[]) al6.i0(parcel, i, Feature.CREATOR);
            } else if (c == 3) {
                iG0 = al6.G0(i, parcel);
            } else if (c != 4) {
                al6.T0(i, parcel);
            } else {
                connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) al6.e0(parcel, i, ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzj(bundleB0, featureArr, iG0, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzj[i];
    }
}
