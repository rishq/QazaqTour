package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e41 implements miv {
    public boolean b;
    public final /* synthetic */ rwv c;

    public e41(rwv rwvVar) {
        this.c = rwvVar;
    }

    public final boolean a() {
        return this.b;
    }

    @Override // defpackage.miv
    public final void d(liv livVar, Object obj) {
        if (obj == this.c) {
            this.b = true;
        }
    }
}
