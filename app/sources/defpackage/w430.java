package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class w430 {
    public final i530 a;
    public zng[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public w430(i530 i530Var) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = i530Var;
        c(i530Var);
    }

    public final void a() {
        zng[] zngVarArr = this.b;
        if (zngVarArr != null) {
            zng zngVarI = zngVarArr[0];
            zng zngVarI2 = zngVarArr[1];
            i530 i530Var = this.a;
            if (zngVarI2 == null) {
                zngVarI2 = i530Var.a.i(2);
            }
            if (zngVarI == null) {
                zngVarI = i530Var.a.i(1);
            }
            h(zng.a(zngVarI, zngVarI2));
            zng zngVar = this.b[lpy.b(16)];
            if (zngVar != null) {
                g(zngVar);
            }
            zng zngVar2 = this.b[lpy.b(32)];
            if (zngVar2 != null) {
                e(zngVar2);
            }
            zng zngVar3 = this.b[lpy.b(64)];
            if (zngVar3 != null) {
                i(zngVar3);
            }
        }
    }

    public abstract i530 b();

    public void c(i530 i530Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listF = i530Var.a.f(i);
            int iB = lpy.b(i);
            this.c[iB] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            if (i != 8) {
                List<Rect> listG = i530Var.a.g(i);
                this.d[iB] = (Rect[]) listG.toArray(new Rect[listG.size()]);
            }
        }
    }

    public void d(int i, zng zngVar) {
        if (this.b == null) {
            this.b = new zng[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[lpy.b(i2)] = zngVar;
            }
        }
    }

    public abstract void f(zng zngVar);

    public abstract void h(zng zngVar);

    public w430() {
        this(new i530((i530) null));
    }

    public void e(zng zngVar) {
    }

    public void g(zng zngVar) {
    }

    public void i(zng zngVar) {
    }
}
