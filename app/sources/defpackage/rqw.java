package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rqw extends n6x {
    public b3q c;
    public int d;

    public rqw(long j, b3q b3qVar) {
        super(j);
        this.c = b3qVar;
    }

    @Override // defpackage.n6x
    public final void a(n6x n6xVar) {
        n6xVar.getClass();
        rqw rqwVar = (rqw) n6xVar;
        synchronized (psg.i) {
            this.c = rqwVar.c;
            this.d = rqwVar.d;
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.n6x
    public final n6x b(long j) {
        return new rqw(j, this.c);
    }
}
