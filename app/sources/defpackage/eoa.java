package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eoa extends yk6 {
    public hoa h;
    public yg5 i;
    public rcg j;
    public Object k;
    public dbo l;
    public lxa m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ hoa p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eoa(hoa hoaVar, yk6 yk6Var) {
        super(yk6Var);
        this.p = hoaVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.d(null, null, null, null, null, this);
    }
}
