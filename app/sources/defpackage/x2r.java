package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class x2r implements y2r {
    public static final w2r Companion = new w2r();
    public final String a;

    public /* synthetic */ x2r(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            waj.j0(i, 1, v2r.a.getDescriptor());
            throw null;
        }
    }

    @Override // defpackage.y2r
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x2r) && Intrinsics.f(this.a, ((x2r) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Standard(productId=", q20.a(this.a), ")");
    }

    public x2r(String str) {
        str.getClass();
        this.a = str;
    }
}
