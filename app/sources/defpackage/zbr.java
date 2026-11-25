package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zbr extends fh4 implements acr {
    @Override // defpackage.j2
    public final void f0(Throwable th, boolean z) {
        if (this.f.c(th, false) || z) {
            return;
        }
        si3.E(this.e, th);
    }

    @Override // defpackage.j2
    public final void g0(Object obj) {
        this.f.close(null);
    }

    @Override // defpackage.acr
    public final yiv getChannel() {
        return this;
    }
}
