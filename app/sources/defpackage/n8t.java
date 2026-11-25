package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n8t extends yk6 {
    public String h;
    public kpc i;
    public lvw j;
    public String k;
    public lvw l;
    public lvw m;
    public /* synthetic */ Object n;
    public final /* synthetic */ k3l o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8t(k3l k3lVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = k3lVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.n = obj;
        this.p |= Level.ALL_INT;
        Object objF = this.o.F(null, null, null, this);
        return objF == vo6.COROUTINE_SUSPENDED ? objF : new gct(objF);
    }
}
