package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b160 extends p4 {
    public final Object c;
    public int d;
    public final /* synthetic */ c160 e;

    public b160(c160 c160Var, int i) {
        super(false, (byte) 1);
        this.e = c160Var;
        Object obj = c160.k;
        this.c = c160Var.b()[i];
        this.d = i;
    }

    public final void a() {
        int i = this.d;
        Object obj = this.c;
        c160 c160Var = this.e;
        if (i != -1 && i < c160Var.size()) {
            if (mz50.k(obj, c160Var.b()[this.d])) {
                return;
            }
        }
        Object obj2 = c160.k;
        this.d = c160Var.j(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        c160 c160Var = this.e;
        Map mapE = c160Var.e();
        if (mapE != null) {
            return mapE.get(this.c);
        }
        a();
        int i = this.d;
        if (i == -1) {
            return null;
        }
        return c160Var.c()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        c160 c160Var = this.e;
        Map mapE = c160Var.e();
        Object obj2 = this.c;
        if (mapE != null) {
            return mapE.put(obj2, obj);
        }
        a();
        int i = this.d;
        if (i == -1) {
            c160Var.put(obj2, obj);
            return null;
        }
        Object obj3 = c160Var.c()[i];
        c160Var.c()[this.d] = obj;
        return obj3;
    }
}
