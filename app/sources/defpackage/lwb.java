package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lwb extends pwb {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final List i;
    public final ppx j;

    public lwb(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, ppx ppxVar) {
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = list;
        this.j = ppxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lwb)) {
            return false;
        }
        lwb lwbVar = (lwb) obj;
        return this.a.equals(lwbVar.a) && Intrinsics.f(this.b, lwbVar.b) && Intrinsics.f(this.c, lwbVar.c) && Intrinsics.f(this.d, lwbVar.d) && Intrinsics.f(this.e, lwbVar.e) && Intrinsics.f(this.f, lwbVar.f) && Intrinsics.f(this.g, lwbVar.g) && Intrinsics.f(this.h, lwbVar.h) && Intrinsics.f(this.i, lwbVar.i) && this.j.equals(lwbVar.j);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        return this.j.hashCode() + fbu.b((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Place(objectId=", this.a, ", name=", this.b, ", highlightedName=");
        rr4.B(sbW, this.c, ", shortName=", this.d, ", typeLabel=");
        rr4.B(sbW, this.e, ", locationLabel=", this.f, ", locationType=");
        rr4.B(sbW, this.g, ", placeType=", this.h, ", curatedLists=");
        sbW.append(this.i);
        sbW.append(", locationInfo=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
