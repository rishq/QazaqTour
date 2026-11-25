package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pnc {
    public final e6x a;
    public final g1s b;

    public pnc() {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(aaaVar);
        this.a = e6xVarO;
        this.b = oo3.s(e6xVarO);
    }

    public final void a(npc npcVar) {
        e6x e6xVar;
        Object value;
        npcVar.getClass();
        do {
            e6xVar = this.a;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, sjk.i((Map) value, new Pair(Long.valueOf(npcVar.i), npcVar))));
    }
}
