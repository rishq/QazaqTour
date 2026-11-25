package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class n4u {
    public static final m4u Companion = new m4u();
    public final String a;

    public /* synthetic */ n4u(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            waj.j0(i, 1, l4u.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n4u) && Intrinsics.f(this.a, ((n4u) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Path(polyline=", this.a, ")");
    }

    public n4u(String str) {
        this.a = str;
    }
}
