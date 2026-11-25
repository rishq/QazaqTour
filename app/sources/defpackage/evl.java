package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class evl {
    public xul a;
    public boolean b;

    public void a() {
        b();
    }

    public final void b() {
        xul xulVar = this.a;
        if (xulVar == null) {
            k530.f("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            xulVar.d(this, null);
        }
        fvl fvlVar = xulVar.b;
        lgk lgkVar = xulVar.a;
        if (equals(fvlVar.h) && -1 == fvlVar.g) {
            zul zulVarC = fvlVar.f;
            if (zulVarC == null) {
                zulVarC = fvlVar.c(-1);
            }
            fvlVar.f = null;
            fvlVar.g = 0;
            fvlVar.h = null;
            hvl hvlVar = hvl.a;
            if (zulVarC == null) {
                ((h4o) lgkVar.c).a.run();
            } else {
                zulVarC.d = hvlVar;
                zulVarC.b();
            }
            fvlVar.a.m(null, hvlVar);
        }
        this.b = false;
    }

    public void c(boolean z) {
    }
}
