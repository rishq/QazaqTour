package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class l6h extends u5h implements zfh, ios {
    public final xvh g;
    public final xvh h;
    public final xvh i;
    public final xvh j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6h(cfh cfhVar, Field field, Object obj, beh behVar) {
        super(cfhVar, field, obj, behVar);
        cfhVar.getClass();
        behVar.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.g = myh.a(f2iVar, new h6h(this, (byte) 0));
        this.h = myh.a(f2iVar, new h6h(this, (byte) 1));
        this.i = myh.a(f2iVar, new h6h(this, (byte) 2));
        this.j = myh.a(f2iVar, new h6h(this, (byte) 3));
    }

    @Override // defpackage.zfh, defpackage.dgh
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final k6h getGetter() {
        return (k6h) this.j.getValue();
    }

    public final Field H() {
        Member member = this.e;
        member.getClass();
        return (Field) member;
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return (List) this.g.getValue();
    }

    public final boolean equals(Object obj) {
        ios iosVarC = xa20.c(obj);
        return iosVarC != null && Intrinsics.f(this.d, iosVarC.B()) && Intrinsics.f(getName(), iosVarC.getName()) && getSignature().equals(iosVarC.getSignature()) && Intrinsics.f(this.f, iosVarC.F());
    }

    @Override // defpackage.klh
    public final GenericDeclaration findJavaDeclaration() {
        return oie.v(this.d, getSignature());
    }

    @Override // defpackage.zfh
    public final Object get() {
        return getGetter().call(new Object[0]);
    }

    @Override // defpackage.zfh
    public final Object getDelegate() {
        return null;
    }

    @Override // defpackage.aeh
    public final String getName() {
        String name = H().getName();
        name.getClass();
        return name;
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return (List) this.h.getValue();
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return (fgh) this.i.getValue();
    }

    @Override // defpackage.ios
    public final String getSignature() {
        return bti.V(H());
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return y9a.b;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (this.d.hashCode() * 31)) * 31);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }

    @Override // defpackage.dgh
    public final boolean isConst() {
        if (Modifier.isFinal(H().getModifiers()) && Modifier.isStatic(H().getModifiers())) {
            return H().getType().isPrimitive() || Intrinsics.f(H().getType(), String.class);
        }
        return false;
    }

    @Override // defpackage.dgh
    public final boolean isLateinit() {
        return false;
    }

    @Override // defpackage.u5h, defpackage.dos
    public final h6l k() {
        return h6l.FINAL;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        e3o.m(sb, this);
        sb.append(this instanceof ofh ? "var " : "val ");
        e3o.o(sb, this);
        e3o.n(getName(), sb);
        sb.append(": ");
        sb.append(e3o.H(getReturnType(), false));
        return sb.toString();
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return getGetter().v();
    }

    @Override // defpackage.ios
    public final Field w() {
        return H();
    }

    @Override // defpackage.dos
    public final yw3 x() {
        getGetter().getClass();
        return null;
    }

    @Override // defpackage.dos
    public dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new l6h(cfhVar, H(), this.f, behVar);
    }
}
