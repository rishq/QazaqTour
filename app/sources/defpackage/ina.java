package defpackage;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ina {
    public static final hna Companion = new hna();
    public final String a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final String e;

    public ina(tw twVar) {
        String str = twVar.a;
        Integer num = twVar.b;
        Integer num2 = twVar.c;
        sw swVar = twVar.d;
        String str2 = null;
        String serializedName = swVar != null ? swVar.getSerializedName() : null;
        xty xtyVar = twVar.e;
        if (xtyVar != null) {
            str2 = DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(wu9.f(xtyVar.a)));
            str2.getClass();
        }
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = serializedName;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ina)) {
            return false;
        }
        ina inaVar = (ina) obj;
        return Intrinsics.f(this.a, inaVar.a) && Intrinsics.f(this.b, inaVar.b) && Intrinsics.f(this.c, inaVar.c) && Intrinsics.f(this.d, inaVar.d) && Intrinsics.f(this.e, inaVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ServerAgeRestrictionInfo(installId=");
        sb.append(this.a);
        sb.append(", minimumAge=");
        sb.append(this.b);
        sb.append(", maximumAge=");
        h18.r(sb, this.c, ", declarationStatus=", this.d, ", mostRecentApprovalDate=");
        return u.p(sb, this.e, ")");
    }

    public /* synthetic */ ina(int i, String str, Integer num, Integer num2, String str2, String str3) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, gna.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = str2;
        this.e = str3;
    }
}
