package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e840 extends sp40 {
    public final /* synthetic */ byte c = 1;
    public final Object d;

    public e840(wgw wgwVar) {
        this.d = wgwVar;
    }

    public void c() {
        a(this.d);
    }

    @Override // defpackage.sp40, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        switch (this.c) {
            case 0:
                wgw.D((wgw) this.d);
                return this.b.cancel(z);
            default:
                return super.cancel(z);
        }
    }

    public e840(Object obj) {
        this.d = obj;
    }
}
