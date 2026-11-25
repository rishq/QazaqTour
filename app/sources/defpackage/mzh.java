package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mzh implements ook {
    public final izh b;
    public final fhx c;
    public final jzh d;
    public final jgl e;

    public mzh(izh izhVar, fhx fhxVar) {
        this.b = izhVar;
        this.c = fhxVar;
        this.d = (jzh) izhVar.b.invoke();
        lug.a();
        this.e = new jgl();
    }

    @Override // defpackage.j39
    public final int C0(long j) {
        return this.c.C0(j);
    }

    @Override // defpackage.ook
    public final nok D0(int i, int i2, Map map, Function1 function1, Function1 function2) {
        return this.c.D0(i, i2, map, function1, function2);
    }

    @Override // defpackage.azg
    public final boolean H() {
        return this.c.H();
    }

    @Override // defpackage.j39
    public final long L0(long j) {
        return this.c.L0(j);
    }

    @Override // defpackage.j39
    public final int N(float f) {
        return this.c.N(f);
    }

    @Override // defpackage.j39
    public final float R(long j) {
        return this.c.R(j);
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
    public final List a(int i) {
        jgl jglVar = this.e;
        List list = (List) jglVar.b(i);
        if (list != null) {
            return list;
        }
        jzh jzhVar = this.d;
        Object objE = jzhVar.e(i);
        List listJ = this.c.j(objE, this.b.a(i, objE, jzhVar.c(i)));
        jglVar.i(i, listJ);
        return listJ;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.c.b();
    }

    @Override // defpackage.ook
    public final nok f0(int i, int i2, Map map, Function1 function1) {
        return this.c.f0(i, i2, map, function1);
    }

    @Override // defpackage.azg
    public final huh getLayoutDirection() {
        return this.c.getLayoutDirection();
    }

    @Override // defpackage.j39
    public final long o(float f) {
        return this.c.o(f);
    }

    @Override // defpackage.j39
    public final long p(long j) {
        return this.c.p(j);
    }

    @Override // defpackage.j39
    public final float p0(int i) {
        return this.c.p0(i);
    }

    @Override // defpackage.j39
    public final float q0(float f) {
        return this.c.q0(f);
    }

    @Override // defpackage.j39
    public final float t(long j) {
        return this.c.t(j);
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.c.u0();
    }

    @Override // defpackage.j39
    public final float x0(float f) {
        return this.c.x0(f);
    }

    @Override // defpackage.j39
    public final long z(float f) {
        return this.c.z(f);
    }
}
