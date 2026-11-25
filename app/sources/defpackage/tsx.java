package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tsx implements ufu {
    public final q0e b;
    public final String c;
    public boolean d;

    public tsx(q0e q0eVar, String str) {
        this.b = q0eVar;
        this.c = str;
    }

    public final void a() {
        if (this.d) {
            szi.a0(21, "statement is closed");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public void reset() {
        a();
    }

    @Override // defpackage.ufu
    public void v() {
        a();
    }
}
