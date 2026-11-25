package defpackage;

import ch.qos.logback.classic.Level;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oh10 extends yk6 {
    public ch10 h;
    public igu i;
    public JSONObject j;
    public /* synthetic */ Object k;
    public final /* synthetic */ igu l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh10(igu iguVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = iguVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        Object objK = this.l.k(0L, 0L, null, null, this);
        return objK == vo6.COROUTINE_SUSPENDED ? objK : new gct(objK);
    }
}
