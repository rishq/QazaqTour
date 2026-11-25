package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.al6;
import defpackage.jq6;
import defpackage.u;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiMetadata extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiMetadata> CREATOR = a.a;
    public static final ApiMetadata e;
    public final ComplianceOptions b;
    public final boolean c;
    public boolean d;

    static {
        ApiMetadata apiMetadata = new ApiMetadata(null, false);
        apiMetadata.d = false;
        e = apiMetadata;
    }

    public ApiMetadata(ComplianceOptions complianceOptions, boolean z) {
        this.b = complianceOptions;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return al6.o0(this.b, apiMetadata.b) && this.d == apiMetadata.d && this.c == apiMetadata.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Boolean.valueOf(this.d), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        return u.q(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.d) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iE0 = jq6.E0(20293, parcel);
        jq6.x0(parcel, 1, this.b, i);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.F0(iE0, parcel);
    }
}
