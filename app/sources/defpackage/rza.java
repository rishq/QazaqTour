package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rza implements g430 {
    public final g430 a;
    public final g430 b;

    public rza(g430 g430Var, g430 g430Var2) {
        this.a = g430Var;
        this.b = g430Var2;
    }

    @Override // defpackage.g430
    public final int a(j39 j39Var) {
        int iA = this.a.a(j39Var) - this.b.a(j39Var);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // defpackage.g430
    public final int b(j39 j39Var, huh huhVar) {
        int iB = this.a.b(j39Var, huhVar) - this.b.b(j39Var, huhVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // defpackage.g430
    public final int c(j39 j39Var) {
        int iC = this.a.c(j39Var) - this.b.c(j39Var);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // defpackage.g430
    public final int d(j39 j39Var, huh huhVar) {
        int iD = this.a.d(j39Var, huhVar) - this.b.d(j39Var, huhVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rza)) {
            return false;
        }
        rza rzaVar = (rza) obj;
        return Intrinsics.f(rzaVar.a, this.a) && Intrinsics.f(rzaVar.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
