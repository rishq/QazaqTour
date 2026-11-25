package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jc5 extends p4 {
    public final Object c;
    public int d;
    public final /* synthetic */ kc5 e;

    public jc5(kc5 kc5Var, int i) {
        super(false, (byte) 0);
        this.e = kc5Var;
        Object obj = kc5.k;
        this.c = kc5Var.l()[i];
        this.d = i;
    }

    public final void a() {
        int i = this.d;
        Object obj = this.c;
        kc5 kc5Var = this.e;
        if (i != -1 && i < kc5Var.size()) {
            if (z7j.C(obj, kc5Var.l()[this.d])) {
                return;
            }
        }
        Object obj2 = kc5.k;
        this.d = kc5Var.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        kc5 kc5Var = this.e;
        Map mapB = kc5Var.b();
        if (mapB != null) {
            return mapB.get(this.c);
        }
        a();
        int i = this.d;
        if (i == -1) {
            return null;
        }
        return kc5Var.m()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        kc5 kc5Var = this.e;
        Map mapB = kc5Var.b();
        Object obj2 = this.c;
        if (mapB != null) {
            return mapB.put(obj2, obj);
        }
        a();
        int i = this.d;
        if (i == -1) {
            kc5Var.put(obj2, obj);
            return null;
        }
        Object obj3 = kc5Var.m()[i];
        kc5Var.m()[this.d] = obj;
        return obj3;
    }
}
