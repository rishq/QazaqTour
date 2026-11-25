package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rp3 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ jy9 c;
    public final /* synthetic */ cpy d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ o7l f;
    public final /* synthetic */ xp3 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ e9g j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ short n;
    public final /* synthetic */ cpy o;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rp3(jy9 jy9Var, bpy bpyVar, cpy cpyVar, Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z, boolean z2, e9g e9gVar, int i, int i2, int i3, int i4) {
        this.c = jy9Var;
        this.o = bpyVar;
        this.d = cpyVar;
        this.e = function0;
        this.f = o7lVar;
        this.g = xp3Var;
        this.h = z;
        this.i = z2;
        this.j = e9gVar;
        this.k = i;
        this.l = i2;
        this.m = i3;
        this.n = i4;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                jy9 jy9Var = this.c;
                cpy cpyVar = this.d;
                Function0 function0 = this.e;
                o7l o7lVar = this.f;
                xp3 xp3Var = this.g;
                boolean z = this.h;
                boolean z2 = this.i;
                e9g e9gVar = this.j;
                boolean z3 = this.k;
                int i2 = this.l;
                short s = this.n;
                jy9Var.z((bpy) this.o, cpyVar, function0, o7lVar, xp3Var, z, z2, e9gVar, z3 ? 1 : 0, i2, (rk5) obj, iI0, s);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                jy9 jy9Var2 = this.c;
                cpy cpyVar2 = this.d;
                cpy cpyVar3 = this.o;
                Function0 function1 = this.e;
                o7l o7lVar2 = this.f;
                xp3 xp3Var2 = this.g;
                boolean z4 = this.h;
                boolean z5 = this.i;
                e9g e9gVar2 = this.j;
                boolean z6 = this.k;
                int i3 = this.l;
                short s2 = this.n;
                jy9Var2.B(cpyVar2, cpyVar3, function1, o7lVar2, xp3Var2, z4, z5, e9gVar2, z6 ? 1 : 0, i3, (rk5) obj, iI1, s2);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rp3(jy9 jy9Var, cpy cpyVar, cpy cpyVar2, Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z, boolean z2, e9g e9gVar, int i, int i2, int i3, int i4) {
        this.c = jy9Var;
        this.d = cpyVar;
        this.o = cpyVar2;
        this.e = function0;
        this.f = o7lVar;
        this.g = xp3Var;
        this.h = z;
        this.i = z2;
        this.j = e9gVar;
        this.k = i;
        this.l = i2;
        this.m = i3;
        this.n = i4;
    }
}
