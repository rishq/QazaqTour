package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qi00 extends yk6 {
    public gi00 h;
    public lvw i;
    public String j;
    public lvw k;
    public lvw l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ti00 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi00(ti00 ti00Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = ti00Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.a(null, null, this);
    }
}
