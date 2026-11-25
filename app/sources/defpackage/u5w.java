package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u5w {
    public final f8v a;
    public final f8v b;
    public final Object c;

    public u5w(f8v f8vVar, f8v f8vVar2, Object obj) {
        f8vVar.getClass();
        this.a = f8vVar;
        this.b = f8vVar2;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u5w)) {
            return false;
        }
        u5w u5wVar = (u5w) obj;
        return this.a == u5wVar.a && this.b == u5wVar.b && Intrinsics.f(this.c, u5wVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        f8v f8vVar = this.b;
        int iHashCode2 = (iHashCode + (f8vVar == null ? 0 : f8vVar.hashCode())) * 31;
        Object obj = this.c;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Content(breakpoint=");
        sb.append(this.a);
        sb.append(", variant=");
        sb.append(this.b);
        sb.append(", page=");
        return cy3.n(sb, ")", this.c);
    }
}
