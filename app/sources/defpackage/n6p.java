package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n6p {
    public final String a;
    public final o6p b;

    public n6p(String str, o6p o6pVar) {
        str.getClass();
        o6pVar.getClass();
        this.a = str;
        this.b = o6pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6p)) {
            return false;
        }
        n6p n6pVar = (n6p) obj;
        return Intrinsics.f(this.a, n6pVar.a) && this.b == n6pVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkAssetIdentifier(identifier=" + this.a + ", type=" + this.b + ")";
    }

    public /* synthetic */ n6p(String str) {
        this(str, o6p.FullColor);
    }
}
