package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j89 {
    public final String a;
    public final String b;
    public final l9a c;

    public j89(String str, String str2, l9a l9aVar) {
        str.getClass();
        str2.getClass();
        l9aVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = l9aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j89)) {
            return false;
        }
        j89 j89Var = (j89) obj;
        return Intrinsics.f(this.a, j89Var.a) && Intrinsics.f(this.b, j89Var.b) && this.c == j89Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Detail(label=", this.a, ", value=", this.b, ", emphasis=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ j89(String str, String str2) {
        this(str, str2, l9a.Normal);
    }
}
