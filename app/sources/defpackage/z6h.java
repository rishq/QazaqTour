package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class z6h {
    public final Set a;
    public final q410 b;
    public final a7h c;
    public final boolean d;
    public final boolean e;
    public final Set f;
    public final vcw g;

    public /* synthetic */ z6h(q410 q410Var, boolean z, boolean z2, Set set, int i) {
        this(q410Var, a7h.INFLEXIBLE, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : set, null);
    }

    public static z6h a(z6h z6hVar, a7h a7hVar, boolean z, Set set, vcw vcwVar, int i) {
        q410 q410Var = z6hVar.b;
        if ((i & 2) != 0) {
            a7hVar = z6hVar.c;
        }
        a7h a7hVar2 = a7hVar;
        if ((i & 4) != 0) {
            z = z6hVar.d;
        }
        boolean z2 = z;
        boolean z3 = z6hVar.e;
        if ((i & 16) != 0) {
            set = z6hVar.f;
        }
        Set set2 = set;
        if ((i & 32) != 0) {
            vcwVar = z6hVar.g;
        }
        q410Var.getClass();
        a7hVar2.getClass();
        return new z6h(q410Var, a7hVar2, z2, z3, set2, vcwVar);
    }

    public final vcw b() {
        return this.g;
    }

    public final a7h c() {
        return this.c;
    }

    public final q410 d() {
        return this.b;
    }

    public final Set e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z6h)) {
            return false;
        }
        z6h z6hVar = (z6h) obj;
        return Intrinsics.f(z6hVar.g, this.g) && z6hVar.b == this.b && z6hVar.c == this.c && z6hVar.d == this.d && z6hVar.e == this.e;
    }

    public final boolean f() {
        return this.e;
    }

    public final boolean g() {
        return this.d;
    }

    public final z6h h(boolean z) {
        return a(this, null, z, null, null, 59);
    }

    public final int hashCode() {
        vcw vcwVar = this.g;
        int iHashCode = vcwVar != null ? vcwVar.hashCode() : 0;
        int iHashCode2 = this.b.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.c.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i = (iHashCode3 * 31) + (this.d ? 1 : 0) + iHashCode3;
        return (i * 31) + (this.e ? 1 : 0) + i;
    }

    public final z6h i(a7h a7hVar) {
        a7hVar.getClass();
        return a(this, a7hVar, false, null, null, 61);
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.b + ", flexibility=" + this.c + ", isRaw=" + this.d + ", isForAnnotationParameter=" + this.e + ", visitedTypeParameters=" + this.f + ", defaultType=" + this.g + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public z6h(q410 q410Var, a7h a7hVar, boolean z, boolean z2, Set set, vcw vcwVar) {
        q410Var.getClass();
        a7hVar.getClass();
        q410Var.getClass();
        this.a = set;
        this.b = q410Var;
        this.c = a7hVar;
        this.d = z;
        this.e = z2;
        this.f = set;
        this.g = vcwVar;
    }
}
