package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pt60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrD0 = null;
        int[] iArrD1 = null;
        boolean zC0 = false;
        boolean zC1 = false;
        int iG0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) al6.e0(parcel, i, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 3:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 4:
                    iArrD0 = al6.d0(i, parcel);
                    break;
                case 5:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 6:
                    iArrD1 = al6.d0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zC0, zC1, iArrD0, iG0, iArrD1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionTelemetryConfiguration[i];
    }
}
