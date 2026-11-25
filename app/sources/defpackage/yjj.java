package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yjj extends fz {
    @Override // defpackage.fz
    public final long b(w4n w4nVar, long j) {
        ekj ekjVarG1 = w4nVar.g1();
        ekjVarG1.getClass();
        long j2 = ekjVarG1.q;
        return z1o.i((((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32), j);
    }

    @Override // defpackage.fz
    public final Map c(w4n w4nVar) {
        ekj ekjVarG1 = w4nVar.g1();
        ekjVarG1.getClass();
        return ekjVarG1.Q0().a();
    }

    @Override // defpackage.fz
    public final int d(w4n w4nVar, az azVar) {
        ekj ekjVarG1 = w4nVar.g1();
        ekjVarG1.getClass();
        return ekjVarG1.Z(azVar);
    }
}
