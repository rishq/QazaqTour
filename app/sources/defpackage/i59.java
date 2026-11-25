package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class i59 extends t49 implements dfh, wfh {
    public i59() {
        super(beh.k);
    }

    @Override // defpackage.dos
    public final cfh B() {
        return K().i;
    }

    @Override // defpackage.dos
    public final Object F() {
        return K().l;
    }

    public abstract akr J();

    public abstract w59 K();

    @Override // defpackage.dfh
    public final boolean isExternal() {
        return J().h;
    }

    @Override // defpackage.dfh
    public final boolean isInfix() {
        J().getClass();
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isInline() {
        return J().k;
    }

    @Override // defpackage.dfh
    public final boolean isOperator() {
        J().getClass();
        return false;
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        J().getClass();
        return false;
    }

    @Override // defpackage.dos
    public final yw3 x() {
        return null;
    }
}
