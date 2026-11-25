package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e8h {
    public final uqa a;
    public final na8 b;
    public final List c;

    public e8h(uqa uqaVar, na8 na8Var, List list) {
        this.a = uqaVar;
        this.b = na8Var;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8h)) {
            return false;
        }
        e8h e8hVar = (e8h) obj;
        return this.a.equals(e8hVar.a) && Intrinsics.f(this.b, e8hVar.b) && this.c.equals(e8hVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        na8 na8Var = this.b;
        return this.c.hashCode() + ((iHashCode + (na8Var == null ? 0 : na8Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JoinModelPark(park=");
        sb.append(this.a);
        sb.append(", expiration=");
        sb.append(this.b);
        sb.append(", trails=");
        return u.l(")", sb, this.c);
    }
}
