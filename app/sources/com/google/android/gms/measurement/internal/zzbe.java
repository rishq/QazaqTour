package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.ybw;
import defpackage.yd40;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbe extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzbe> CREATOR = new yd40();
    public final Bundle b;

    public zzbe(Bundle bundle) {
        this.b = bundle;
    }

    public final Double Z() {
        return Double.valueOf(this.b.getDouble("value"));
    }

    public final Bundle e0() {
        return new Bundle(this.b);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        ybw ybwVar = new ybw((byte) 4);
        ybwVar.c = this.b.keySet().iterator();
        return ybwVar;
    }

    public final String n0() {
        return this.b.getString("currency");
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.t0(parcel, 2, e0());
        jq6.F0(iE0, parcel);
    }
}
