package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lghw;", "Lw7l;", "Ljhw;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ghw extends w7l {
    public final u2d c;

    public ghw(u2d u2dVar) {
        this.c = u2dVar;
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
        if (!(obj instanceof ghw) || !Intrinsics.f(((ghw) obj).c, this.c)) {
            return false;
        }
        ka3 ka3Var = jy9.c;
        return ka3Var.equals(ka3Var);
    }

    public final int hashCode() {
        return (Float.hashCode(-1.0f) + (Float.hashCode(-1.0f) * 31) + (this.c.hashCode() * 31)) * 31;
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new jhw(this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("animateContentSize");
        logVar.b().c(this.c, "animationSpec");
        logVar.b().c(jy9.c, "alignment");
        logVar.b().c(null, "finishedListener");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((jhw) n7lVar).q = this.c;
    }
}
