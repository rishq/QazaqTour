package defpackage;

import java.lang.reflect.Executable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class z5h extends u5h implements j4e, Function0, Function1, j3e, k3e, l3e, m3e, n3e, o3e, p3e, q3e, r3e, s3e, Function2, u3e, v3e, w3e, y3e, a4e, c4e, d4e, e4e, f4e, g4e, aeh, gos {
    public final xvh g;
    public final xvh h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5h(cfh cfhVar, Executable executable, Object obj, beh behVar) {
        super(cfhVar, executable, obj, behVar);
        cfhVar.getClass();
        behVar.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.g = myh.a(f2iVar, new y5h(this, cfhVar, (byte) 0));
        this.h = myh.a(f2iVar, new e6(this, (byte) 29));
    }

    public abstract boolean D();

    public abstract Type[] E();

    public abstract TypeVariable[] H();

    public abstract Class[] I();

    @Override // defpackage.f4e
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    public final boolean equals(Object obj) {
        gos gosVarB = xa20.b(obj);
        return gosVarB != null && Intrinsics.f(this.d, gosVarB.B()) && Intrinsics.f(getName(), gosVarB.getName()) && Intrinsics.f(getSignature(), gosVarB.getSignature()) && Intrinsics.f(this.f, gosVarB.F());
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return oie.v(this.d, getSignature());
    }

    @Override // defpackage.j4e
    public final int getArity() {
        yw3 yw3VarV = v();
        yw3VarV.getClass();
        return yw3VarV.a().size();
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return (List) this.g.getValue();
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return (List) this.h.getValue();
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (this.d.hashCode() * 31)) * 31);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // defpackage.dfh
    public final boolean isExternal() {
        return Modifier.isNative(this.e.getModifiers());
    }

    @Override // defpackage.dfh
    public final boolean isInfix() {
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return call(obj, obj2, obj3, obj4, obj5, obj6);
    }

    public final String toString() {
        return e3o.E(this);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return call(obj, obj2, obj3, obj4, obj5);
    }
}
