package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class bul extends cul {
    public static final aul Companion = new aul();
    public final String b;

    public /* synthetic */ bul(int i, String str) {
        if (1 == (i & 1)) {
            this.b = str;
        } else {
            waj.j0(i, 1, ztl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bul) && Intrinsics.f(this.b, ((bul) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return d6e.B("Slug(value=", this.b, ")");
    }

    public bul(String str) {
        this.b = str;
    }
}
