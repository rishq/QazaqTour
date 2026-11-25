package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s6x extends n6x {
    public c3q c;
    public int d;

    public s6x(long j, c3q c3qVar) {
        super(j);
        this.c = c3qVar;
    }

    @Override // defpackage.n6x
    public final void a(n6x n6xVar) {
        synchronized (keh.f) {
            n6xVar.getClass();
            this.c = ((s6x) n6xVar).c;
            this.d = ((s6x) n6xVar).d;
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.n6x
    public final n6x b(long j) {
        return new s6x(j, this.c);
    }
}
