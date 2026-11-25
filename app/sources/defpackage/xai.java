package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xai implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ float c;
    public final /* synthetic */ tfg d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;
    public final /* synthetic */ float g;
    public final /* synthetic */ float h;
    public final /* synthetic */ jai i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ y3e l;

    public /* synthetic */ xai(float f, tfg tfgVar, long j, int i, float f2, float f3, jai jaiVar, long j2, long j3, y3e y3eVar) {
        this.c = f;
        this.d = tfgVar;
        this.e = j;
        this.f = i;
        this.g = f2;
        this.h = f3;
        this.i = jaiVar;
        this.j = j2;
        this.k = j3;
        this.l = y3eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        Object[] objArr = 0;
        switch (this.b) {
            case 0:
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                y3e y3eVar = this.l;
                tfg tfgVar = this.d;
                int i = y3eVar != null ? ((znk) fhxVar.j(dbi.Detail, new gh5(true, -674623921, new zai(y3eVar, tfgVar, objArr == true ? 1 : 0))).get(0)).S(e96.b(0, 0, 0, 0, 15)).c : 0;
                long j = b96Var.a;
                return ook.w0(fhxVar, b96.h(j), b96.g(j), new nwh((Object) b96Var, (Object) ((znk) fhxVar.j(dbi.Final, new gh5(true, 953595420, new xai(this.c, tfgVar, this.e, Math.min(b96.g(j) - i, this.f), this.g, this.h, this.i, this.j, this.k, y3eVar))).get(0)).S(b96.a(b96Var.a, 0, 0, 0, 0, 11)), (byte) 3));
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    ss4.m.o(this.c, this.d, this.e, this.f, this.g, this.h, this.i.f, this.j, this.k, this.l, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ xai(y3e y3eVar, int i, tfg tfgVar, float f, long j, float f2, float f3, jai jaiVar, long j2, long j3) {
        this.l = y3eVar;
        this.f = i;
        this.d = tfgVar;
        this.c = f;
        this.e = j;
        this.g = f2;
        this.h = f3;
        this.i = jaiVar;
        this.j = j2;
        this.k = j3;
    }
}
