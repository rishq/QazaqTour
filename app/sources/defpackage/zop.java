package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zop {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final ArrayList e;
    public final Integer f;
    public final Integer g;
    public final Integer h;
    public final String i;

    public zop(String str, String str2, String str3, List list, ArrayList arrayList, Integer num, Integer num2, Integer num3, String str4) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = arrayList;
        this.f = num;
        this.g = num2;
        this.h = num3;
        this.i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zop)) {
            return false;
        }
        zop zopVar = (zop) obj;
        return Intrinsics.f(this.a, zopVar.a) && Intrinsics.f(this.b, zopVar.b) && Intrinsics.f(this.c, zopVar.c) && Intrinsics.f(this.d, zopVar.d) && this.e.equals(zopVar.e) && Intrinsics.f(this.f, zopVar.f) && Intrinsics.f(this.g, zopVar.g) && Intrinsics.f(this.h, zopVar.h) && Intrinsics.f(this.i, zopVar.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iC = jwo.c(this.e, fbu.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.d), 31);
        Integer num = this.f;
        int iHashCode3 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.h;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.i;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ParsedSource(key=", this.a, ", type=", this.b, ", url=");
        yjx.w(sbW, this.c, ", tilesetIds=", this.d, ", tileTemplates=");
        sbW.append(this.e);
        sbW.append(", minZoom=");
        sbW.append(this.f);
        sbW.append(", maxZoom=");
        sh5.x(sbW, this.g, ", tileSize=", this.h, ", scheme=");
        return u.p(sbW, this.i, ")");
    }
}
