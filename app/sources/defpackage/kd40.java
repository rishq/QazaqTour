package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kd40 implements sl60 {
    public final /* synthetic */ byte a;
    public final rl60 b;
    public final rl60 c;
    public final rl60 d;

    public /* synthetic */ kd40(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.c = rl60Var2;
        this.d = rl60Var3;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        rl60 rl60Var = this.d;
        rl60 rl60Var2 = this.c;
        rl60 rl60Var3 = this.b;
        switch (b) {
            case 0:
                Object obj = (a570) rl60Var3.g();
                mh40 mh40Var = (mh40) rl60Var2.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                if (((Integer) rl60Var.g()).intValue() == 2) {
                    obj = mh40Var;
                }
                return new i450(obj, pp40Var);
            default:
                return new dp50((ap50) rl60Var3.g(), (vo50) rl60Var2.g(), (aq50) rl60Var.g());
        }
    }
}
