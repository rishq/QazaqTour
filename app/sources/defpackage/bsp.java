package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bsp implements txs {
    public final Set b;
    public final cil c = new cil(new uxs[16]);

    public bsp(Set set) {
        this.b = set;
    }

    @Override // defpackage.txs
    public final void d() {
        cil cilVar = this.c;
        Object[] objArr = cilVar.b;
        int i = cilVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            txs txsVar = ((ade) ((uxs) objArr[i2])).a;
            this.b.remove(txsVar);
            txsVar.d();
        }
    }

    @Override // defpackage.txs
    public final void i() {
    }

    @Override // defpackage.txs
    public final void k() {
    }
}
