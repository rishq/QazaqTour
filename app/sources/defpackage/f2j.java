package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f2j implements nzn {
    public final b2j b;
    public final c2j c;
    public boolean d = false;

    public f2j(b2j b2jVar, c2j c2jVar) {
        this.b = b2jVar;
        this.c = c2jVar;
    }

    @Override // defpackage.nzn
    public final void a(Object obj) {
        this.d = true;
        this.c.onLoadFinished(this.b, obj);
    }

    public final String toString() {
        return this.c.toString();
    }
}
