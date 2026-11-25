package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ndf implements l7c, gls {
    public final r5x a;
    public boolean b;
    public ldf c;
    public int d = -1;
    public int e = -1;
    public float f = 0.0f;
    public String g;

    public ndf(r5x r5xVar) {
        this.a = r5xVar;
    }

    @Override // defpackage.gls
    public final w86 a() {
        ldf ldfVar = this.c;
        if (ldfVar != null) {
            return ldfVar;
        }
        ldf ldfVar2 = new ldf();
        this.c = ldfVar2;
        return ldfVar2;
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
    @Override // defpackage.l7c, defpackage.gls
    public final void apply() {
        this.c.X(this.b ? 1 : 0);
        int i = this.d;
        if (i != -1) {
            ldf ldfVar = this.c;
            if (i <= -1) {
                ldfVar.getClass();
                return;
            }
            ldfVar.u0 = -1.0f;
            ldfVar.v0 = i;
            ldfVar.w0 = -1;
            return;
        }
        int i2 = this.e;
        ldf ldfVar2 = this.c;
        if (i2 != -1) {
            if (i2 <= -1) {
                ldfVar2.getClass();
                return;
            }
            ldfVar2.u0 = -1.0f;
            ldfVar2.v0 = -1;
            ldfVar2.w0 = i2;
            return;
        }
        float f = this.f;
        if (f <= -1.0f) {
            ldfVar2.getClass();
            return;
        }
        ldfVar2.u0 = f;
        ldfVar2.v0 = -1;
        ldfVar2.w0 = -1;
    }

    @Override // defpackage.gls
    public final void b(w86 w86Var) {
        if (w86Var instanceof ldf) {
            this.c = (ldf) w86Var;
        } else {
            this.c = null;
        }
    }

    @Override // defpackage.gls
    public final l7c c() {
        return null;
    }

    @Override // defpackage.gls
    public final Object getKey() {
        return this.g;
    }
}
