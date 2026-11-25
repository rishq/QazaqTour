package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class fea {
    public static final eea Companion = new eea();
    public final String a;

    public /* synthetic */ fea(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            waj.j0(i, 1, dea.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fea) && Intrinsics.f(this.a, ((fea) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Response(courseId=", this.a, ")");
    }
}
