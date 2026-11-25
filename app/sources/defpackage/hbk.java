package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hbk implements ibk {
    public final b40 a;

    public /* synthetic */ hbk(b40 b40Var) {
        this.a = b40Var;
    }

    public static final /* synthetic */ hbk a(b40 b40Var) {
        return new hbk(b40Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hbk) {
            return Intrinsics.f(this.a, ((hbk) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(map=" + this.a + ")";
    }
}
