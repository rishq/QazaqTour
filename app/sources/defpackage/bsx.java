package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bsx implements zrx {
    public static final he2 e = new he2((byte) 5);
    public final Object b = new Object();
    public volatile zrx c;
    public Object d;

    public bsx(zrx zrxVar) {
        this.c = zrxVar;
    }

    @Override // defpackage.zrx
    public final Object get() {
        zrx zrxVar = this.c;
        he2 he2Var = e;
        if (zrxVar != he2Var) {
            synchronized (this.b) {
                try {
                    if (this.c != he2Var) {
                        Object obj = this.c.get();
                        this.d = obj;
                        this.c = he2Var;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }

    public final String toString() {
        Object objN = this.c;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (objN == e) {
            objN = cy3.n(new StringBuilder("<supplier that returned "), ">", this.d);
        }
        return cy3.n(sb, ")", objN);
    }
}
