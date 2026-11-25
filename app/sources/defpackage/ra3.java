package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ra3 extends yk6 {
    public /* synthetic */ Object h;
    public int i;

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        Object objX = doj.x(null, null, null, this);
        return objX == vo6.COROUTINE_SUSPENDED ? objX : new gct(objX);
    }
}
