package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t530 {
    public static final jgl a;
    public static final r530[] b;

    static {
        jgl jglVar = new jgl(8);
        r530.a.getClass();
        s530 s530Var = q530.g;
        jglVar.i(1, s530Var);
        s530 s530Var2 = q530.f;
        jglVar.i(2, s530Var2);
        s530 s530Var3 = q530.b;
        jglVar.i(4, s530Var3);
        s530 s530Var4 = q530.d;
        jglVar.i(8, s530Var4);
        s530 s530Var5 = q530.h;
        jglVar.i(16, s530Var5);
        s530 s530Var6 = q530.e;
        jglVar.i(32, s530Var6);
        s530 s530Var7 = q530.i;
        jglVar.i(64, s530Var7);
        s530 s530Var8 = q530.c;
        jglVar.i(128, s530Var8);
        a = jglVar;
        b = new r530[]{s530Var, s530Var2, s530Var3, s530Var7, s530Var5, s530Var6, s530Var4, q530.j, s530Var8};
    }

    public static final void a(zjj zjjVar, tmg tmgVar, long j, int i, int i2) {
        if (syi.E(j, -1L)) {
            return;
        }
        zjjVar.f(tmgVar.b, (int) ((j >>> 48) & 65535));
        zjjVar.f(tmgVar.c, (int) ((j >>> 32) & 65535));
        zjjVar.f(tmgVar.d, i - ((int) ((j >>> 16) & 65535)));
        zjjVar.f(tmgVar.e, i2 - ((int) (j & 65535)));
    }
}
