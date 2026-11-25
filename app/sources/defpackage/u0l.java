package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u0l implements tqp, w4f {
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final s0l e;

    public u0l(s0l s0lVar) {
        this.e = s0lVar;
    }

    public final void a(Path.Op op) {
        Path path = this.b;
        path.reset();
        Path path2 = this.a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            tqp tqpVar = (tqp) arrayList.get(size);
            if (tqpVar instanceof lb6) {
                lb6 lb6Var = (lb6) tqpVar;
                ArrayList arrayList2 = (ArrayList) lb6Var.f();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path path3 = ((tqp) arrayList2.get(size2)).getPath();
                    Matrix matrixE = lb6Var.d;
                    eo00 eo00Var = lb6Var.l;
                    if (eo00Var != null) {
                        matrixE = eo00Var.e();
                    } else {
                        matrixE.reset();
                    }
                    path3.transform(matrixE);
                    path.addPath(path3);
                }
            } else {
                path.addPath(tqpVar.getPath());
            }
        }
        int i = 0;
        tqp tqpVar2 = (tqp) arrayList.get(0);
        if (tqpVar2 instanceof lb6) {
            lb6 lb6Var2 = (lb6) tqpVar2;
            List listF = lb6Var2.f();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listF;
                if (i >= arrayList3.size()) {
                    break;
                }
                Path path4 = ((tqp) arrayList3.get(i)).getPath();
                Matrix matrixE2 = lb6Var2.d;
                eo00 eo00Var2 = lb6Var2.l;
                if (eo00Var2 != null) {
                    matrixE2 = eo00Var2.e();
                } else {
                    matrixE2.reset();
                }
                path4.transform(matrixE2);
                path2.addPath(path4);
                i++;
            }
        } else {
            path2.set(tqpVar2.getPath());
        }
        this.c.op(path2, path, op);
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((tqp) arrayList.get(i)).b(list, list2);
            i++;
        }
    }

    @Override // defpackage.w4f
    public final void f(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            ja6 ja6Var = (ja6) listIterator.previous();
            if (ja6Var instanceof tqp) {
                this.d.add((tqp) ja6Var);
                listIterator.remove();
            }
        }
    }

    @Override // defpackage.tqp
    public final Path getPath() {
        Path path = this.c;
        path.reset();
        s0l s0lVar = this.e;
        if (!s0lVar.b) {
            int i = t0l.a[s0lVar.a.ordinal()];
            if (i == 1) {
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((tqp) arrayList.get(i2)).getPath());
                    i2++;
                }
            } else {
                if (i == 2) {
                    a(Path.Op.UNION);
                    return path;
                }
                if (i == 3) {
                    a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (i == 4) {
                    a(Path.Op.INTERSECT);
                    return path;
                }
                if (i == 5) {
                    a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
