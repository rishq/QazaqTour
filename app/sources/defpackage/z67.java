package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z67 {
    public final String a;
    public final String b;
    public final List c;
    public final y67 d;
    public final List e;
    public final List f;
    public final List g;
    public final String h;

    public z67(String str, String str2, List list, y67 y67Var, List list2, List list3, List list4, String str3) {
        str.getClass();
        list.getClass();
        y67Var.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = y67Var;
        this.e = list2;
        this.f = list3;
        this.g = list4;
        this.h = str3;
    }

    public static z67 a(z67 z67Var, String str, List list, ArrayList arrayList, List list2, String str2, int i) {
        if ((i & 1) != 0) {
            str = z67Var.a;
        }
        String str3 = str;
        String str4 = z67Var.b;
        y67 y67Var = z67Var.d;
        List list3 = arrayList;
        if ((i & 16) != 0) {
            list3 = z67Var.e;
        }
        List list4 = list3;
        List list5 = z67Var.f;
        if ((i & 128) != 0) {
            str2 = z67Var.h;
        }
        String str5 = str2;
        str3.getClass();
        list.getClass();
        y67Var.getClass();
        list4.getClass();
        list5.getClass();
        list2.getClass();
        str5.getClass();
        return new z67(str3, str4, list, y67Var, list4, list5, list2, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z67)) {
            return false;
        }
        z67 z67Var = (z67) obj;
        return Intrinsics.f(this.a, z67Var.a) && Intrinsics.f(this.b, z67Var.b) && Intrinsics.f(this.c, z67Var.c) && Intrinsics.f(this.d, z67Var.d) && Intrinsics.f(this.e, z67Var.e) && Intrinsics.f(this.f, z67Var.f) && Intrinsics.f(this.g, z67Var.g) && Intrinsics.f(this.h, z67Var.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.h.hashCode() + fbu.b(fbu.b(fbu.b((this.d.hashCode() + fbu.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CustomRouteData(title=", this.a, ", description=", this.b, ", segments=");
        sbW.append(this.c);
        sbW.append(", activityData=");
        sbW.append(this.d);
        sbW.append(", mapBounds=");
        rr4.C(sbW, this.e, ", waypoints=", this.f, ", routes=");
        sbW.append(this.g);
        sbW.append(", originalTitle=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }

    public z67(String str, String str2, List list, y67 y67Var, List list2, List list3, List list4, int i) {
        this(str, str2, list, y67Var, (i & 16) != 0 ? y9a.b : list2, list3, list4, str);
    }
}
