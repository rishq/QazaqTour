package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tg40 {
    public Object a;
    public Object b;
    public int c;
    public long d;
    public boolean e;

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public tg40() {
        k740 k740Var = k740.b;
    }

    public final long a(int i, int i2) {
        eq30 eq30VarA = k740.b.a(i);
        if (eq30VarA.a != -1) {
            return eq30VarA.e[i2];
        }
        return -9223372036854775807L;
    }

    public final void b(Object obj, Object obj2, int i, long j, boolean z) {
        k740 k740Var = k740.b;
        this.a = obj;
        this.b = obj2;
        this.c = i;
        this.d = j;
        this.e = z;
    }

    public final void c(int i) {
        k740.b.a(i).getClass();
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
        if (obj == null || !tg40.class.equals(obj.getClass())) {
            return false;
        }
        tg40 tg40Var = (tg40) obj;
        Object obj2 = this.a;
        Object obj3 = tg40Var.a;
        int i = vi50.a;
        if (!Objects.equals(obj2, obj3) || !Objects.equals(this.b, tg40Var.b) || this.c != tg40Var.c || this.d != tg40Var.d || this.e != tg40Var.e) {
            return false;
        }
        k740 k740Var = k740.b;
        return k740Var.equals(k740Var);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.b;
        int iHashCode2 = ((((iHashCode + 217) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c;
        long j = this.d;
        return k740.b.hashCode() + (((((iHashCode2 * 31) + ((int) (j ^ (j >>> 32)))) * 961) + (this.e ? 1 : 0)) * 31);
    }
}
