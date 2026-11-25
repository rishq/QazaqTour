package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sa10 {
    public final x42 a = new x42(100);
    public final x42 b = new x42(100);
    public final e6x c;
    public final g1s d;
    public final e6x e;
    public final g1s f;
    public final e6x g;
    public final e6x h;
    public final e6x i;
    public final g1s j;

    public sa10() {
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO = al6.O(bool);
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(bool);
        this.e = e6xVarO2;
        this.f = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(0);
        this.g = e6xVarO3;
        this.h = e6xVarO3;
        e6x e6xVarO4 = al6.O(Boolean.TRUE);
        this.i = e6xVarO4;
        this.j = oo3.s(e6xVarO4);
    }

    public final void a(ta10 ta10Var) {
        e6x e6xVar;
        Object value;
        x42 x42Var = this.a;
        if (x42Var.d >= 100) {
            x42Var.removeFirst();
            do {
                e6xVar = this.i;
                value = e6xVar.getValue();
                ((Boolean) value).getClass();
            } while (!e6xVar.k(value, Boolean.FALSE));
        }
        x42Var.addLast(ta10Var);
        this.b.clear();
        b();
    }

    public final void b() {
        x42 x42Var = this.a;
        this.c.m(null, Boolean.valueOf(!x42Var.isEmpty()));
        this.e.m(null, Boolean.valueOf(!this.b.isEmpty()));
        this.g.m(null, Integer.valueOf(x42Var.d));
    }
}
