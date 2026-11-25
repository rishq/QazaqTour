package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lb6 implements ht9, tqp, p33, rhh {
    public final kz2 a;
    public final RectF b;
    public final y1o c;
    public final Matrix d;
    public final Path e;
    public final RectF f;
    public final String g;
    public final boolean h;
    public final ArrayList i;
    public final ylj j;
    public ArrayList k;
    public final eo00 l;

    public lb6(ylj yljVar, v33 v33Var, String str, boolean z, ArrayList arrayList, pb1 pb1Var) {
        this.a = new kz2((byte) 7);
        this.b = new RectF();
        this.c = new y1o();
        this.d = new Matrix();
        this.e = new Path();
        this.f = new RectF();
        this.g = str;
        this.j = yljVar;
        this.h = z;
        this.i = arrayList;
        if (pb1Var != null) {
            eo00 eo00Var = new eo00(pb1Var);
            this.l = eo00Var;
            eo00Var.a(v33Var);
            eo00Var.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ja6 ja6Var = (ja6) arrayList.get(size);
            if (ja6Var instanceof w4f) {
                arrayList2.add((w4f) ja6Var);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((w4f) arrayList2.get(size2)).f(arrayList.listIterator(arrayList.size()));
        }
    }

    @Override // defpackage.p33
    public final void a() {
        this.j.invalidateSelf();
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ja6 ja6Var = (ja6) arrayList.get(size2);
            ja6Var.b(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(ja6Var);
        }
    }

    @Override // defpackage.rhh
    public final void c(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        String str = this.g;
        if (!qhhVar.c(i, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            qhh qhhVar3 = new qhh(qhhVar2);
            qhhVar3.a.add(str);
            if (qhhVar.a(i, str)) {
                qhh qhhVar4 = new qhh(qhhVar3);
                qhhVar4.b = this;
                arrayList.add(qhhVar4);
            }
            qhhVar2 = qhhVar3;
        }
        if (!qhhVar.d(i, str)) {
            return;
        }
        int iB = qhhVar.b(i, str) + i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ja6 ja6Var = (ja6) arrayList2.get(i2);
            if (ja6Var instanceof rhh) {
                ((rhh) ja6Var).c(qhhVar, iB, arrayList, qhhVar2);
            }
            i2++;
        }
    }

    @Override // defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        eo00 eo00Var = this.l;
        if (eo00Var != null) {
            eo00Var.c(s39Var, obj);
        }
    }

    @Override // defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        eo00 eo00Var = this.l;
        if (eo00Var != null) {
            matrix2.preConcat(eo00Var.e());
        }
        RectF rectF2 = this.f;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ja6 ja6Var = (ja6) arrayList.get(size);
            if (ja6Var instanceof ht9) {
                ((ht9) ja6Var).e(rectF2, matrix2, z);
                rectF.union(rectF2);
            }
        }
    }

    public final List f() {
        if (this.k == null) {
            this.k = new ArrayList();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.i;
                if (i >= arrayList.size()) {
                    break;
                }
                ja6 ja6Var = (ja6) arrayList.get(i);
                if (ja6Var instanceof tqp) {
                    this.k.add((tqp) ja6Var);
                }
                i++;
            }
        }
        return this.k;
    }

    @Override // defpackage.ht9
    public final void g(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        if (this.h) {
            return;
        }
        Matrix matrix2 = this.d;
        matrix2.set(matrix);
        eo00 eo00Var = this.l;
        if (eo00Var != null) {
            matrix2.preConcat(eo00Var.e());
            t33 t33Var = eo00Var.p;
            i = (int) (((((t33Var == null ? 100 : ((Integer) t33Var.f()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        ylj yljVar = this.j;
        boolean z = (yljVar.u && h() && i != 255) || (yt9Var != null && yljVar.v && h());
        int i2 = z ? 255 : i;
        y1o y1oVar = this.c;
        if (z) {
            RectF rectF = this.b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            e(rectF, matrix, true);
            kz2 kz2Var = this.a;
            kz2Var.c = i;
            if (yt9Var != null) {
                yt9Var.a(kz2Var);
                yt9Var = null;
            } else {
                kz2Var.d = null;
            }
            canvas = y1oVar.e(canvas, rectF, kz2Var);
        } else if (yt9Var != null) {
            yt9 yt9Var2 = new yt9(yt9Var);
            yt9Var2.c(i2);
            yt9Var = yt9Var2;
        }
        ArrayList arrayList = this.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof ht9) {
                ((ht9) obj).g(canvas, matrix2, i2, yt9Var);
            }
        }
        if (z) {
            y1oVar.c();
        }
    }

    @Override // defpackage.ja6
    public final String getName() {
        throw null;
    }

    @Override // defpackage.tqp
    public final Path getPath() {
        Matrix matrix = this.d;
        matrix.reset();
        eo00 eo00Var = this.l;
        if (eo00Var != null) {
            matrix.set(eo00Var.e());
        }
        Path path = this.e;
        path.reset();
        if (!this.h) {
            ArrayList arrayList = this.i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ja6 ja6Var = (ja6) arrayList.get(size);
                if (ja6Var instanceof tqp) {
                    path.addPath(((tqp) ja6Var).getPath(), matrix);
                }
            }
        }
        return path;
    }

    public final boolean h() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i) instanceof ht9) && (i2 = i2 + 1) >= 2) {
                return true;
            }
            i++;
        }
    }

    public lb6(ylj yljVar, v33 v33Var, zwv zwvVar, elj eljVar) {
        pb1 pb1Var;
        String str = zwvVar.a;
        boolean z = zwvVar.c;
        List list = zwvVar.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            ja6 ja6VarA = ((xg6) list.get(i2)).a(yljVar, eljVar, v33Var);
            if (ja6VarA != null) {
                arrayList.add(ja6VarA);
            }
        }
        while (true) {
            if (i >= list.size()) {
                pb1Var = null;
                break;
            }
            xg6 xg6Var = (xg6) list.get(i);
            if (xg6Var instanceof pb1) {
                pb1Var = (pb1) xg6Var;
                break;
            }
            i++;
        }
        this(yljVar, v33Var, str, z, arrayList, pb1Var);
    }
}
