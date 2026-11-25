package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f7r {
    public final String a;
    public final String b;

    public f7r(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7r)) {
            return false;
        }
        f7r f7rVar = (f7r) obj;
        return Intrinsics.f(this.a, f7rVar.a) && Intrinsics.f(this.b, f7rVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(1) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.k("PrivacyPreferenceHeaderBindingModel(title=", this.a, ", description=", this.b, ", id=1)");
    }
}
