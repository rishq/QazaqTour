package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mau {
    public static final lau Companion = new lau();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final Double f;
    public final Double g;

    public /* synthetic */ mau(int i, String str, String str2, String str3, String str4, Long l, Double d, Double d2) {
        if (127 != (i & ModuleDescriptor.MODULE_VERSION)) {
            waj.j0(i, ModuleDescriptor.MODULE_VERSION, kau.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
        this.f = d;
        this.g = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mau)) {
            return false;
        }
        mau mauVar = (mau) obj;
        return Intrinsics.f(this.a, mauVar.a) && Intrinsics.f(this.b, mauVar.b) && Intrinsics.f(this.c, mauVar.c) && Intrinsics.f(this.d, mauVar.d) && Intrinsics.f(this.e, mauVar.e) && Intrinsics.f(this.f, mauVar.f) && Intrinsics.f(this.g, mauVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.e;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.f;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.g;
        return iHashCode6 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Location(postalCode=", this.a, ", city=", this.b, ", region=");
        rr4.B(sbW, this.c, ", country=", this.d, ", countryId=");
        sbW.append(this.e);
        sbW.append(", latitude=");
        sbW.append(this.f);
        sbW.append(", longitude=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
