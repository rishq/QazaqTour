package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sc30 {
    public final String a;
    public final String b;

    public sc30(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc30)) {
            return false;
        }
        sc30 sc30Var = (sc30) obj;
        return Intrinsics.f(this.a, sc30Var.a) && Intrinsics.f(this.b, sc30Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.k("YearInReviewImage(url=", this.a, ", description=", this.b, ")");
    }
}
