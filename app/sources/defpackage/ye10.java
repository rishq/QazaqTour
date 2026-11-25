package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ye10 {
    public static final xe10 Companion = new xe10();
    public final String a;
    public final String b;

    public /* synthetic */ ye10(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, we10.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye10)) {
            return false;
        }
        ye10 ye10Var = (ye10) obj;
        return Intrinsics.f(this.a, ye10Var.a) && Intrinsics.f(this.b, ye10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("Polyline(elevationData=", this.a, ", pointsData=", this.b, ")");
    }

    public ye10(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
