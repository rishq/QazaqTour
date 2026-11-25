package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pc1 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ qc1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pc1(qc1 qc1Var, byte b) {
        super(1);
        this.h = b;
        this.i = qc1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        byte b = this.h;
        qc1 qc1Var = this.i;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                long j2 = iIntValue;
                return Integer.valueOf((-((int) (qc1Var.d((j2 & 4294967295L) | (j2 << 32), qc1Var.e()) >> 32))) - iIntValue);
            case 1:
                long jIntValue = ((Number) obj).intValue();
                return Integer.valueOf(((int) (qc1Var.e() & 4294967295L)) - ((int) (qc1Var.d((jIntValue & 4294967295L) | (jIntValue << 32), qc1Var.e()) & 4294967295L)));
            case 2:
                int iIntValue2 = ((Number) obj).intValue();
                long j3 = iIntValue2;
                return Integer.valueOf((-((int) (qc1Var.d((j3 & 4294967295L) | (j3 << 32), qc1Var.e()) & 4294967295L))) - iIntValue2);
            case 3:
                int iIntValue3 = ((Number) obj).intValue();
                w5x w5xVar = (w5x) qc1Var.e.g(((nqw) qc1Var.a.d).getValue());
                j = w5xVar != null ? ((uug) w5xVar.getValue()).a : 0L;
                long j4 = iIntValue3;
                return Integer.valueOf((-((int) (qc1Var.d((4294967295L & j4) | (j4 << 32), j) >> 32))) + ((int) (j >> 32)));
            case 4:
                int iIntValue4 = ((Number) obj).intValue();
                w5x w5xVar2 = (w5x) qc1Var.e.g(((nqw) qc1Var.a.d).getValue());
                long j5 = iIntValue4;
                return Integer.valueOf((-((int) (qc1Var.d((j5 & 4294967295L) | (j5 << 32), w5xVar2 != null ? ((uug) w5xVar2.getValue()).a : 0L) & 4294967295L))) - iIntValue4);
            default:
                int iIntValue5 = ((Number) obj).intValue();
                w5x w5xVar3 = (w5x) qc1Var.e.g(((nqw) qc1Var.a.d).getValue());
                j = w5xVar3 != null ? ((uug) w5xVar3.getValue()).a : 0L;
                long j6 = iIntValue5;
                return Integer.valueOf((-((int) (qc1Var.d((j6 & 4294967295L) | (j6 << 32), j) & 4294967295L))) + ((int) (j & 4294967295L)));
        }
    }
}
