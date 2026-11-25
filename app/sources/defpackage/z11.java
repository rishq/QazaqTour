package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z11 {
    public Object a;
    public Object b;
    public float c = Float.NaN;
    public final /* synthetic */ e21 d;

    public z11(e21 e21Var) {
        this.d = e21Var;
    }

    public final void a(float f, float f2) {
        e21 e21Var = this.d;
        uhl uhlVar = e21Var.g;
        float fE = e21Var.e();
        e21Var.j.h(f);
        e21Var.k.h(f2);
        if (Float.isNaN(fE)) {
            return;
        }
        boolean z = f >= fE;
        nqw nqwVar = (nqw) uhlVar;
        if (e21Var.e() == e21Var.d().e(nqwVar.getValue())) {
            Object objB = e21Var.d().b(e21Var.e() + (z ? 1.0f : -1.0f), z);
            if (objB == null) {
                objB = nqwVar.getValue();
            }
            if (z) {
                this.a = nqwVar.getValue();
                this.b = objB;
            } else {
                this.a = objB;
                this.b = nqwVar.getValue();
            }
        } else {
            Object objB2 = e21Var.d().b(e21Var.e(), false);
            if (objB2 == null) {
                objB2 = nqwVar.getValue();
            }
            Object objB3 = e21Var.d().b(e21Var.e(), true);
            if (objB3 == null) {
                objB3 = nqwVar.getValue();
            }
            this.a = objB2;
            this.b = objB3;
        }
        hm8 hm8VarD = e21Var.d();
        Object obj = this.a;
        obj.getClass();
        float fE2 = hm8VarD.e(obj);
        hm8 hm8VarD2 = e21Var.d();
        Object obj2 = this.b;
        obj2.getClass();
        this.c = Math.abs(fE2 - hm8VarD2.e(obj2));
        if (Math.abs(e21Var.e() - e21Var.d().e(nqwVar.getValue())) >= this.c / 2.0f) {
            Object value = z ? this.b : this.a;
            if (value == null) {
                value = nqwVar.getValue();
            }
            if (((Boolean) e21Var.a.invoke(value)).booleanValue()) {
                ((nqw) uhlVar).setValue(value);
            }
        }
    }
}
