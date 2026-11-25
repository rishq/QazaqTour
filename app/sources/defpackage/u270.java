package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u270 extends ci40 {
    public final o040 b;

    public u270(o040 o040Var) {
        this.b = o040Var;
    }

    @Override // defpackage.ci40
    public final int a(Object obj) {
        return obj == t270.e ? 0 : -1;
    }

    @Override // defpackage.ci40
    public final int b() {
        return 1;
    }

    @Override // defpackage.ci40
    public final int c() {
        return 1;
    }

    @Override // defpackage.ci40
    public final tg40 d(int i, tg40 tg40Var, boolean z) {
        Integer num = z ? 0 : null;
        Object obj = z ? t270.e : null;
        k740 k740Var = k740.b;
        tg40Var.b(num, obj, 0, -9223372036854775807L, true);
        return tg40Var;
    }

    @Override // defpackage.ci40
    public final nh40 e(int i, nh40 nh40Var, long j) {
        Object obj = nh40.m;
        nh40Var.a(this.b, false, true, null, -9223372036854775807L);
        nh40Var.i = true;
        return nh40Var;
    }

    @Override // defpackage.ci40
    public final Object f(int i) {
        return t270.e;
    }
}
