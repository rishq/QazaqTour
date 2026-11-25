package defpackage;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ws60 implements n370, v070 {
    public final ys60 a;
    public final /* synthetic */ ork b;

    public ws60(ork orkVar, ys60 ys60Var) {
        this.b = orkVar;
        this.a = ys60Var;
    }

    @Override // defpackage.n370
    public final void a(int i, z270 z270Var, r270 r270Var, w270 w270Var, int i2) {
        Pair pairF = f(z270Var);
        if (pairF != null) {
            ((ch50) this.b.k).b(new tzd(this, pairF, r270Var, w270Var, i2));
        }
    }

    @Override // defpackage.n370
    public final void b(int i, z270 z270Var, r270 r270Var, w270 w270Var) {
        Pair pairF = f(z270Var);
        if (pairF != null) {
            ((ch50) this.b.k).b(new us60(this, pairF, r270Var, w270Var, (byte) 1));
        }
    }

    @Override // defpackage.n370
    public final void c(int i, z270 z270Var, r270 r270Var, w270 w270Var, IOException iOException, boolean z) {
        Pair pairF = f(z270Var);
        if (pairF != null) {
            ((ch50) this.b.k).b(new ts60(this, pairF, r270Var, w270Var, iOException, z));
        }
    }

    @Override // defpackage.n370
    public final void d(int i, z270 z270Var, r270 r270Var, w270 w270Var) {
        Pair pairF = f(z270Var);
        if (pairF != null) {
            ((ch50) this.b.k).b(new us60(this, pairF, r270Var, w270Var, (byte) 0));
        }
    }

    @Override // defpackage.n370
    public final void e(int i, z270 z270Var, w270 w270Var) {
        Pair pairF = f(z270Var);
        if (pairF != null) {
            ((ch50) this.b.k).b(new c86((Object) this, (Object) pairF, (Object) w270Var, (byte) 26));
        }
    }

    public final Pair f(z270 z270Var) {
        z270 z270VarA;
        ys60 ys60Var = this.a;
        z270 z270Var2 = null;
        if (z270Var != null) {
            int i = 0;
            while (true) {
                if (i >= ys60Var.c.size()) {
                    z270VarA = null;
                    break;
                }
                if (((z270) ys60Var.c.get(i)).d == z270Var.d) {
                    Object obj = z270Var.a;
                    Object obj2 = ys60Var.b;
                    int i2 = ht60.k;
                    z270VarA = z270Var.a(Pair.create(obj2, obj));
                    break;
                }
                i++;
            }
            if (z270VarA == null) {
                return null;
            }
            z270Var2 = z270VarA;
        }
        return Pair.create(Integer.valueOf(ys60Var.d), z270Var2);
    }
}
