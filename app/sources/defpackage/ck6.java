package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ck6 implements ak6 {
    public final tfg a;
    public final cpy b;
    public final jk6 c;
    public final ik6 d;
    public final x8g e;

    public ck6(tfg tfgVar, bpy bpyVar, x8g x8gVar) {
        mc7 mc7Var = mc7.a;
        jk6 jk6Var = jk6.Enabled;
        ik6 ik6Var = ik6.Tint;
        jk6Var.getClass();
        ik6Var.getClass();
        this.a = tfgVar;
        this.b = bpyVar;
        this.c = jk6Var;
        this.d = ik6Var;
        this.e = x8gVar;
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
        if (!(obj instanceof ck6)) {
            return false;
        }
        ck6 ck6Var = (ck6) obj;
        bpy bpyVar = mc7.b;
        return bpyVar.equals(bpyVar) && this.a.equals(ck6Var.a) && this.b.equals(ck6Var.b) && this.c == ck6Var.c && this.d == ck6Var.d && Intrinsics.f(this.e, ck6Var.e);
    }

    public final int hashCode() {
        mc7 mc7Var = mc7.a;
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + rr4.b(this.b, fbu.b(Integer.hashCode(R.string.custom_routes_menu_handle_reverse_direction) * 31, 31, this.a.b), 31)) * 31)) * 31;
        x8g x8gVar = this.e;
        return iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode());
    }

    public final String toString() {
        return "SubMenuSelectableItem(text=" + mc7.b + ", subMenuItems=" + this.a + ", backLabel=" + this.b + ", state=" + this.c + ", leadingIconStyle=" + this.d + ", leadingIcon=" + this.e + ")";
    }
}
