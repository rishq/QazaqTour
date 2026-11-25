package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fdn {
    public final edn a;
    public final e6x b;
    public final LinkedHashMap c;
    public final m4w d;
    public final nfd e;

    static {
        o0p o0pVar = edn.d;
    }

    public fdn(edn ednVar, i710 i710Var, mr4 mr4Var) {
        i710Var.getClass();
        this.a = ednVar;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(aaaVar);
        this.b = e6xVarO;
        this.c = new LinkedHashMap();
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        m4wVarC.a(Unit.a);
        this.d = m4wVarC;
        this.e = r9j.J(i710Var, new sx5(), ut3.g0(nw4.r((ycd) ednVar.c.b, mr4Var), e6xVarO, m4wVarC, new m11(this, null)));
    }

    public final void a(f36 f36Var) {
        e6x e6xVar = this.b;
        e6xVar.l(sjk.i((Map) e6xVar.getValue(), new Pair(Long.valueOf(f36Var.getUserRemoteId()), f36Var)));
    }
}
