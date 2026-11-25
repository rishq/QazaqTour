package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class z66 {
    public final Object a;

    public z66(Object obj) {
        this.a = obj;
    }

    public vmh a(z9l z9lVar) {
        z9lVar.getClass();
        return ((hg1) this.a).getType();
    }

    public Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Object objB = b();
        z66 z66Var = obj instanceof z66 ? (z66) obj : null;
        return Intrinsics.f(objB, z66Var != null ? z66Var.b() : null);
    }

    public final int hashCode() {
        Object objB = b();
        if (objB != null) {
            return objB.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
