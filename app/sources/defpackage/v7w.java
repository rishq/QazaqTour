package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v7w implements wr9, f5o {
    public final o7w b;
    public final t7w c;

    public v7w(o7w o7wVar, t7w t7wVar) {
        o7wVar.getClass();
        t7wVar.getClass();
        this.b = o7wVar;
        this.c = t7wVar;
    }

    @Override // defpackage.wr9
    public final void f(dvh dvhVar) {
        m74 m74Var = dvhVar.b;
        t7w t7wVar = this.c;
        Matrix matrix = t7wVar.h;
        o7w o7wVar = this.b;
        o7wVar.getClass();
        if (o7wVar.g.g() || o7wVar.h.g()) {
            return;
        }
        float fFloatValue = ((Number) t7wVar.g.e()).floatValue();
        float f = o7wVar.e;
        float f2 = z1o.f(o7wVar.f) + (f * fFloatValue) + ((-f) / 2.0f);
        matrix.reset();
        matrix.postTranslate(f2, 0.0f);
        matrix.postRotate(t7wVar.c, z1o.f(o7wVar.f), z1o.g(o7wVar.f));
        t7wVar.i.setLocalMatrix(matrix);
        zis zisVarE = cn1.e(0L, m74Var.e());
        k74 k74VarK = m74Var.c.k();
        try {
            k74VarK.k(zisVarE, t7wVar.k);
            dvhVar.a();
            k74VarK.s(zisVarE.a, zisVarE.b, zisVarE.c, zisVarE.d, t7wVar.j);
        } finally {
            k74VarK.i();
        }
    }

    public final void g(w4n w4nVar) {
        long jC = w4nVar.C(0L);
        zis zisVar = new zis(z1o.f(jC), z1o.g(jC), z1o.f(jC) + ((int) (w4nVar.d >> 32)), z1o.g(jC) + ((int) (w4nVar.d & 4294967295L)));
        o7w o7wVar = this.b;
        o7wVar.getClass();
        if (zisVar.equals(o7wVar.h)) {
            return;
        }
        o7wVar.h = zisVar;
        o7wVar.a();
    }
}
