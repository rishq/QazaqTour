package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pz00 implements qz00 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final List f;
    public final Long g;

    public pz00(String str, String str2, String str3, String str4, List list, List list2, Long l) {
        str.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = list2;
        this.g = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz00)) {
            return false;
        }
        pz00 pz00Var = (pz00) obj;
        return Intrinsics.f(this.a, pz00Var.a) && Intrinsics.f(this.b, pz00Var.b) && Intrinsics.f(this.c, pz00Var.c) && Intrinsics.f(this.d, pz00Var.d) && this.e.equals(pz00Var.e) && Intrinsics.f(this.f, pz00Var.f) && Intrinsics.f(this.g, pz00Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iB = fbu.b(fbu.b((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.e), 31, this.f);
        Long l = this.g;
        return iB + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Success(taskId=", this.a, ", tripName=", this.b, ", location=");
        rr4.B(sbW, this.c, ", summary=", this.d, ", days=");
        rr4.C(sbW, this.e, ", tips=", this.f, ", generationLoadTimeMs=");
        return h18.m(sbW, this.g, ")");
    }
}
