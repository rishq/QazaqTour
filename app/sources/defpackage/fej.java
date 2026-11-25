package defpackage;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fej implements rsv {
    public final Map b;

    public fej(xs5 xs5Var) {
        xs5Var.getClass();
        Class<pej> cls = pej.class;
        Pair pair = new Pair(kfj.INFO, new zcj(new sog(0, ((zs5) xs5Var).m, cls, "getInfoLogLimit", "getInfoLogLimit()I", 0, (byte) 28)));
        zs5 zs5Var = (zs5) xs5Var;
        int i = 0;
        int i2 = 0;
        this.b = sjk.e(pair, new Pair(kfj.WARNING, new zcj(new sog(i2, zs5Var.m, cls, "getWarnLogLimit", "getWarnLogLimit()I", i, (byte) 29))), new Pair(kfj.ERROR, new zcj(new eej(i2, zs5Var.m, cls, "getErrorLogLimit", "getErrorLogLimit()I", i, (byte) 0))));
    }

    @Override // defpackage.rsv
    public final void a() {
        Iterator it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            ((zcj) ((Map.Entry) it.next()).getValue()).b.set(0);
        }
    }
}
