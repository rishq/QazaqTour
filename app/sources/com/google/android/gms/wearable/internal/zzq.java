package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.rr4;
import defpackage.u;
import defpackage.w070;
import defpackage.ym40;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new w070();
    public final String b;
    public final String c;
    public final zzjs d;
    public final String e;
    public final String f;
    public final Float g;
    public final zzu h;

    public zzq(String str, String str2, zzjs zzjsVar, String str3, String str4, Float f, zzu zzuVar) {
        this.b = str;
        this.c = str2;
        this.d = zzjsVar;
        this.e = str3;
        this.f = str4;
        this.g = f;
        this.h = zzuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzq.class == obj.getClass()) {
            zzq zzqVar = (zzq) obj;
            if (ym40.a(this.b, zzqVar.b) && ym40.a(this.c, zzqVar.c) && ym40.a(this.d, zzqVar.d) && ym40.a(this.e, zzqVar.e) && ym40.a(this.f, zzqVar.f) && ym40.a(this.g, zzqVar.g) && ym40.a(this.h, zzqVar.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, this.d, this.e, this.f, this.g, this.h});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.h);
        String strValueOf2 = String.valueOf(this.d);
        StringBuilder sbW = rr4.w("AppParcelable{title='", this.c, "', developerName='", this.e, "', formattedPrice='");
        sbW.append(this.f);
        sbW.append("', starRating=");
        sbW.append(this.g);
        sbW.append(", wearDetails=");
        rr4.B(sbW, strValueOf, ", deepLinkUri='", this.b, "', icon=");
        return u.p(sbW, strValueOf2, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 1, this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.x0(parcel, 3, this.d, i);
        jq6.y0(parcel, 4, this.e);
        jq6.y0(parcel, 5, this.f);
        Float f = this.g;
        if (f != null) {
            jq6.D0(parcel, 6, 4);
            parcel.writeFloat(f.floatValue());
        }
        jq6.x0(parcel, 7, this.h, i);
        jq6.F0(iE0, parcel);
    }
}
