package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bn50 implements sl60 {
    public final /* synthetic */ byte a;
    public wl60 b;

    public /* synthetic */ bn50(wl60 wl60Var, byte b) {
        this.a = b;
        this.b = wl60Var;
    }

    public static void a(bn50 bn50Var, wl60 wl60Var) {
        if (bn50Var.b == null) {
            bn50Var.b = wl60Var;
        } else {
            ea20.q();
        }
    }

    @Override // defpackage.wl60
    public final Object g() {
        switch (this.a) {
            case 0:
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                ((iu40) this.b).a();
                return new el50(pp40Var, (byte) 4);
            case 1:
                return new sn50((sq50) this.b.g());
            case 2:
                return new vo50((sq50) this.b.g());
            case 3:
                return new hs50((is50) this.b.g());
            case 4:
                return new hs50((is50) this.b.g());
            default:
                wl60 wl60Var = this.b;
                if (wl60Var != null) {
                    return wl60Var.g();
                }
                ea20.q();
                return null;
        }
    }

    public /* synthetic */ bn50() {
        this.a = (byte) 5;
    }
}
