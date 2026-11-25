package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class txa extends vxa {
    public final d74 d;
    public final /* synthetic */ xxa e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public txa(xxa xxaVar, long j, d74 d74Var) {
        super(j);
        this.e = xxaVar;
        this.d = d74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.C(this.e, Unit.a);
    }

    @Override // defpackage.vxa
    public final String toString() {
        return super.toString() + this.d;
    }
}
