package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class lgd extends egd {
    public final ipr[] c;
    public final un8 d;
    public final int e;

    public lgd(ipr[] iprVarArr, un8 un8Var, int i) {
        this.c = iprVarArr;
        this.d = un8Var;
        this.e = i;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        ipr[] iprVarArr = this.c;
        int length = iprVarArr.length;
        if (length == 0) {
            laa.complete(xhxVar);
            return;
        }
        byte b = 1;
        if (length == 1) {
            iprVarArr[0].b(new ygd(xhxVar, new n030(this), b));
            return;
        }
        jgd jgdVar = new jgd(xhxVar, this.d, length, this.e);
        xhxVar.e(jgdVar);
        kgd[] kgdVarArr = jgdVar.d;
        for (int i = 0; i < length && !jgdVar.l && !jgdVar.j; i++) {
            iprVarArr[i].b(kgdVarArr[i]);
        }
    }
}
