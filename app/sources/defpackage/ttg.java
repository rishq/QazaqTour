package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ttg {
    public final String a;
    public final String b;
    public final String c;
    public final Map d;

    public ttg(String str, String str2, String str3, Map map) {
        str.getClass();
        map.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ttg)) {
            return false;
        }
        ttg ttgVar = (ttg) obj;
        return Intrinsics.f(this.a, ttgVar.a) && Intrinsics.f(this.b, ttgVar.b) && Intrinsics.f(this.c, ttgVar.c) && Intrinsics.f(this.d, ttgVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("InstrumentationScopeInfoImpl(name=", this.a, ", version=", this.b, ", schemaUrl=");
        sbW.append(this.c);
        sbW.append(", attributes=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
