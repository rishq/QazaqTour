package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gn50;
import defpackage.jq6;
import defpackage.k530;
import defpackage.kf50;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new kf50();
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final gn50 f;
    public final zzd g;

    static {
        Process.myUid();
        Process.myPid();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, pn50] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public zzd(int i, String str, String str2, String str3, ArrayList arrayList, zzd zzdVar) {
        str.getClass();
        if (zzdVar != null && zzdVar.g != null) {
            k530.l("Failed requirement.");
            throw null;
        }
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = str3 == null ? zzdVar != null ? zzdVar.e : null : str3;
        if (arrayList == 0) {
            arrayList = zzdVar != null ? zzdVar.f : 0;
            if (arrayList == 0) {
                arrayList = gn50.q();
                arrayList.getClass();
            }
        }
        gn50 gn50VarR = gn50.r(arrayList);
        gn50VarR.getClass();
        this.f = gn50VarR;
        this.g = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzd)) {
            return false;
        }
        zzd zzdVar = (zzd) obj;
        return this.b == zzdVar.b && Intrinsics.f(this.c, zzdVar.c) && Intrinsics.f(this.d, zzdVar.d) && Intrinsics.f(this.e, zzdVar.e) && Intrinsics.f(this.g, zzdVar.g) && Intrinsics.f(this.f, zzdVar.f);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), this.c, this.d, this.e, this.g);
    }

    public final String toString() {
        String str = this.c;
        int length = str.length() + 18;
        String str2 = this.d;
        StringBuilder sb = new StringBuilder(length + (str2 != null ? str2.length() : 0));
        sb.append(this.b);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (c.t(str2, str, false)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.e;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.y0(parcel, 3, this.c);
        jq6.y0(parcel, 4, this.d);
        jq6.y0(parcel, 6, this.e);
        jq6.x0(parcel, 7, this.g, i);
        jq6.C0(parcel, 8, this.f);
        jq6.F0(iE0, parcel);
    }
}
