package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k6r {
    public final String a;
    public final boolean b;

    public k6r(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k6r)) {
            return false;
        }
        k6r k6rVar = (k6r) obj;
        return Intrinsics.f(this.a, k6rVar.a) && this.b == k6rVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + d6e.a(0, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PrivacyPreferenceActionBindingModel(title=" + this.a + ", id=0, enabled=" + this.b + ")";
    }
}
