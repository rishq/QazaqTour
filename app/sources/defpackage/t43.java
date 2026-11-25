package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class t43 {
    public static final s43 Companion = new s43();
    public final String a;
    public final String b;

    public /* synthetic */ t43(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, r43.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t43)) {
            return false;
        }
        t43 t43Var = (t43) obj;
        return Intrinsics.f(this.a, t43Var.a) && Intrinsics.f(this.b, t43Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("BaseMapStyleIds(alltrailsBase=", this.a, ", satellite=", this.b, ")");
    }

    public t43() {
        this.a = "alltrails/ck6ihzq4v0e801ipws9d40r9m";
        this.b = "alltrails/cjp90np3z44xz2rofjvdakfbh";
    }
}
