package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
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
public final class w49 extends t49 implements j4e, Function0, Function1, j3e, k3e, l3e, m3e, n3e, o3e, p3e, q3e, r3e, s3e, Function2, u3e, v3e, w3e, y3e, a4e, c4e, d4e, e4e, f4e, g4e, aeh, gos {
    public static final /* synthetic */ dgh[] o = {new lkr(w49.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0)};
    public final cfh i;
    public final String j;
    public final Object k;
    public final mos l;
    public final xvh m;
    public final xvh n;

    public w49(cfh cfhVar, String str, String str2, q4e q4eVar, Object obj, beh behVar) {
        super(behVar);
        this.i = cfhVar;
        this.j = str2;
        this.k = obj;
        this.l = oo3.N(q4eVar, new x5(this, str, (byte) 18));
        f2i f2iVar = f2i.PUBLICATION;
        this.m = myh.a(f2iVar, new v49(this, (byte) 0));
        this.n = myh.a(f2iVar, new v49(this, (byte) 1));
    }

    @Override // defpackage.dos
    public final cfh B() {
        return this.i;
    }

    @Override // defpackage.dos
    public final Object F() {
        return this.k;
    }

    @Override // defpackage.t49
    public final b69 H() {
        vmh returnType = I().getReturnType();
        returnType.getClass();
        return new b69(returnType, new v49(this, (byte) 2), false);
    }

    public final px3 J(Constructor constructor, q4e q4eVar, boolean z) {
        if (!z) {
            q4eVar.getClass();
            zm4 zm4Var = q4eVar instanceof zm4 ? (zm4) q4eVar : null;
            if (zm4Var != null && !a79.e(zm4Var.getVisibility())) {
                x9l x9lVarB0 = zm4Var.B0();
                x9lVarB0.getClass();
                if (!lmg.a(x9lVarB0) && !w69.o(zm4Var.B0())) {
                    List listX = zm4Var.x();
                    listX.getClass();
                    List list = listX;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            vmh type = ((lc20) it.next()).getType();
                            type.getClass();
                            if (mwr.O(type)) {
                                return fos.H(this) ? new zw3(constructor, fos.y(this), d0f.y0(constructor)) : new ax3(constructor, d0f.y0(constructor));
                            }
                        }
                    }
                }
            }
        }
        return fos.H(this) ? new bx3(constructor, fos.y(this)) : new cx3(constructor);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    public final gx3 K(Method method, boolean z) {
        Object objY;
        if (!fos.H(this)) {
            return new ox3((byte) 2, 6, method, false);
        }
        e3s e3sVarA = I().A();
        if (e3sVarA != null) {
            vmh type = ((awh) e3sVarA).getType();
            int i = lmg.a;
            do4 do4VarC = type.c0().C();
            if (do4VarC != null ? lmg.a(do4VarC) : false) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                Class cls = (Class) w52.x(parameterTypes);
                if (cls == null || !cls.isInterface()) {
                    objY = fos.y(this);
                } else {
                    objY = this.k;
                }
            } else {
                objY = fos.y(this);
            }
        } else {
            objY = fos.y(this);
        }
        return new nx3(method, z, objY);
    }

    @Override // defpackage.t49
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final q4e I() {
        dgh dghVar = o[0];
        Object objInvoke = this.l.invoke();
        objInvoke.getClass();
        return (q4e) objInvoke;
    }

    @Override // defpackage.f4e
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    public final boolean equals(Object obj) {
        gos gosVarB = xa20.b(obj);
        return gosVarB != null && Intrinsics.f(this.i, gosVarB.B()) && Intrinsics.f(getName(), gosVarB.getName()) && Intrinsics.f(this.j, gosVarB.getSignature()) && Intrinsics.f(this.k, gosVarB.F());
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return oie.v(this.i, this.j);
    }

    @Override // defpackage.j4e
    public final int getArity() {
        yw3 yw3VarV = v();
        yw3VarV.getClass();
        return yw3VarV.a().size();
    }

    @Override // defpackage.aeh
    public final String getName() {
        String strB = ((fh8) I()).getName().b();
        strB.getClass();
        return strB;
    }

    @Override // defpackage.gos
    public final String getSignature() {
        return this.j;
    }

    public final int hashCode() {
        return this.j.hashCode() + ((getName().hashCode() + (this.i.hashCode() * 31)) * 31);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // defpackage.dfh
    public final boolean isExternal() {
        return this.b.g || I().isExternal();
    }

    @Override // defpackage.dfh
    public final boolean isInfix() {
        return this.b.i || I().isInfix();
    }

    @Override // defpackage.dfh
    public final boolean isInline() {
        return this.b.j || I().isInline();
    }

    @Override // defpackage.dfh
    public final boolean isOperator() {
        return this.b.h || I().isOperator();
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return I().isSuspend();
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
        return (yw3) this.m.getValue();
    }

    @Override // defpackage.dos
    public final yw3 x() {
        return (yw3) this.n.getValue();
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new w49(cfhVar, I(), behVar);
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w49(cfh cfhVar, String str, String str2, Object obj) {
        this(cfhVar, str, str2, null, obj, beh.k);
        str.getClass();
        str2.getClass();
    }

    public /* synthetic */ w49(cfh cfhVar, q4e q4eVar) {
        this(cfhVar, q4eVar, beh.k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public w49(cfh cfhVar, q4e q4eVar, beh behVar) {
        cfhVar.getClass();
        q4eVar.getClass();
        behVar.getClass();
        String strB = ((fh8) q4eVar).getName().b();
        strB.getClass();
        this(cfhVar, strB, peu.c(q4eVar).t(), q4eVar, hw3.NO_RECEIVER, behVar);
    }
}
