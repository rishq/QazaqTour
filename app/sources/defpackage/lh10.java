package defpackage;

import ch.qos.logback.classic.Level;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lh10 extends yk6 {
    public String h;
    public JSONArray i;
    public String j;
    public igu k;
    public JSONObject l;
    public /* synthetic */ Object m;
    public final /* synthetic */ igu n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh10(igu iguVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = iguVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        Object objH = this.n.h(0L, 0L, 0L, null, null, null, null, null, this);
        return objH == vo6.COROUTINE_SUSPENDED ? objH : new gct(objH);
    }
}
