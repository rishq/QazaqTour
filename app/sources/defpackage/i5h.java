package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i5h {
    public final l730 a;
    public final Collection b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public i5h(l730 l730Var, Collection collection, int i) {
        this(l730Var, collection, l730Var.a == uen.NOT_NULL, (i & 8) == 0, (i & 16) == 0);
    }

    public static i5h a(i5h i5hVar, l730 l730Var) {
        Collection collection = i5hVar.b;
        boolean z = i5hVar.c;
        boolean z2 = i5hVar.d;
        boolean z3 = i5hVar.e;
        collection.getClass();
        return new i5h(l730Var, collection, z, z2, z3);
    }

    public final l730 b() {
        return this.a;
    }

    public final Collection c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5h)) {
            return false;
        }
        i5h i5hVar = (i5h) obj;
        return Intrinsics.f(this.a, i5hVar.a) && Intrinsics.f(this.b, i5hVar.b) && this.c == i5hVar.c && this.d == i5hVar.d && this.e == i5hVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb.append(this.a);
        sb.append(", qualifierApplicabilityTypes=");
        sb.append(this.b);
        sb.append(", definitelyNotNull=");
        sb.append(this.c);
        sb.append(", preferQualifierOverBound=");
        sb.append(this.d);
        sb.append(", preferQualifierOverSupertype=");
        return fbu.n(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public i5h(l730 l730Var, Collection collection, boolean z, boolean z2, boolean z3) {
        collection.getClass();
        this.a = l730Var;
        this.b = collection;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
