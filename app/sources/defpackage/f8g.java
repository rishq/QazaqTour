package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f8g {
    public final x8g a;
    public final String b;
    public final String c;
    public final Function0 d;
    public final boolean e;
    public final e9g f;
    public final e8g g;

    public f8g(x8g x8gVar, String str, String str2, Function0 function0, boolean z, e8g e8gVar, int i) {
        z = (i & 16) != 0 ? true : z;
        e8gVar = (i & 64) != 0 ? null : e8gVar;
        this.a = x8gVar;
        this.b = str;
        this.c = str2;
        this.d = function0;
        this.e = z;
        this.f = c9g.b;
        this.g = e8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8g)) {
            return false;
        }
        f8g f8gVar = (f8g) obj;
        return this.a.equals(f8gVar.a) && Intrinsics.f(this.b, f8gVar.b) && Intrinsics.f(this.c, f8gVar.c) && Intrinsics.f(this.d, f8gVar.d) && this.e == f8gVar.e && this.f.equals(f8gVar.f) && Intrinsics.f(this.g, f8gVar.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Function0 function0 = this.d;
        int iHashCode4 = (this.f.hashCode() + jg3.b((iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31, 31, this.e)) * 31;
        e8g e8gVar = this.g;
        return iHashCode4 + (e8gVar != null ? e8gVar.hashCode() : 0);
    }

    public final String toString() {
        return "IconButtonParams(iconSource=" + this.a + ", contentDescription=" + this.b + ", onClickLabel=" + this.c + ", onClick=" + this.d + ", isEnabled=" + this.e + ", iconStyle=" + this.f + ", badge=" + this.g + ")";
    }
}
