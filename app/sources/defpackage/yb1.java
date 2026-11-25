package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yb1 {
    public final String a;
    public final sq1 b;
    public final zhl c;

    public yb1(String str, sq1 sq1Var, zhl zhlVar) {
        str.getClass();
        this.a = str;
        this.b = sq1Var;
        this.c = zhlVar;
    }

    public static yb1 a(yb1 yb1Var, sq1 sq1Var) {
        String str = yb1Var.a;
        zhl zhlVar = yb1Var.c;
        str.getClass();
        return new yb1(str, sq1Var, zhlVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yb1) {
            yb1 yb1Var = (yb1) obj;
            return Intrinsics.f(this.a, yb1Var.a) && this.b.equals(yb1Var.b) && this.c == yb1Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AnimatedAppliedChip(uid=" + this.a + ", chip=" + this.b + ", visibilityState=" + this.c + ")";
    }
}
