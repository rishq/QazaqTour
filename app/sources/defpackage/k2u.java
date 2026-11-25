package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class k2u {
    public static final j2u Companion = new j2u();
    public final long a;
    public final String b;
    public final n2u c;

    public /* synthetic */ k2u(int i, long j, String str, n2u n2uVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, i2u.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = n2uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2u)) {
            return false;
        }
        k2u k2uVar = (k2u) obj;
        return this.a == k2uVar.a && Intrinsics.f(this.b, k2uVar.b) && Intrinsics.f(this.c, k2uVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "PhotoResponseApiModel(id=", ", photoHash=", this.b);
        sbS.append(", user=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
