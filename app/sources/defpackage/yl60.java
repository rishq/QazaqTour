package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yl60 implements wl60 {
    public static final Object c = new Object();
    public volatile wl60 a;
    public volatile Object b;

    public static wl60 a(wl60 wl60Var) {
        if ((wl60Var instanceof yl60) || (wl60Var instanceof rl60)) {
            return wl60Var;
        }
        yl60 yl60Var = new yl60();
        yl60Var.b = c;
        yl60Var.a = wl60Var;
        return yl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        wl60 wl60Var = this.a;
        if (wl60Var == null) {
            return this.b;
        }
        Object objG = wl60Var.g();
        this.b = objG;
        this.a = null;
        return objG;
    }
}
