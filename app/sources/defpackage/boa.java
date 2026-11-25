package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class boa extends yk6 {
    public hoa h;
    public htw i;
    public yg5 j;
    public rcg k;
    public Object l;
    public dbo m;
    public lxa n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ hoa q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public boa(hoa hoaVar, yk6 yk6Var) {
        super(yk6Var);
        this.q = hoaVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.b(null, null, null, null, null, null, this);
    }
}
