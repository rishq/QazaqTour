package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bbr implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cbr c;

    public /* synthetic */ bbr(cbr cbrVar, byte b) {
        this.b = b;
        this.c = cbrVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        cbr cbrVar = this.c;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                double dDoubleValue = ((Double) obj2).doubleValue();
                double dL = cbrVar.d.a.l(iIntValue);
                return Double.valueOf(((-dDoubleValue) / (dL >= 0.0d ? Math.max(1.0E-5d, dL) : Math.min(-1.0E-5d, dL))) / ((double) Math.max(1, cbrVar.c - 1)));
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                double dDoubleValue2 = ((Double) obj2).doubleValue();
                double dAbs = Math.abs(dDoubleValue2) / ixr.b(cbrVar.e.l(iIntValue2), 0.75d, 1.25d);
                id20 id20Var = cbrVar.a;
                return id20Var.l(iIntValue2) * dDoubleValue2 > 0.0d ? Double.valueOf(Math.abs(id20Var.l(iIntValue2)) + dAbs) : Double.valueOf(dAbs);
            default:
                int iIntValue3 = ((Integer) obj).intValue();
                double dDoubleValue3 = ((Double) obj2).doubleValue();
                double dL2 = (cbrVar.b.l(iIntValue3) + Math.abs(dDoubleValue3)) * ixr.b(cbrVar.e.l(iIntValue3), 0.75d, 1.25d);
                id20 id20Var2 = cbrVar.d.a;
                return id20Var2.l(iIntValue3) * dDoubleValue3 > 0.0d ? Double.valueOf(Math.abs(id20Var2.l(iIntValue3)) + dL2) : Double.valueOf(dL2);
        }
    }
}
