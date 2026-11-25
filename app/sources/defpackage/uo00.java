package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uo00 {
    public final vf1 a;
    public final e2o b;

    public uo00(vf1 vf1Var, e2o e2oVar) {
        this.a = vf1Var;
        this.b = e2oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uo00)) {
            return false;
        }
        uo00 uo00Var = (uo00) obj;
        return Intrinsics.f(this.a, uo00Var.a) && this.b.equals(uo00Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
