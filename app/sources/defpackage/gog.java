package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gog implements aso {
    public final g430 a;
    public final j39 b;

    public gog(g430 g430Var, j39 j39Var) {
        this.a = g430Var;
        this.b = j39Var;
    }

    @Override // defpackage.aso
    public final float a() {
        g430 g430Var = this.a;
        j39 j39Var = this.b;
        return j39Var.p0(g430Var.c(j39Var));
    }

    @Override // defpackage.aso
    public final float b(huh huhVar) {
        g430 g430Var = this.a;
        j39 j39Var = this.b;
        return j39Var.p0(g430Var.d(j39Var, huhVar));
    }

    @Override // defpackage.aso
    public final float c(huh huhVar) {
        g430 g430Var = this.a;
        j39 j39Var = this.b;
        return j39Var.p0(g430Var.b(j39Var, huhVar));
    }

    @Override // defpackage.aso
    public final float d() {
        g430 g430Var = this.a;
        j39 j39Var = this.b;
        return j39Var.p0(g430Var.a(j39Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gog)) {
            return false;
        }
        gog gogVar = (gog) obj;
        return Intrinsics.f(this.a, gogVar.a) && Intrinsics.f(this.b, gogVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
