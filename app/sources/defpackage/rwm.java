package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class rwm {
    public static final bx9 a = new bx9(new m4m((byte) 23), (byte) 1);

    public static final void a(lxm lxmVar, gh5 gh5Var, rk5 rk5Var, int i) {
        lxmVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(57584183);
        int i2 = (wceVar.j(lxmVar) ? 4 : 2) | i;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            isg.b(a.a(lxmVar), szr.K(1761742583, wceVar, new zom(gh5Var, b)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(lxmVar, gh5Var, i, (byte) 15);
        }
    }

    public static final bx9 b() {
        return a;
    }
}
