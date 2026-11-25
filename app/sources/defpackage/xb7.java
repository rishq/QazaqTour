package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class xb7 extends yb7 {
    public static final wb7 Companion = new wb7();
    public final String c;
    public final boolean d;

    public /* synthetic */ xb7(int i, String str, boolean z) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, vb7.a.getDescriptor());
            throw null;
        }
        this.c = str;
        if ((i & 2) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
    }

    @Override // defpackage.yb7
    public final boolean b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb7)) {
            return false;
        }
        xb7 xb7Var = (xb7) obj;
        return Intrinsics.f(this.c, xb7Var.c) && this.d == xb7Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "VerifiedRouteSlug(trailSlug=" + this.c + ", withRouteAssistantGtmModal=" + this.d + ")";
    }

    public xb7(String str, boolean z) {
        this.c = str;
        this.d = z;
    }
}
