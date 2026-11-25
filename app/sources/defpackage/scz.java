package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class scz extends yk6 {
    public long h;
    public Long i;
    public ol0 j;
    public b9m k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ tcz n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public scz(tcz tczVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = tczVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.b(0L, null, null, null, null, false, null, this);
    }
}
