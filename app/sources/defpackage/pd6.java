package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pd6 extends yk6 {
    public vei h;
    public vei i;
    public apy j;
    public yoy k;
    public apy l;
    public bpy m;
    public uoy n;
    public vei o;
    public /* synthetic */ Object p;
    public final /* synthetic */ re6 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd6(re6 re6Var, yk6 yk6Var) {
        super(yk6Var);
        this.q = re6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.D6(null, this);
    }
}
