package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oc1 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ qc1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oc1(qc1 qc1Var, byte b) {
        super(1);
        this.h = b;
        this.i = qc1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        qc1 qc1Var = this.i;
        switch (b) {
            case 0:
                long jIntValue = ((Number) obj).intValue();
                return Integer.valueOf(((int) (qc1Var.e() >> 32)) - ((int) (qc1Var.d((4294967295L & jIntValue) | (jIntValue << 32), qc1Var.e()) >> 32)));
            default:
                int iIntValue = ((Number) obj).intValue();
                w5x w5xVar = (w5x) qc1Var.e.g(((nqw) qc1Var.a.d).getValue());
                long j = iIntValue;
                return Integer.valueOf((-((int) (qc1Var.d((j & 4294967295L) | (j << 32), w5xVar != null ? ((uug) w5xVar.getValue()).a : 0L) >> 32))) - iIntValue);
        }
    }
}
