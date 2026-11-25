package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a410 {
    public static final a410 d;
    public final List a;
    public final Map b;
    public final a410 c;

    static {
        y9a y9aVar = y9a.b;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        d = new a410(y9aVar, aaaVar, null);
    }

    public a410(List list, Map map, a410 a410Var) {
        this.a = list;
        this.b = map;
        this.c = a410Var;
    }

    public final igh a(int i) {
        igh ighVar = (igh) this.b.get(Integer.valueOf(i));
        if (ighVar != null) {
            return ighVar;
        }
        a410 a410Var = this.c;
        if (a410Var != null) {
            return a410Var.a(i);
        }
        return null;
    }
}
