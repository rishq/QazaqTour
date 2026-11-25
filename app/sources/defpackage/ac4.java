package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ac4 extends bi8 implements wnx {
    public wnx f;
    public long g;
    public final /* synthetic */ byte h = 0;
    public Object i;

    public ac4(pu8 pu8Var) {
        this.i = pu8Var;
    }

    @Override // defpackage.wnx
    public final int a(long j) {
        wnx wnxVar = this.f;
        wnxVar.getClass();
        return wnxVar.a(j - this.g);
    }

    @Override // defpackage.wnx
    public final List d(long j) {
        wnx wnxVar = this.f;
        wnxVar.getClass();
        return wnxVar.d(j - this.g);
    }

    @Override // defpackage.bi8
    public final void g() {
        this.c = 0;
        this.d = 0L;
        this.e = false;
        this.f = null;
    }

    @Override // defpackage.bi8
    public final void h() {
        switch (this.h) {
            case 0:
                bc4 bc4Var = (bc4) ((f84) this.i).c;
                g();
                bc4Var.b.add(this);
                break;
            default:
                ((pu8) this.i).m(this);
                break;
        }
    }

    @Override // defpackage.wnx
    public final long j(int i) {
        wnx wnxVar = this.f;
        wnxVar.getClass();
        return wnxVar.j(i) + this.g;
    }

    @Override // defpackage.wnx
    public final int k() {
        wnx wnxVar = this.f;
        wnxVar.getClass();
        return wnxVar.k();
    }

    public /* synthetic */ ac4() {
    }
}
