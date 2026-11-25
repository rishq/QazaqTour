package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class gja {
    public static final fja Companion = new fja();
    public final y27 a;

    public /* synthetic */ gja(int i, y27 y27Var) {
        if (1 == (i & 1)) {
            this.a = y27Var;
        } else {
            waj.j0(i, 1, eja.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gja) && Intrinsics.f(this.a, ((gja) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Response(currentSubscription=" + this.a + ")";
    }
}
