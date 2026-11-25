package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class o1u {
    public static final n1u Companion = new n1u();
    public final long a;
    public final String b;

    public /* synthetic */ o1u(int i, long j, String str) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, m1u.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1u)) {
            return false;
        }
        o1u o1uVar = (o1u) obj;
        return this.a == o1uVar.a && Intrinsics.f(this.b, o1uVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ProfilePhotoResponseApiModel(id=", ", photoHash=", this.b);
        sbS.append(")");
        return sbS.toString();
    }
}
