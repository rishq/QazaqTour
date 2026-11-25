package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.ApiMetadata;
import com.google.android.gms.common.api.ComplianceOptions;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g740 implements Parcelable.Creator {
    public static final ApiMetadata a(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        boolean zC0 = false;
        ComplianceOptions complianceOptions = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                complianceOptions = (ComplianceOptions) al6.e0(parcel, i, ComplianceOptions.CREATOR);
            } else if (c != 2) {
                al6.T0(i, parcel);
            } else {
                zC0 = al6.C0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new ApiMetadata(complianceOptions, zC0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ApiMetadata[i];
    }
}
