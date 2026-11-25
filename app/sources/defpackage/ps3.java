package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ps3 implements Iterator {
    public final /* synthetic */ byte b;
    public int c;
    public Iterable d;

    public ps3(cu30 cu30Var) {
        this.b = (byte) 1;
        this.d = cu30Var;
        this.c = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                return this.c < ((qs3) this.d).f.size();
            default:
                return this.c < ((cu30) this.d).q();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.b) {
            case 0:
                ns3 ns3Var = (ns3) ((qs3) this.d).f.get(this.c);
                this.c++;
                return ns3Var;
            default:
                int i = this.c;
                cu30 cu30Var = (cu30) this.d;
                int iQ = cu30Var.q();
                int i2 = this.c;
                if (i < iQ) {
                    this.c = i2 + 1;
                    return cu30Var.n(i2);
                }
                wg3.r(fbu.f(i2, "Out of bounds index: "));
                return null;
        }
    }
}
