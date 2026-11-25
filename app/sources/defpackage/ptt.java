package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ptt extends yk6 {
    public wzs h;
    public j4h i;
    public ert j;
    public wf9 k;
    public ckt l;
    public boolean m;
    public boolean n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ stt q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptt(stt sttVar, yk6 yk6Var) {
        super(yk6Var);
        this.q = sttVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.C6(null, null, null, null, false, null, false, null, this);
    }
}
