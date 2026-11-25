package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vb20 {
    public static final cb3 a = new cb3(d2o.a, 0, 0);

    public static final uo00 a(np20 np20Var, vf1 vf1Var) {
        uo00 uo00VarA = np20Var.a(vf1Var);
        int length = vf1Var.c.length();
        vf1 vf1Var2 = uo00VarA.a;
        e2o e2oVar = uo00VarA.b;
        int length2 = vf1Var2.c.length();
        int iMin = Math.min(length, 100);
        for (int i = 0; i < iMin; i++) {
            b(e2oVar.e(i), length2, i);
        }
        b(e2oVar.e(length), length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < iMin2; i2++) {
            c(e2oVar.d(i2), length, i2);
        }
        c(e2oVar.d(length2), length, length2);
        return new uo00(vf1Var2, new cb3(e2oVar, vf1Var.c.length(), vf1Var2.c.length()));
    }

    public static final void b(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbS = d6e.s(i3, i, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, ");
        sbS.append(i2);
        sbS.append(']');
        jmg.c(sbS.toString());
    }

    public static final void c(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbS = d6e.s(i3, i, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, ");
        sbS.append(i2);
        sbS.append(']');
        jmg.c(sbS.toString());
    }
}
