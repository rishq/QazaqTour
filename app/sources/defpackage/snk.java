package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class snk extends yk6 {
    public lvw h;
    public String i;
    public lvw j;
    public lvw k;
    public /* synthetic */ Object l;
    public final /* synthetic */ xnk m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public snk(xnk xnkVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = xnkVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.G(null, this);
    }
}
