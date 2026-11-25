package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class slh extends plh implements j4e, Function0, Function1, j3e, k3e, l3e, m3e, n3e, o3e, p3e, q3e, r3e, s3e, Function2, u3e, v3e, w3e, y3e, a4e, c4e, d4e, e4e, f4e, g4e, aeh, gos {
    public final cfh d;
    public final String e;
    public final Object f;
    public final xvh g;
    public final xvh h;
    public final xvh i;
    public final xvh j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public slh(cfh cfhVar, String str, Object obj, beh behVar) {
        super(behVar);
        cfhVar.getClass();
        str.getClass();
        behVar.getClass();
        this.d = cfhVar;
        this.e = str;
        this.f = obj;
        f2i f2iVar = f2i.PUBLICATION;
        this.g = myh.a(f2iVar, new rlh(this, (byte) 0));
        this.h = myh.a(f2iVar, new rlh(this, (byte) 1));
        this.i = myh.a(f2iVar, new rlh(this, (byte) 2));
        this.j = myh.a(f2iVar, new rlh(this, (byte) 3));
    }

    @Override // defpackage.dos
    public final cfh B() {
        return this.d;
    }

    public final px3 E(Constructor constructor, boolean z) {
        if (!z && (this instanceof qlh)) {
            qlh qlhVar = (qlh) this;
            if (qlhVar.getVisibility() != sgh.PRIVATE) {
                ym4 ym4Var = qlhVar.d;
                ym4Var.getClass();
                if (!((ceh) ym4Var).m()) {
                    List parameters = qlhVar.getParameters();
                    if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                        Iterator it = parameters.iterator();
                        while (it.hasNext()) {
                            ceh cehVarE = kf60.E(((vfh) it.next()).getType());
                            if (cehVarE.z() && !cehVarE.equals(tos.a.b(gct.class))) {
                                return fos.H(this) ? new zw3(constructor, fos.y(this), d0f.y0(constructor)) : new ax3(constructor, d0f.y0(constructor));
                            }
                        }
                    }
                }
            }
        }
        return fos.H(this) ? new bx3(constructor, fos.y(this)) : new cx3(constructor);
    }

    @Override // defpackage.dos
    public final Object F() {
        return this.f;
    }

    public final gx3 H(Method method, boolean z) {
        if (!fos.H(this)) {
            return new ox3((byte) 2, 6, method, false);
        }
        cfh cfhVar = this.d;
        if (cfhVar instanceof tfh) {
            return new nx3(method, z, fos.y(this));
        }
        StringBuilder sb = new StringBuilder("Only top-level functions are supported for now: ");
        sb.append(cfhVar);
        ktg.m(sb, getName(), this.e);
        return null;
    }

    public List I() {
        return y9a.b;
    }

    public nkh J() {
        return null;
    }

    public abstract och K();

    public a410 L() {
        cfh cfhVar = this.d;
        cfhVar.getClass();
        return ((geh) ((ieh) cfhVar).d.getValue()).d();
    }

    public abstract List M();

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return (List) this.g.getValue();
    }

    @Override // defpackage.f4e
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    public final boolean equals(Object obj) {
        gos gosVarB = xa20.b(obj);
        return gosVarB != null && Intrinsics.f(this.d, gosVarB.B()) && Intrinsics.f(getName(), gosVarB.getName()) && Intrinsics.f(this.e, gosVarB.getSignature()) && Intrinsics.f(this.f, gosVarB.F());
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return oie.v(this.d, this.e);
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        Member memberB = v().b();
        AnnotatedElement annotatedElement = memberB instanceof AnnotatedElement ? (AnnotatedElement) memberB : null;
        if (annotatedElement == null) {
            return y9a.b;
        }
        Annotation[] annotations = annotatedElement.getAnnotations();
        annotations.getClass();
        return xa20.t(w52.X(annotations));
    }

    @Override // defpackage.j4e
    public final int getArity() {
        yw3 yw3VarV = v();
        yw3VarV.getClass();
        return yw3VarV.a().size();
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return (List) this.h.getValue();
    }

    @Override // defpackage.gos
    public final String getSignature() {
        return this.e;
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return L().a;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((getName().hashCode() + (this.d.hashCode() * 31)) * 31);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return call(obj, obj2, obj3, obj4, obj5, obj6);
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
