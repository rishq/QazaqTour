package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k89 {
    public final String a;
    public final String b;
    public final ArrayList c;
    public final long d;
    public final boolean e;

    public k89(String str, String str2, ArrayList arrayList, long j, boolean z) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = j;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k89)) {
            return false;
        }
        k89 k89Var = (k89) obj;
        return Intrinsics.f(this.a, k89Var.a) && this.b.equals(k89Var.b) && this.c.equals(k89Var.c) && h0t.a(this.d, k89Var.d) && this.e == k89Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + u.b(jwo.c(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.d);
        StringBuilder sbW = rr4.w("DetailedUserList(name=", this.a, ", description=", this.b, ", items=");
        sbW.append(this.c);
        sbW.append(", ownerRemoteId=");
        sbW.append(strValueOf);
        sbW.append(", isCollaborative=");
        return u.m(")", sbW, this.e);
    }
}
