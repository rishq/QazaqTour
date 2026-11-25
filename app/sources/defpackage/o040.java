package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o040 {
    public final String a;
    public final vx30 b;
    public final ex30 c;
    public final b340 d;
    public final av30 e;

    static {
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        List list = Collections.EMPTY_LIST;
        ez30 ez30Var = ez30.a;
        new av30();
        b340 b340Var = b340.B;
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ o040(String str, av30 av30Var, vx30 vx30Var, ex30 ex30Var, b340 b340Var) {
        ez30 ez30Var = ez30.a;
        this.a = str;
        this.b = vx30Var;
        this.c = ex30Var;
        this.d = b340Var;
        this.e = av30Var;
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
        if (!(obj instanceof o040)) {
            return false;
        }
        o040 o040Var = (o040) obj;
        String str = o040Var.a;
        int i = vi50.a;
        if (!this.a.equals(str) || !this.e.equals(o040Var.e) || !Objects.equals(this.b, o040Var.b) || !this.c.equals(o040Var.c) || !Objects.equals(this.d, o040Var.d)) {
            return false;
        }
        ez30 ez30Var = ez30.a;
        return ez30Var.equals(ez30Var);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vx30 vx30Var = this.b;
        return (this.d.hashCode() + ((((this.c.hashCode() + ((iHashCode + (vx30Var != null ? vx30Var.hashCode() : 0)) * 31)) * 31) + Level.ALL_INT) * 31)) * 31;
    }
}
