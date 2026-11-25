package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class jqo {
    public static final iqo Companion = new iqo();
    public final String a;
    public final String b;

    public /* synthetic */ jqo(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, hqo.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jqo)) {
            return false;
        }
        jqo jqoVar = (jqo) obj;
        return Intrinsics.f(this.a, jqoVar.a) && Intrinsics.f(this.b, jqoVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("ValueKeyEntry(label=", this.a, ", color=", this.b, ")");
    }
}
