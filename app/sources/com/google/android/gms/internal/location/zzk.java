package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ict;
import defpackage.jq6;
import defpackage.st60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable implements ict {
    public static final Parcelable.Creator<zzk> CREATOR;
    public final Status b;

    static {
        Status status = Status.f;
        CREATOR = new st60();
    }

    public zzk(Status status) {
        this.b = status;
    }

    @Override // defpackage.ict
    public final Status getStatus() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.x0(parcel, 1, this.b, i);
        jq6.F0(iE0, parcel);
    }
}
