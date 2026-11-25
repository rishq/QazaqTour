package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class th3 {
    public final d6l a;
    public final to6 b;

    public th3(d6l d6lVar, to6 to6Var) {
        to6Var.getClass();
        this.a = d6lVar;
        this.b = to6Var;
    }

    public final pi3 a() {
        oi3 oi3Var = pi3.Companion;
        e6l e6lVar = (e6l) this.a.b.h.getValue();
        oi3Var.getClass();
        e6lVar.getClass();
        int i = ni3.a[e6lVar.ordinal()];
        if (i == 1) {
            return pi3.Hidden;
        }
        if (i == 2) {
            return pi3.Expanded;
        }
        if (i == 3) {
            return pi3.HalfExpanded;
        }
        k530.a();
        return null;
    }

    public final void b() {
        ln1.f0(this.b, null, null, new sh3(this, null, (byte) 0), 3);
    }

    public final void c() {
        ln1.f0(this.b, null, null, new sh3(this, null, (byte) 1), 3);
    }
}
