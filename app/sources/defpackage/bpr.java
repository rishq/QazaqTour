package defpackage;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bpr {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final Map e;
    public final Map f;

    public bpr(String str, String str2, String str3, ArrayList arrayList, Map map, Map map2) {
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
        this.e = map;
        this.f = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bpr)) {
            return false;
        }
        bpr bprVar = (bpr) obj;
        return this.a.equals(bprVar.a) && Intrinsics.f(this.b, bprVar.b) && Intrinsics.f(this.c, bprVar.c) && this.d.equals(bprVar.d) && this.e.equals(bprVar.e) && this.f.equals(bprVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + yjx.a(jwo.c(this.d, fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ParsedStyle(tileUrlTemplate=", this.a, ", sourceLayerName=", this.b, ", sourceId=");
        sbW.append(this.c);
        sbW.append(", managers=");
        sbW.append(this.d);
        sbW.append(", designationMappings=");
        sbW.append(this.e);
        sbW.append(", accessMappings=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
