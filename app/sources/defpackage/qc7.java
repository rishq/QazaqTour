package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qc7 implements rc7 {
    public final x8g a;
    public final tfg b;

    public qc7(x8g x8gVar, tfg tfgVar) {
        mc7 mc7Var = mc7.a;
        x8gVar.getClass();
        this.a = x8gVar;
        this.b = tfgVar;
    }

    @Override // defpackage.ed7
    public final x8g a() {
        return this.a;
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
        if (!(obj instanceof qc7)) {
            return false;
        }
        qc7 qc7Var = (qc7) obj;
        bpy bpyVar = mc7.b;
        return bpyVar.equals(bpyVar) && Intrinsics.f(this.a, qc7Var.a) && this.b.equals(qc7Var.b);
    }

    @Override // defpackage.ed7
    public final cpy getText() {
        return mc7.b;
    }

    public final int hashCode() {
        mc7 mc7Var = mc7.a;
        return this.b.b.hashCode() + ((this.a.hashCode() + (Integer.hashCode(R.string.custom_routes_menu_handle_reverse_direction) * 31)) * 31);
    }

    public final String toString() {
        return "SubMenuParent(text=" + mc7.b + ", leadingIcon=" + this.a + ", children=" + this.b + ")";
    }
}
