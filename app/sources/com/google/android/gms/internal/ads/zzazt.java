package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.y640;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzazt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzazt> CREATOR = new y640();
    public ParcelFileDescriptor b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final boolean f;

    public zzazt(ParcelFileDescriptor parcelFileDescriptor, boolean z, boolean z2, long j, boolean z3) {
        this.b = parcelFileDescriptor;
        this.c = z;
        this.d = z2;
        this.e = j;
        this.f = z3;
    }

    public final synchronized ParcelFileDescriptor.AutoCloseInputStream Z() {
        if (this.b == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.b);
        this.b = null;
        return autoCloseInputStream;
    }

    public final synchronized boolean e0() {
        return this.b != null;
    }

    public final synchronized boolean n0() {
        return this.d;
    }

    public final synchronized boolean p0() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ParcelFileDescriptor parcelFileDescriptor;
        boolean z;
        long j;
        int iE0 = jq6.E0(20293, parcel);
        synchronized (this) {
            parcelFileDescriptor = this.b;
        }
        jq6.x0(parcel, 2, parcelFileDescriptor, i);
        synchronized (this) {
            z = this.c;
        }
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean zN0 = n0();
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(zN0 ? 1 : 0);
        synchronized (this) {
            j = this.e;
        }
        jq6.D0(parcel, 5, 8);
        parcel.writeLong(j);
        boolean zP0 = p0();
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(zP0 ? 1 : 0);
        jq6.F0(iE0, parcel);
    }

    public zzazt() {
        this(null, false, false, 0L, false);
    }
}
