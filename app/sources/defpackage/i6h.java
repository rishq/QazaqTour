package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class i6h extends eos implements dfh, wfh {
    public i6h() {
        super(beh.k);
    }

    @Override // defpackage.dos
    public final cfh B() {
        return E().d;
    }

    public abstract l6h E();

    @Override // defpackage.dos
    public final Object F() {
        return E().f;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return y9a.b;
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return y9a.b;
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        return E().getVisibility();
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
        E().getClass();
        return h6l.FINAL;
    }

    @Override // defpackage.dos
    public final boolean p() {
        return E().p();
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
