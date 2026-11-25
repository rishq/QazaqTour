package defpackage;

import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m2i {
    public final TreeSet a = new TreeSet(new p((byte) 21));
    public long b;

    public final void a(tbw tbwVar, long j) {
        while (this.b + j > 10000000 && !this.a.isEmpty()) {
            ubw ubwVar = (ubw) this.a.first();
            synchronized (tbwVar) {
                ln1.F(!tbwVar.i);
                tbwVar.j(ubwVar);
            }
        }
    }

    public final void b(tbw tbwVar, ubw ubwVar) {
        this.a.add(ubwVar);
        this.b += ubwVar.d;
        a(tbwVar, 0L);
    }
}
