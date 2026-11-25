package defpackage;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lrk implements erk, lt9 {
    public final nrk b;
    public final /* synthetic */ ork c;

    public lrk(ork orkVar, nrk nrkVar) {
        this.c = orkVar;
        this.b = nrkVar;
    }

    @Override // defpackage.erk
    public final void a(int i, ark arkVar, jqk jqkVar) {
        Pair pairB = b(i, arkVar);
        if (pairB != null) {
            ((n3y) this.c.l).e(new hrk(this, pairB, jqkVar, (byte) 0));
        }
    }

    public final Pair b(int i, ark arkVar) {
        ark arkVarA;
        nrk nrkVar = this.b;
        ark arkVar2 = null;
        if (arkVar != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= nrkVar.c.size()) {
                    arkVarA = null;
                    break;
                }
                if (((ark) nrkVar.c.get(i2)).d == arkVar.d) {
                    Object obj = arkVar.a;
                    Object obj2 = nrkVar.b;
                    int i3 = kjq.k;
                    arkVarA = arkVar.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (arkVarA == null) {
                return null;
            }
            arkVar2 = arkVarA;
        }
        return Pair.create(Integer.valueOf(i + nrkVar.d), arkVar2);
    }

    @Override // defpackage.erk
    public final void d(int i, ark arkVar, final yzi yziVar, final jqk jqkVar, final IOException iOException, final boolean z) {
        final Pair pairB = b(i, arkVar);
        if (pairB != null) {
            ((n3y) this.c.l).e(new Runnable() { // from class: krk
                @Override // java.lang.Runnable
                public final void run() {
                    cl8 cl8Var = (cl8) this.b.c.k;
                    Pair pair = pairB;
                    cl8Var.d(((Integer) pair.first).intValue(), (ark) pair.second, yziVar, jqkVar, iOException, z);
                }
            });
        }
    }

    @Override // defpackage.erk
    public final void e(int i, ark arkVar, final yzi yziVar, final jqk jqkVar, final int i2) {
        final Pair pairB = b(i, arkVar);
        if (pairB != null) {
            ((n3y) this.c.l).e(new Runnable() { // from class: jrk
                @Override // java.lang.Runnable
                public final void run() {
                    cl8 cl8Var = (cl8) this.b.c.k;
                    Pair pair = pairB;
                    cl8Var.e(((Integer) pair.first).intValue(), (ark) pair.second, yziVar, jqkVar, i2);
                }
            });
        }
    }

    @Override // defpackage.erk
    public final void h(int i, ark arkVar, jqk jqkVar) {
        Pair pairB = b(i, arkVar);
        if (pairB != null) {
            ((n3y) this.c.l).e(new hrk(this, pairB, jqkVar, (byte) 1));
        }
    }

    @Override // defpackage.erk
    public final void j(int i, ark arkVar, yzi yziVar, jqk jqkVar) {
        Pair pairB = b(i, arkVar);
        if (pairB != null) {
            ((n3y) this.c.l).e(new irk(this, pairB, yziVar, jqkVar, (byte) 0));
        }
    }

    @Override // defpackage.erk
    public final void m(int i, ark arkVar, yzi yziVar, jqk jqkVar) {
        Pair pairB = b(i, arkVar);
        if (pairB != null) {
            ((n3y) this.c.l).e(new irk(this, pairB, yziVar, jqkVar, (byte) 1));
        }
    }
}
