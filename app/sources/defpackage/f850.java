package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f850 implements sl60 {
    public final /* synthetic */ byte a;
    public final lz40 b;
    public final bn50 c;
    public final sf40 d;

    public /* synthetic */ f850(lz40 lz40Var, bn50 bn50Var, sf40 sf40Var, byte b) {
        this.a = b;
        this.b = lz40Var;
        this.c = bn50Var;
        this.d = sf40Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        sf40 sf40Var = this.d;
        bn50 bn50Var = this.c;
        lz40 lz40Var = this.b;
        switch (b) {
            case 0:
                return new e850((String) lz40Var.b.d, (x550) bn50Var.g(), sf40Var.a());
            default:
                return new g850((String) lz40Var.b.d, (x550) bn50Var.g(), sf40Var.a());
        }
    }
}
