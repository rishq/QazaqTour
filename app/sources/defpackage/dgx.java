package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ldgx;", "Lw7l;", "Legx;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class dgx extends w7l {
    public final jp9 c;

    public dgx(jp9 jp9Var) {
        this.c = jp9Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dgx)) {
            return false;
        }
        dgx dgxVar = (dgx) obj;
        f81 f81Var = yg8.c;
        return f81Var.equals(f81Var) && Intrinsics.f(this.c, dgxVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(1022 * 31, 31, false);
        jp9 jp9Var = this.c;
        return iB + (jp9Var != null ? jp9Var.hashCode() : 0);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new egx(yg8.c, this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "stylusHoverIcon";
        v52 v52Var = logVar.c;
        v52Var.c(yg8.c, "icon");
        v52Var.c(Boolean.FALSE, "overrideDescendants");
        v52Var.c(this.c, "touchBoundsExpansion");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        egx egxVar = (egx) n7lVar;
        egxVar.i1(yg8.c);
        egxVar.p = this.c;
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + yg8.c + ", overrideDescendants=false, touchBoundsExpansion=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
