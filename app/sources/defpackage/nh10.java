package defpackage;

import ch.qos.logback.classic.Level;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nh10 extends yk6 {
    public String h;
    public ch10 i;
    public igu j;
    public JSONObject k;
    public /* synthetic */ Object l;
    public final /* synthetic */ igu m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh10(igu iguVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = iguVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        Object objJ = this.m.j(0L, 0L, null, null, null, this);
        return objJ == vo6.COROUTINE_SUSPENDED ? objJ : new gct(objJ);
    }
}
