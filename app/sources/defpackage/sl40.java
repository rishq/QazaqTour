package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class sl40 {
    public final int a;
    public final int b;
    public final o160 c;
    public final o160 d;
    public final o160 e;
    public final o160 f;
    public final o160 g;
    public final short h;
    public final l260 i;
    public final t160 j;

    static {
        new sl40(new bl40());
        int i = vi50.a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
    }

    public sl40(bl40 bl40Var) {
        this.a = bl40Var.a;
        this.b = bl40Var.b;
        this.c = bl40Var.c;
        this.d = bl40Var.d;
        this.e = bl40Var.e;
        this.f = bl40Var.f;
        mk40 mk40Var = mk40.a;
        this.g = bl40Var.g;
        this.h = bl40Var.h;
        this.i = l260.a(bl40Var.i);
        Object[] array = bl40Var.j.toArray();
        this.j = t160.u(array.length, array);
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
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        sl40 sl40Var = (sl40) obj;
        if (this.a != sl40Var.a || this.b != sl40Var.b || !this.c.equals(sl40Var.c) || !this.d.equals(sl40Var.d) || !this.e.equals(sl40Var.e) || !this.f.equals(sl40Var.f)) {
            return false;
        }
        mk40 mk40Var = mk40.a;
        if (mk40Var.equals(mk40Var) && this.g.equals(sl40Var.g) && this.h == sl40Var.h) {
            return fo40.c(sl40Var.i, this.i) && this.j.equals(sl40Var.j);
        }
        return false;
    }

    public int hashCode() {
        return this.j.hashCode() + ((this.i.hashCode() + ((((this.g.hashCode() + ((((this.f.hashCode() + ((((((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((((1871669920 + this.a) * 31) + this.b) * 31)) * 31)) * 961)) * 961) + Integer.MAX_VALUE) * 31) + Integer.MAX_VALUE) * 31)) * 31) + 29791) * 31)) * 31) + this.h) * 887503681)) * 31);
    }
}
