package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kd30 implements od30 {
    public final String a;
    public final qiw b;
    public final String c;
    public final String d;
    public final sc30 e;
    public final String f;
    public final String g;
    public final ArrayList h;

    public kd30(String str, qiw qiwVar, String str2, String str3, sc30 sc30Var, String str4, String str5, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = qiwVar;
        this.c = str2;
        this.d = str3;
        this.e = sc30Var;
        this.f = str4;
        this.g = str5;
        this.h = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd30)) {
            return false;
        }
        kd30 kd30Var = (kd30) obj;
        return Intrinsics.f(this.a, kd30Var.a) && this.b.equals(kd30Var.b) && Intrinsics.f(this.c, kd30Var.c) && Intrinsics.f(this.d, kd30Var.d) && this.e.equals(kd30Var.e) && Intrinsics.f(this.f, kd30Var.f) && Intrinsics.f(this.g, kd30Var.g) && this.h.equals(kd30Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (this.e.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return this.h.hashCode() + ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strQ = ghj.Q(this.a);
        StringBuilder sb = new StringBuilder("PhotoHero(id=");
        sb.append(strQ);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", eyebrow=");
        rr4.B(sb, this.c, ", headline=", this.d, ", photo=");
        sb.append(this.e);
        sb.append(", title=");
        sb.append(this.f);
        sb.append(", subtitle=");
        sb.append(this.g);
        sb.append(", stats=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
