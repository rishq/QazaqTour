package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eri implements bix, nzn {
    public final xhx b;
    public final l8i c;
    public final mgl d;
    public volatile boolean e;
    public boolean f;
    public long g;
    public Object h;

    public eri(xhx xhxVar, l8i l8iVar, mgl mglVar) {
        xhxVar.getClass();
        l8iVar.getClass();
        this.b = xhxVar;
        this.c = l8iVar;
        this.d = mglVar;
    }

    @Override // defpackage.nzn
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        if (this.g <= 0) {
            this.h = obj;
            return;
        }
        this.h = null;
        this.b.g(obj);
        long j = this.g;
        if (j != Long.MAX_VALUE) {
            this.g = j - 1;
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.e) {
            return;
        }
        this.e = true;
        mz1 mz1VarG0 = mz1.G0();
        vke vkeVar = new vke(this, (byte) 8);
        if (mz1VarG0.H0()) {
            vkeVar.run();
        } else {
            mz1VarG0.I0(vkeVar);
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (this.e) {
            return;
        }
        mz1 mz1VarG0 = mz1.G0();
        rd2 rd2Var = new rd2(this, j, (byte) 4);
        if (mz1VarG0.H0()) {
            rd2Var.run();
        } else {
            mz1VarG0.I0(rd2Var);
        }
    }
}
