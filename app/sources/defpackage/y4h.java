package defpackage;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class y4h extends eos implements j4e, Function0, Function1, j3e, k3e, l3e, m3e, n3e, o3e, p3e, q3e, r3e, s3e, Function2, u3e, v3e, w3e, y3e, a4e, c4e, d4e, e4e, f4e, g4e, aeh, gos {
    public final ieh d;
    public final List e;
    public final xvh f;
    public final xvh g;
    public final xvh h;
    public final xvh i;
    public final xvh j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4h(ieh iehVar) {
        super(beh.k);
        iehVar.getClass();
        this.d = iehVar;
        Method[] declaredMethods = vbh.E(iehVar).getDeclaredMethods();
        declaredMethods.getClass();
        this.e = w52.P(declaredMethods, new lff((byte) 6));
        f2i f2iVar = f2i.PUBLICATION;
        this.f = myh.a(f2iVar, new w4h(this, (byte) 0));
        this.g = myh.a(f2iVar, new w4h(this, (byte) 1));
        this.h = myh.a(f2iVar, new w4h(this, (byte) 2));
        this.i = myh.a(f2iVar, new w4h(this, (byte) 3));
        this.j = myh.a(f2iVar, new w4h(this, (byte) 4));
    }

    @Override // defpackage.dos
    public final cfh B() {
        return this.d;
    }

    @Override // defpackage.dos
    public final Object F() {
        return null;
    }

    @Override // defpackage.f4e
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    public final boolean equals(Object obj) {
        gos gosVarB = xa20.b(obj);
        return gosVarB != null && Intrinsics.f(this.d, gosVarB.B()) && "<init>".equals(gosVarB.getName()) && Intrinsics.f(getSignature(), gosVarB.getSignature()) && Intrinsics.f(null, gosVarB.F());
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return oie.v(this.d, getSignature());
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return y9a.b;
    }

    @Override // defpackage.j4e
    public final int getArity() {
        return this.e.size();
    }

    @Override // defpackage.aeh
    public final String getName() {
        return "<init>";
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return (List) this.h.getValue();
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return (fgh) this.g.getValue();
    }

    @Override // defpackage.gos
    public final String getSignature() {
        return (String) this.f.getValue();
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return y9a.b;
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        int modifiers = vbh.E(this.d).getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return sgh.PUBLIC;
        }
        if (Modifier.isPrivate(modifiers)) {
            return sgh.PRIVATE;
        }
        return null;
    }

    public final int hashCode() {
        return getSignature().hashCode() + (((this.d.hashCode() * 31) + 1818100338) * 31);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // defpackage.dfh
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isInfix() {
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isOperator() {
        return false;
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.dos
    public final h6l k() {
        return h6l.FINAL;
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return call(obj, obj2, obj3, obj4, obj5, obj6);
    }

    @Override // defpackage.dos
    public final boolean p() {
        int modifiers = vbh.E(this.d).getModifiers();
        evd evdVar = xa20.a;
        return (Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers)) ? false : true;
    }

    public final String toString() {
        return e3o.E(this);
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return (yw3) this.i.getValue();
    }

    @Override // defpackage.dos
    public final yw3 x() {
        return (yw3) this.j.getValue();
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        if (Intrinsics.f(behVar, beh.k)) {
            return new y4h(this.d);
        }
        bwm.s(this, "Constructors cannot have fake overrides: ");
        return null;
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
