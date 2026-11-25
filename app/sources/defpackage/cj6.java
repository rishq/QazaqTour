package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cj6 implements qi6 {
    public final ugg a;
    public final quw b;
    public final Map c;

    public cj6(ugg uggVar, quw quwVar, Map map) {
        uggVar.getClass();
        map.getClass();
        this.a = uggVar;
        this.b = quwVar;
        this.c = map;
    }

    @Override // defpackage.qi6
    public final Object a(ej6 ej6Var) {
        ej6Var.getClass();
        Object obj = this.c.get(ej6Var);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.qi6
    public final qi6 b(ej6 ej6Var, Object obj) {
        ej6Var.getClass();
        return new cj6(this.a, this.b, sjk.i(this.c, new Pair(ej6Var, obj)));
    }

    @Override // defpackage.qi6
    public final qi6 c(wtw wtwVar) {
        return b(nie.h, wtwVar);
    }

    @Override // defpackage.qi6
    public final wtw d() {
        wtw wtwVar = (wtw) a(nie.h);
        return wtwVar == null ? (wtw) this.b.b.getValue() : wtwVar;
    }
}
