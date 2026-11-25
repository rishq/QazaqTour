package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wvj extends yk6 {
    public e6x h;
    public Object i;
    public hxj j;
    public /* synthetic */ Object k;
    public final /* synthetic */ gxj l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wvj(gxj gxjVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = gxjVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.D6(this);
    }
}
