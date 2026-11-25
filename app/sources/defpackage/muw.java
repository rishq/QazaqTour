package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class muw implements luw {
    public final String a;
    public final long b;
    public final LinkedHashMap c;

    public muw(it2 it2Var) {
        it2Var.getClass();
        String str = it2Var.a;
        str.getClass();
        this.a = str;
        this.b = it2Var.c;
        pb2 pb2Var = it2Var.b;
        this.c = l3j.B(pb2Var);
        pb2Var.size();
    }

    @Override // defpackage.luw
    public final long b() {
        return this.b;
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        return this.c;
    }

    @Override // defpackage.luw
    public final String getName() {
        return this.a;
    }
}
