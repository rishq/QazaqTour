package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p66 {
    public static final jgl a;

    static {
        aut autVar = j05.e;
        int i = autVar.c;
        m66 m66Var = new m66(autVar, autVar, 1);
        int i2 = autVar.c;
        u3o u3oVar = j05.x;
        int i3 = (u3oVar.c << 6) | i2;
        o66 o66Var = new o66(autVar, u3oVar, 0);
        int i4 = (i2 << 6) | u3oVar.c;
        o66 o66Var2 = new o66(u3oVar, autVar, 0);
        jgl jglVar = lug.a;
        jgl jglVar2 = new jgl();
        jglVar2.i(i | (i << 6), m66Var);
        jglVar2.i(i3, o66Var);
        jglVar2.i(i4, o66Var2);
        a = jglVar2;
    }

    public static final jgl a() {
        return a;
    }
}
