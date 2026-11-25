package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class avw implements zuw {
    public final buw a;
    public final LinkedHashMap b;

    public avw(qdi qdiVar) {
        qdiVar.getClass();
        kt2 kt2Var = (kt2) qdiVar;
        mt2 mt2Var = kt2Var.a;
        mt2Var.getClass();
        this.a = new buw(mt2Var);
        pb2 pb2Var = kt2Var.b;
        this.b = l3j.B(pb2Var);
        pb2Var.size();
    }

    @Override // defpackage.zuw
    public final auw a() {
        return this.a;
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        return this.b;
    }
}
