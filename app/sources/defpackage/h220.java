package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h220 {
    public static final h220 e = new h220(new fy10());
    public fy10 a;
    public List b;
    public List c;
    public ArrayList d;

    public h220(fy10 fy10Var) {
        fy10Var.getClass();
        this.a = fy10Var;
        this.b = y9a.b;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public final r020 a(eji ejiVar) {
        Object next;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (ejiVar.matchesItem((r020) next)) {
                return (r020) next;
            }
        }
        next = null;
        return (r020) next;
    }
}
