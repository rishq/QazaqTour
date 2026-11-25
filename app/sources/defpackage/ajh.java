package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ajh {
    public final zih a;
    public final tgh b;
    public boolean c;
    public double d = 1.0d;

    public ajh(zih zihVar) {
        this.a = zihVar;
        bjh bjhVar = zihVar.a;
        tgh tghVar = new tgh(bjhVar.variableCount() * 3, 3);
        tghVar.g.f(si3.J(bjhVar, 1.0d).c);
        bjhVar.getClass();
        int iVariableCount = bjhVar.variableCount();
        int i = iVariableCount * 3;
        if (i < 1) {
            k530.l("Matrix.zeros: n, m must be positive integers");
            throw null;
        }
        int i2 = iVariableCount * 9;
        double[] dArr = new double[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            dArr[i3] = 0.0d;
        }
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = i4 * iVariableCount;
            if (i4 < 0 || i5 < 0 || i4 >= 3 || i5 >= i) {
                k530.l("Matrix.set: Index out of bounds");
                throw null;
            }
            dArr[(i4 * i) + i5] = 1.0d;
        }
        tghVar.j.f(dArr);
        this.b = tghVar;
    }
}
