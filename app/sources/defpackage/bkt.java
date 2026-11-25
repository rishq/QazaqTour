package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bkt {
    public final e6x a;
    public final g1s b;

    public bkt(to6 to6Var) {
        to6Var.getClass();
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(aaaVar);
        this.a = e6xVarO;
        this.b = oo3.s(e6xVarO);
        uq50.O(new ced(j740.v(new akt(e6xVarO.j(), (byte) 0)), new egt(this, null, (byte) 2), (byte) 2), to6Var);
    }

    public final void a(long j, boolean z) {
        e6x e6xVar;
        Object value;
        Map map;
        ckt cktVar;
        do {
            e6xVar = this.a;
            value = e6xVar.getValue();
            map = (Map) value;
            cktVar = (ckt) map.get(Long.valueOf(j));
            if (cktVar == null) {
                cktVar = new ckt((rrt) null, 3);
            }
        } while (!e6xVar.k(value, sjk.i(map, new Pair(Long.valueOf(j), new ckt(cktVar.a, z)))));
    }
}
