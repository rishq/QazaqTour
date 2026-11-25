package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class z30 {
    public static final y30 Companion = new y30();
    public final mb20 a;

    public /* synthetic */ z30(mb20 mb20Var) {
        this.a = mb20Var;
    }

    public static String a(mb20 mb20Var) {
        return "CanonicalUuid(id=" + mb20Var + ")";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z30) {
            return Intrinsics.f(this.a, ((z30) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return a(this.a);
    }
}
