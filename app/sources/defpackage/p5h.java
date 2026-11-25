package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class p5h extends eos implements yfh {
    public final /* synthetic */ r5h d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5h(r5h r5hVar) {
        super(beh.k);
        this.d = r5hVar;
    }

    @Override // defpackage.dos
    public final cfh B() {
        return this.d.d;
    }

    @Override // defpackage.dos
    public final Object F() {
        return null;
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return y9a.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p5h) {
            return this.d.equals(((p5h) obj).d);
        }
        return false;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return y9a.b;
    }

    @Override // defpackage.aeh
    public final String getName() {
        return "<get-entries>";
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return y9a.b;
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return this.d.getReturnType();
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return y9a.b;
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        return sgh.PUBLIC;
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.d.e;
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

    @Override // defpackage.dos
    public final boolean p() {
        return false;
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.d;
    }

    public final String toString() {
        return "getter of " + this.d;
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return this.d.g;
    }

    @Override // defpackage.dos
    public final yw3 x() {
        return null;
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        throw new IllegalStateException("Property accessors can only be copied by copying the corresponding property");
    }
}
