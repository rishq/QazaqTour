package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.fbu;
import defpackage.h18;
import defpackage.jq6;
import defpackage.ox60;
import defpackage.yjx;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new ox60();
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final byte i;
    public final byte j;
    public final byte k;
    public final byte l;
    public final String m;

    public zzn(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = b;
        this.j = b2;
        this.k = b3;
        this.l = b4;
        this.m = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzn.class != obj.getClass()) {
            return false;
        }
        zzn zznVar = (zzn) obj;
        if (this.b != zznVar.b || this.i != zznVar.i || this.j != zznVar.j || this.k != zznVar.k || this.l != zznVar.l || !this.c.equals(zznVar.c)) {
            return false;
        }
        String str = zznVar.d;
        String str2 = this.d;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.e.equals(zznVar.e) || !this.f.equals(zznVar.f) || !this.g.equals(zznVar.g)) {
            return false;
        }
        String str3 = zznVar.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = zznVar.m;
        String str6 = this.m;
        if (str6 != null) {
            return str6.equals(str5);
        }
        return str5 == null;
    }

    public final int hashCode() {
        int iHashCode = ((this.b + 31) * 31) + this.c.hashCode();
        String str = this.d;
        int iA = fbu.a(fbu.a(fbu.a(((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31, 31, this.e), 31, this.f), 31, this.g);
        String str2 = this.h;
        int iHashCode2 = (((((((((iA + (str2 != null ? str2.hashCode() : 0)) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31;
        String str3 = this.m;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.b, "AncsNotificationParcelable{, id=", ", appId='", this.c, "', dateTime='");
        fbu.s(this.i, this.d, "', eventId=", ", eventFlags=", sbM);
        h18.o(this.j, this.k, ", categoryId=", ", categoryCount=", sbM);
        sbM.append((int) this.l);
        sbM.append(", packageName='");
        sbM.append(this.m);
        sbM.append("'}");
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.b);
        String str = this.c;
        jq6.y0(parcel, 3, str);
        jq6.y0(parcel, 4, this.d);
        jq6.y0(parcel, 5, this.e);
        jq6.y0(parcel, 6, this.f);
        jq6.y0(parcel, 7, this.g);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        jq6.y0(parcel, 8, str);
        jq6.D0(parcel, 9, 4);
        parcel.writeInt(this.i);
        jq6.D0(parcel, 10, 4);
        parcel.writeInt(this.j);
        jq6.D0(parcel, 11, 4);
        parcel.writeInt(this.k);
        jq6.D0(parcel, 12, 4);
        parcel.writeInt(this.l);
        jq6.y0(parcel, 13, this.m);
        jq6.F0(iE0, parcel);
    }
}
