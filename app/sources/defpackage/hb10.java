package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hb10 implements g430 {
    public final g430 a;
    public final g430 b;

    public hb10(g430 g430Var, g430 g430Var2) {
        this.a = g430Var;
        this.b = g430Var2;
    }

    @Override // defpackage.g430
    public final int a(j39 j39Var) {
        return Math.max(this.a.a(j39Var), this.b.a(j39Var));
    }

    @Override // defpackage.g430
    public final int b(j39 j39Var, huh huhVar) {
        return Math.max(this.a.b(j39Var, huhVar), this.b.b(j39Var, huhVar));
    }

    @Override // defpackage.g430
    public final int c(j39 j39Var) {
        return Math.max(this.a.c(j39Var), this.b.c(j39Var));
    }

    @Override // defpackage.g430
    public final int d(j39 j39Var, huh huhVar) {
        return Math.max(this.a.d(j39Var, huhVar), this.b.d(j39Var, huhVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb10)) {
            return false;
        }
        hb10 hb10Var = (hb10) obj;
        return Intrinsics.f(hb10Var.a, this.a) && Intrinsics.f(hb10Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
