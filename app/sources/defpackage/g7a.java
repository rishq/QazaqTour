package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g7a {
    public final eaz a;
    public final String b;

    public g7a(eaz eazVar, String str) {
        eazVar.getClass();
        str.getClass();
        this.a = eazVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g7a)) {
            return false;
        }
        g7a g7aVar = (g7a) obj;
        return Intrinsics.f(this.a, g7aVar.a) && Intrinsics.f(this.b, g7aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MarkIdentifier(traceIdentifier=" + this.a + ", message=" + this.b + ")";
    }
}
