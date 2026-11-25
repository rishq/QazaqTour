package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zgn extends qgn {
    public final njn[] b;
    public final Iterable c;
    public final x3e d;
    public final int e;

    public zgn(njn[] njnVarArr, Iterable iterable, x3e x3eVar, int i) {
        this.b = njnVarArr;
        this.c = iterable;
        this.d = x3eVar;
        this.e = i;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        int length;
        njn[] njnVarArr = this.b;
        if (njnVarArr == null) {
            njnVarArr = new njn[8];
            length = 0;
            for (njn njnVar : this.c) {
                if (length == njnVarArr.length) {
                    njn[] njnVarArr2 = new njn[(length >> 2) + length];
                    System.arraycopy(njnVarArr, 0, njnVarArr2, 0, length);
                    njnVarArr = njnVarArr2;
                }
                njnVarArr[length] = njnVar;
                length++;
            }
        } else {
            length = njnVarArr.length;
        }
        if (length == 0) {
            v9a.complete(mznVar);
            return;
        }
        ygn ygnVar = new ygn(mznVar, this.d, length, this.e);
        xgn[] xgnVarArr = ygnVar.d;
        int length2 = xgnVarArr.length;
        ygnVar.b.c(ygnVar);
        for (int i = 0; i < length2 && !ygnVar.h && !ygnVar.g; i++) {
            njnVarArr[i].b(xgnVarArr[i]);
        }
    }
}
