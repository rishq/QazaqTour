package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class u2s extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ z2s i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u2s(z2s z2sVar, byte b) {
        super(0);
        this.h = b;
        this.i = z2sVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0132  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        zis zisVarJ;
        byte b = this.h;
        z2s z2sVar = this.i;
        switch (b) {
            case 0:
                ske skeVarD = z2sVar.d();
                if (skeVarD != null) {
                    return aij.r(skeVarD, z2sVar.h().a(skeVarD));
                }
                int i = fuu.a;
                return new n2s(false, yg8.g(0.0f, 0.0f), new m2s(yg8.g(0.0f, 0.0f), 0.0f), 0L, null, 0L);
            case 1:
                return new v2s(z2sVar);
            case 2:
                uhl uhlVar = z2sVar.h;
                uhl uhlVar2 = z2sVar.i;
                long j = ((bhw) ((nqw) uhlVar2).getValue()).a;
                if (j == 9205357640488583168L || bhw.f(j) || Intrinsics.f((mf30) ((nqw) uhlVar).getValue(), lf30.a)) {
                    z = false;
                } else {
                    long jD = ((mf30) ((nqw) uhlVar).getValue()).a(((bhw) ((nqw) uhlVar2).getValue()).a, (huh) ((nqw) z2sVar.g).getValue()).d();
                    if (jD == 9205357640488583168L || bhw.f(jD)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                n2s n2sVar = (n2s) z2sVar.a.getValue();
                ske skeVarD2 = z2sVar.d();
                if (skeVarD2 != null) {
                    zis zisVar = skeVarD2.d;
                    n2sVar.getClass();
                    int i2 = fo00.c;
                    long jA = go00.a(0.0f, 0.0f);
                    mng mngVar = new mng(n2sVar, HttpConstants.CR);
                    long jB = hzg.b(Float.intBitsToFloat((int) (jA >> 32)) * bhw.e(zisVar.d()), Float.intBitsToFloat((int) (jA & 4294967295L)) * bhw.c(zisVar.d()));
                    zisVarJ = ((zis) mngVar.invoke(zisVar.j((-9223372034707292160L) ^ jB))).j(jB);
                } else {
                    zisVarJ = null;
                }
                if (zisVarJ != null) {
                    return zisVarJ;
                }
                if (((nqw) z2sVar.l).getValue() == null) {
                    return zis.e;
                }
                rbc.f();
                return null;
            default:
                ske skeVarD3 = z2sVar.d();
                if (skeVarD3 == null) {
                    return null;
                }
                qke qkeVarA = z2sVar.h().a(skeVarD3);
                long j2 = skeVarD3.b;
                float fA = z2sVar.i().b.a(j2) / cb60.D(j2);
                hf30 hf30Var = z2sVar.i().b;
                float fMax = Math.max(hf30Var.a, hf30Var.a(j2)) / cb60.D(j2);
                float fC = ixr.c(qkeVarA.b, fA, fMax);
                return Float.valueOf((Float.compare(fC, fA) == 0 && Float.compare(fA, fMax) == 0) ? 1.0f : ixr.c((fC - fA) / (fMax - fA), 0.0f, 1.0f));
        }
    }
}
