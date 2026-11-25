package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class xql extends oul {
    public static final wql Companion = new wql();
    public final vj8 b;

    public /* synthetic */ xql(int i, vj8 vj8Var) {
        if (1 == (i & 1)) {
            this.b = vj8Var;
        } else {
            waj.j0(i, 1, vql.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xql) && Intrinsics.f(this.b, ((xql) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Authentication(deeplink=" + this.b + ")";
    }

    public xql(vj8 vj8Var) {
        this.b = vj8Var;
    }
}
