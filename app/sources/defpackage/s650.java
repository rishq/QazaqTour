package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s650 implements sl60 {
    public final /* synthetic */ byte a = 0;
    public final wl60 b;
    public final p550 c;

    public s650(p550 p550Var, rl60 rl60Var) {
        this.c = p550Var;
        this.b = rl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        p550 p550Var = this.c;
        wl60 wl60Var = this.b;
        switch (b) {
            case 0:
                t850 t850Var = (t850) p550Var.b.d;
                av50.b(t850Var);
                return new r650(t850Var, (vl8) wl60Var.g());
            default:
                i950 i950Var = (i950) wl60Var.g();
                t850 t850Var2 = (t850) p550Var.b.d;
                av50.b(t850Var2);
                return new b750(i950Var, t850Var2);
        }
    }

    public s650(rl60 rl60Var, p550 p550Var) {
        this.b = rl60Var;
        this.c = p550Var;
    }
}
