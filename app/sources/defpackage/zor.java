package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zor {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final Map e;
    public final Map f;

    public zor(String str, String str2, String str3, List list, Map map, Map map2) {
        str2.getClass();
        str3.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = map;
        this.f = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zor)) {
            return false;
        }
        zor zorVar = (zor) obj;
        return this.a.equals(zorVar.a) && Intrinsics.f(this.b, zorVar.b) && Intrinsics.f(this.c, zorVar.c) && Intrinsics.f(this.d, zorVar.d) && Intrinsics.f(this.e, zorVar.e) && Intrinsics.f(this.f, zorVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + yjx.a(fbu.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PublicLandsStyle(tileUrlTemplate=", this.a, ", sourceId=", this.b, ", sourceLayerName=");
        yjx.w(sbW, this.c, ", managers=", this.d, ", designationMappings=");
        sbW.append(this.e);
        sbW.append(", accessMappings=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
