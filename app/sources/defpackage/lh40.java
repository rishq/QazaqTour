package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lh40 extends k040 {
    public final sp40 n;
    public final mt60 o;

    public lh40(String str, sp40 sp40Var) {
        super(0, str, new sg40(sp40Var));
        this.n = sp40Var;
        mt60 mt60Var = new mt60();
        this.o = mt60Var;
        if (mt60.c()) {
            mt60Var.d("onNetworkRequest", new gi40(str, "GET", null, false, null, (byte) 21));
        }
    }

    @Override // defpackage.k040
    public final void e(Object obj) {
        j040 j040Var = (j040) obj;
        Map map = j040Var.c;
        int i = j040Var.a;
        boolean zC = mt60.c();
        mt60 mt60Var = this.o;
        if (zC) {
            mt60Var.d("onNetworkResponse", new kz2(i, map, (byte) 17));
            if (i < 200 || i >= 300) {
                mt60Var.d("onNetworkRequestError", new tx9(null, (byte) 4));
            }
        }
        byte[] bArr = j040Var.b;
        if (mt60.c() && bArr != null) {
            mt60Var.d("onNetworkResponseBody", new yg20(bArr, (byte) 21));
        }
        this.n.a(j040Var);
    }
}
