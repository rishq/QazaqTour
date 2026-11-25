package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class f6h extends z5h {
    public final xvh i;
    public final xvh j;
    public final xvh k;
    public final xvh l;
    public final xvh m;
    public final xvh n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6h(cfh cfhVar, Method method, Object obj, beh behVar) {
        super(cfhVar, method, obj, behVar);
        cfhVar.getClass();
        behVar.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.i = myh.a(f2iVar, new d6h(this, (byte) 0));
        this.j = myh.a(f2iVar, new y5h(behVar, this, (byte) 1));
        this.k = myh.a(f2iVar, new e64(this, cfhVar, behVar, (byte) 4));
        this.l = myh.a(f2iVar, new sog(0, J(), ml6.class, "isJavaMethodAnOperator", "isJavaMethodAnOperator(Ljava/lang/reflect/Method;)Z", 1, (byte) 17));
        this.m = myh.a(f2iVar, new d6h(this, (byte) 1));
        myh.a(f2iVar, new d6h(this, (byte) 2));
        this.n = myh.a(f2iVar, new d6h(this, (byte) 3));
    }

    @Override // defpackage.z5h
    public final boolean D() {
        return J().isVarArgs();
    }

    @Override // defpackage.z5h
    public final Type[] E() {
        Type[] genericParameterTypes = J().getGenericParameterTypes();
        genericParameterTypes.getClass();
        return genericParameterTypes;
    }

    @Override // defpackage.z5h
    public final TypeVariable[] H() {
        Object value = this.m.getValue();
        value.getClass();
        return (TypeVariable[]) value;
    }

    @Override // defpackage.z5h
    public final Class[] I() {
        Class<?>[] parameterTypes = J().getParameterTypes();
        parameterTypes.getClass();
        return parameterTypes;
    }

    public final Method J() {
        Member member = this.e;
        member.getClass();
        return (Method) member;
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        e6h e6hVar = (e6h) this.k.getValue();
        return e6hVar != null ? e6hVar.a : (List) this.i.getValue();
    }

    @Override // defpackage.aeh
    public final String getName() {
        String name = this.e.getName();
        name.getClass();
        return name;
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        e6h e6hVar = (e6h) this.k.getValue();
        return e6hVar != null ? e6hVar.b : (p3) this.j.getValue();
    }

    @Override // defpackage.gos
    public final String getSignature() {
        return bti.W(J());
    }

    @Override // defpackage.dfh
    public final boolean isOperator() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return (yw3) this.n.getValue();
    }

    @Override // defpackage.dos
    public final yw3 x() {
        return null;
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new f6h(cfhVar, J(), hw3.NO_RECEIVER, behVar);
    }
}
