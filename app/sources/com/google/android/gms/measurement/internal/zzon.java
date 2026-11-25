package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cn1;
import defpackage.jq6;
import defpackage.k530;
import defpackage.ky60;
import defpackage.my60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzon extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzon> CREATOR = new my60();
    public final int b;
    public final String c;
    public final long d;
    public final Long e;
    public final String f;
    public final String g;
    public final Double h;

    public zzon(long j, Object obj, String str, String str2) {
        cn1.u(str);
        this.b = 2;
        this.c = str;
        this.d = j;
        this.g = str2;
        if (obj == null) {
            this.e = null;
            this.h = null;
            this.f = null;
            return;
        }
        if (obj instanceof Long) {
            this.e = (Long) obj;
            this.h = null;
            this.f = null;
        } else if (obj instanceof String) {
            this.e = null;
            this.h = null;
            this.f = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                k530.l("User attribute given of un-supported type");
                throw null;
            }
            this.e = null;
            this.h = (Double) obj;
            this.f = null;
        }
    }

    public final Object b() {
        Long l = this.e;
        if (l != null) {
            return l;
        }
        Double d = this.h;
        if (d != null) {
            return d;
        }
        String str = this.f;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.D0(parcel, 3, 8);
        parcel.writeLong(this.d);
        Long l = this.e;
        if (l != null) {
            jq6.D0(parcel, 4, 8);
            parcel.writeLong(l.longValue());
        }
        jq6.y0(parcel, 6, this.f);
        jq6.y0(parcel, 7, this.g);
        Double d = this.h;
        if (d != null) {
            jq6.D0(parcel, 8, 8);
            parcel.writeDouble(d.doubleValue());
        }
        jq6.F0(iE0, parcel);
    }

    public zzon(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.b = i;
        this.c = str;
        this.d = j;
        this.e = l;
        if (i == 1) {
            this.h = f != null ? Double.valueOf(f.doubleValue()) : null;
        } else {
            this.h = d;
        }
        this.f = str2;
        this.g = str3;
    }

    public zzon(ky60 ky60Var) {
        this(ky60Var.d, ky60Var.e, ky60Var.c, ky60Var.b);
    }
}
