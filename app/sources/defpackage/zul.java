package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zul {
    public dvl a;
    public List b;
    public List c;
    public jvl d;
    public boolean e;
    public boolean f;
    public xul g;

    public zul(dvl dvlVar, boolean z, int i) {
        dvlVar.getClass();
        this.a = dvlVar;
        y9a y9aVar = y9a.b;
        this.b = y9aVar;
        this.c = y9aVar;
        this.d = hvl.a;
        this.e = z;
        this.f = false;
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(vul vulVar);

    public abstract void d(vul vulVar);

    public final void f() {
        xul xulVar = this.g;
        if (xulVar == null || !xulVar.c.remove(this)) {
            return;
        }
        fvl fvlVar = xulVar.b;
        if (equals(fvlVar.f)) {
            int i = fvlVar.g;
            hvl hvlVar = hvl.a;
            if (i == -1) {
                this.d = hvlVar;
                a();
            } else if (i == 1) {
                this.d = hvlVar;
                e();
            }
            fvlVar.f = null;
            fvlVar.g = 0;
            fvlVar.h = null;
        }
        fvlVar.d.remove(this);
        fvlVar.e.remove(this);
        this.g = null;
        fvlVar.b();
    }

    public final void g(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        xul xulVar = this.g;
        if (xulVar != null) {
            xulVar.b.b();
        }
    }

    public void e() {
    }
}
