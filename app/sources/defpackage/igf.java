package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class igf {
    public static final hgf Companion = new hgf();
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final String f;

    public /* synthetic */ igf(int i, Long l, String str, String str2, String str3, Integer num, String str4) {
        if (63 != (i & 63)) {
            waj.j0(i, 63, ggf.a.getDescriptor());
            throw null;
        }
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = num;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof igf)) {
            return false;
        }
        igf igfVar = (igf) obj;
        return Intrinsics.f(this.a, igfVar.a) && Intrinsics.f(this.b, igfVar.b) && Intrinsics.f(this.c, igfVar.c) && Intrinsics.f(this.d, igfVar.d) && Intrinsics.f(this.e, igfVar.e) && Intrinsics.f(this.f, igfVar.f);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ParkGuideApiModel(id=", this.a, ", name=", this.b, ", nameHtmlText=");
        rr4.B(sbG, this.c, ", baseGuidePhotoUrl=", this.d, ", trailCount=");
        sbG.append(this.e);
        sbG.append(", photoBackgroundFallbackColor=");
        sbG.append(this.f);
        sbG.append(")");
        return sbG.toString();
    }

    public igf(Long l, String str, String str2, String str3, Integer num, String str4) {
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = num;
        this.f = str4;
    }
}
