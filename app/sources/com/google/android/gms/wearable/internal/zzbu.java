package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.Channel;
import defpackage.al6;
import defpackage.bn40;
import defpackage.cn1;
import defpackage.jq6;
import defpackage.rr4;
import defpackage.u;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbu extends AbstractSafeParcelable implements Channel, Parcelable {
    public static final Parcelable.Creator<zzbu> CREATOR = new bn40();
    public final String b;
    public final String c;
    public final String d;

    public zzbu(String str, String str2, String str3) {
        cn1.x(str);
        this.b = str;
        cn1.x(str2);
        this.c = str2;
        cn1.x(str3);
        this.d = str3;
    }

    public final String Z() {
        return this.c;
    }

    public final String e0() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbu)) {
            return false;
        }
        zzbu zzbuVar = (zzbu) obj;
        return this.b.equals(zzbuVar.b) && al6.o0(zzbuVar.c, this.c) && al6.o0(zzbuVar.d, this.d);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        String str = this.b;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String strTrim = str.trim();
        int length = strTrim.length();
        if (length > 25) {
            strTrim = strTrim.substring(0, 10) + "..." + strTrim.substring(length - 10, length) + "::" + i;
        }
        return u.p(rr4.w("Channel{token=", strTrim, ", nodeId=", this.c, ", path="), this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.y0(parcel, 3, this.c);
        jq6.y0(parcel, 4, this.d);
        jq6.F0(iE0, parcel);
    }
}
