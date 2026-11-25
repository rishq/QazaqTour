package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class x5h extends z5h {
    public final xvh i;
    public final xvh j;
    public final xvh k;
    public final xvh l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5h(cfh cfhVar, Constructor constructor, Object obj) {
        super(cfhVar, constructor, obj, beh.k);
        cfhVar.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.i = myh.a(f2iVar, new v5h(this, (byte) 0));
        this.j = myh.a(f2iVar, new w5h(cfhVar, (byte) 0));
        this.k = myh.a(f2iVar, new v5h(this, (byte) 1));
        this.l = myh.a(f2iVar, new v5h(this, (byte) 2));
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
        return (TypeVariable[]) this.i.getValue();
    }

    @Override // defpackage.z5h
    public final Class[] I() {
        Class<?>[] parameterTypes = J().getParameterTypes();
        parameterTypes.getClass();
        return parameterTypes;
    }

    public final Constructor J() {
        Member member = this.e;
        member.getClass();
        return (Constructor) member;
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return (List) this.k.getValue();
    }

    @Override // defpackage.aeh
    public final String getName() {
        return "<init>";
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return (fgh) this.j.getValue();
    }

    @Override // defpackage.gos
    public final String getSignature() {
        return bti.U(J());
    }

    @Override // defpackage.dfh
    public final boolean isOperator() {
        return false;
    }

    @Override // defpackage.u5h, defpackage.dos
    public final h6l k() {
        return h6l.FINAL;
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return (yw3) this.l.getValue();
    }

    @Override // defpackage.dos
    public final yw3 x() {
        return null;
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        if (Intrinsics.f(behVar, beh.k)) {
            return new x5h(cfhVar, J(), hw3.NO_RECEIVER);
        }
        bwm.s(this, "Constructors cannot have fake overrides: ");
        return null;
    }
}
