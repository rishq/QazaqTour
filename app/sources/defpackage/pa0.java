package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pa0 extends yk6 {
    public va0 h;
    public nag i;
    public /* synthetic */ Object j;
    public final /* synthetic */ va0 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa0(va0 va0Var, yk6 yk6Var) {
        super(yk6Var);
        this.k = va0Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return va0.a(this.k, null, this);
    }
}
