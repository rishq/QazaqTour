package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class k59 extends i59 implements xfh {
    public static final /* synthetic */ dgh[] k = {new lkr(k59.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0)};
    public final mos i = oo3.N(null, new j59(this, 0));
    public final xvh j = myh.a(f2i.PUBLICATION, new j59(this, 1));

    @Override // defpackage.t49
    public final b69 H() {
        fgh returnType = K().getReturnType();
        returnType.getClass();
        return (b69) returnType;
    }

    @Override // defpackage.t49
    public final fw3 I() {
        dgh dghVar = k[0];
        Object objInvoke = this.i.invoke();
        objInvoke.getClass();
        return (hkr) objInvoke;
    }

    @Override // defpackage.i59
    public final akr J() {
        dgh dghVar = k[0];
        Object objInvoke = this.i.invoke();
        objInvoke.getClass();
        return (hkr) objInvoke;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k59) && Intrinsics.f(K(), ((k59) obj).K());
    }

    @Override // defpackage.aeh
    public final String getName() {
        return u.o(new StringBuilder("<get-"), K().j, '>');
    }

    public final int hashCode() {
        return K().hashCode();
    }

    public final String toString() {
        return "getter of " + K();
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return (yw3) this.j.getValue();
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        throw new IllegalStateException("Property accessors can only be copied by copying the corresponding property");
    }
}
