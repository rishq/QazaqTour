package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class fp1 {
    public static final sl5 a;
    public static final sl5 b;
    public static final fvw c;

    static {
        z zVar = new z();
        z3n z3nVar = z3n.a;
        sl5 sl5Var = new sl5(zVar, z3nVar);
        sl5 sl5Var2 = new sl5(zVar, z3nVar);
        a = sl5Var;
        b = sl5Var2;
        fvw fvwVar = new fvw(sl5Var);
        c = fvwVar;
        i7a i7aVar = new i7a(zVar, fvwVar);
        g3d g3dVar = new g3d(zVar);
        qfj qfjVar = qfj.INFO;
        lgj lgjVar = new lgj(new anc(zVar, qfjVar), (byte) 0);
        lgj lgjVar2 = new lgj(new anc(zVar, qfjVar), (byte) 1);
        sl5Var2.b(lgjVar);
        sl5Var2.b(i7aVar);
        sl5Var.b(lgjVar);
        sl5Var.b(lgjVar2);
        sl5Var.b(i7aVar);
        sl5Var.b(g3dVar);
    }

    public static sl5 a() {
        return a;
    }

    public static sl5 b() {
        return b;
    }
}
