package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class p1u {
    public static final l1u Companion = new l1u();
    public final o1u a;
    public final int b;

    public /* synthetic */ p1u(int i, o1u o1uVar, int i2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, k1u.a.getDescriptor());
            throw null;
        }
        this.a = o1uVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1u)) {
            return false;
        }
        p1u p1uVar = (p1u) obj;
        return Intrinsics.f(this.a, p1uVar.a) && this.b == p1uVar.b;
    }

    public final int hashCode() {
        o1u o1uVar = this.a;
        return Integer.hashCode(this.b) + ((o1uVar == null ? 0 : o1uVar.hashCode()) * 31);
    }

    public final String toString() {
        return "RouteHeroProfilePhotoTourResponseApiModel(profilePhoto=" + this.a + ", count=" + this.b + ")";
    }
}
