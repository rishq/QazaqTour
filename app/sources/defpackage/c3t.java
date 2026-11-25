package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c3t implements ht9, tqp, w4f, p33, shh {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final ylj c;
    public final v33 d;
    public final String e;
    public final boolean f;
    public final ecd g;
    public final ecd h;
    public final eo00 i;
    public lb6 j;

    public c3t(ylj yljVar, v33 v33Var, b3t b3tVar) {
        this.c = yljVar;
        this.d = v33Var;
        this.e = b3tVar.a;
        this.f = b3tVar.e;
        ecd ecdVarA0 = b3tVar.b.a0();
        this.g = ecdVarA0;
        v33Var.f(ecdVarA0);
        ecdVarA0.a(this);
        ecd ecdVarA1 = b3tVar.c.a0();
        this.h = ecdVarA1;
        v33Var.f(ecdVarA1);
        ecdVarA1.a(this);
        pb1 pb1Var = b3tVar.d;
        pb1Var.getClass();
        eo00 eo00Var = new eo00(pb1Var);
        this.i = eo00Var;
        eo00Var.a(v33Var);
        eo00Var.b(this);
    }

    @Override // defpackage.p33
    public final void a() {
        this.c.invalidateSelf();
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
        this.j.b(list, list2);
    }

    @Override // defpackage.rhh
    public final void c(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        t4l.g(qhhVar, i, arrayList, qhhVar2, this);
        for (int i2 = 0; i2 < this.j.i.size(); i2++) {
            ja6 ja6Var = (ja6) this.j.i.get(i2);
            if (ja6Var instanceof shh) {
                t4l.g(qhhVar, i, arrayList, qhhVar2, (shh) ja6Var);
            }
        }
    }

    @Override // defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        if (this.i.c(s39Var, obj)) {
            return;
        }
        if (obj == gmj.s) {
            this.g.k(s39Var);
        } else if (obj == gmj.t) {
            this.h.k(s39Var);
        }
    }

    @Override // defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        this.j.e(rectF, matrix, z);
    }

    @Override // defpackage.w4f
    public final void f(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((ja6) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new lb6(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // defpackage.ht9
    public final void g(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        float fFloatValue = ((Float) this.g.f()).floatValue();
        float fFloatValue2 = ((Float) this.h.f()).floatValue();
        eo00 eo00Var = this.i;
        float fFloatValue3 = ((Float) eo00Var.v.f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) eo00Var.w.f()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            Matrix matrix2 = this.a;
            matrix2.set(matrix);
            float f = i2;
            matrix2.preConcat(eo00Var.f(f + fFloatValue2));
            this.j.g(canvas, matrix2, (int) (t4l.f(fFloatValue3, fFloatValue4, f / fFloatValue) * i), yt9Var);
        }
    }

    @Override // defpackage.ja6
    public final String getName() {
        return this.e;
    }

    @Override // defpackage.tqp
    public final Path getPath() {
        Path path = this.j.getPath();
        Path path2 = this.b;
        path2.reset();
        float fFloatValue = ((Float) this.g.f()).floatValue();
        float fFloatValue2 = ((Float) this.h.f()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            Matrix matrixF = this.i.f(i + fFloatValue2);
            Matrix matrix = this.a;
            matrix.set(matrixF);
            path2.addPath(path, matrix);
        }
        return path2;
    }
}
