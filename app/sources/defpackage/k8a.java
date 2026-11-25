package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k8a {
    public final String a;
    public final pkr b;

    public k8a(String str, pkr pkrVar) {
        str.getClass();
        pkrVar.getClass();
        this.a = str;
        this.b = pkrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k8a)) {
            return false;
        }
        k8a k8aVar = (k8a) obj;
        return Intrinsics.f(this.a, k8aVar.a) && this.b == k8aVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PropertyEntry(value=" + this.a + ", scope=" + this.b + ")";
    }
}
