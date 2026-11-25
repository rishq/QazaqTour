package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c7h {
    public static final c7h f = new c7h(null, false);
    public final uen a;
    public final agl b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public c7h(uen uenVar, agl aglVar, boolean z, boolean z2, boolean z3) {
        this.a = uenVar;
        this.b = aglVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public final boolean a() {
        return this.c;
    }

    public final uen b() {
        return this.a;
    }

    public final boolean c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7h)) {
            return false;
        }
        c7h c7hVar = (c7h) obj;
        return this.a == c7hVar.a && this.b == c7hVar.b && this.c == c7hVar.c && this.d == c7hVar.d && this.e == c7hVar.e;
    }

    public final int hashCode() {
        uen uenVar = this.a;
        int iHashCode = (uenVar == null ? 0 : uenVar.hashCode()) * 31;
        agl aglVar = this.b;
        return Boolean.hashCode(this.e) + jg3.b(jg3.b((iHashCode + (aglVar != null ? aglVar.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb.append(this.a);
        sb.append(", mutability=");
        sb.append(this.b);
        sb.append(", definitelyNotNull=");
        sb.append(this.c);
        sb.append(", isNullabilityQualifierForWarning=");
        sb.append(this.d);
        sb.append(", isMutabilityQualifierForWarning=");
        return fbu.n(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public /* synthetic */ c7h(uen uenVar, boolean z) {
        this(uenVar, null, z, false, false);
    }
}
