package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z4x {
    public final String a;
    public final String b;
    public final l9a c;

    public z4x(String str, String str2, l9a l9aVar) {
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
        if (!(obj instanceof z4x)) {
            return false;
        }
        z4x z4xVar = (z4x) obj;
        return this.a.equals(z4xVar.a) && Intrinsics.f(this.b, z4xVar.b) && this.c == z4xVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Stat(label=", this.a, ", value=", this.b, ", emphasis=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
