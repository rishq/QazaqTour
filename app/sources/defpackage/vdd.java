package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vdd extends yk6 {
    public Throwable h;
    public /* synthetic */ Object i;
    public int j;

    public vdd(yk6 yk6Var) {
        super(yk6Var);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.j |= Level.ALL_INT;
        return cn1.T(null, null, null, this);
    }
}
