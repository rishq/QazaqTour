package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sgl extends hzj implements hfh {
    public final kz4 d;
    public Object e;

    public sgl(kz4 kz4Var, Object obj, Object obj2) {
        super(obj, obj2);
        this.d = kz4Var;
        this.e = obj2;
    }

    @Override // defpackage.hzj, java.util.Map.Entry
    public final Object getValue() {
        return this.e;
    }

    @Override // defpackage.hzj, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        u2q u2qVar = (u2q) this.d.c;
        t2q t2qVar = u2qVar.e;
        Object obj3 = this.b;
        if (!t2qVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z = u2qVar.d;
        if (!z) {
            t2qVar.put(obj3, obj);
        } else {
            if (!z) {
                ea20.f();
                return null;
            }
            as00 as00Var = u2qVar.b[u2qVar.c];
            Object obj4 = as00Var.b[as00Var.d];
            t2qVar.put(obj3, obj);
            u2qVar.c(obj4 != null ? obj4.hashCode() : 0, t2qVar.d, obj4, 0);
        }
        u2qVar.h = t2qVar.f;
        return obj2;
    }
}
