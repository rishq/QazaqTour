package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class epa extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ hpa i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ epa(hpa hpaVar, long j, byte b) {
        super(1);
        this.h = b;
        this.i = hpaVar;
        this.j = j;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jC;
        int i;
        byte b = this.h;
        hpa hpaVar = this.i;
        switch (b) {
            case 0:
                int i2 = cpa.a[((roa) obj).ordinal()];
                long j = this.j;
                if (i2 != 1) {
                    if (i2 == 2) {
                        ah4 ah4Var = hpaVar.u.a.c;
                        if (ah4Var != null) {
                            j = ((uug) ah4Var.b.invoke(new uug(j))).a;
                        }
                    } else {
                        if (i2 != 3) {
                            k530.a();
                            return null;
                        }
                        ah4 ah4Var2 = hpaVar.v.a.c;
                        if (ah4Var2 != null) {
                            j = ((uug) ah4Var2.b.invoke(new uug(j))).a;
                        }
                    }
                }
                return new uug(j);
            default:
                roa roaVar = (roa) obj;
                if (hpaVar.z == null || hpaVar.e1() == null || Intrinsics.f(hpaVar.z, hpaVar.e1()) || (i = cpa.a[roaVar.ordinal()]) == 1 || i == 2) {
                    jC = 0;
                } else {
                    if (i != 3) {
                        k530.a();
                        return null;
                    }
                    ah4 ah4Var3 = hpaVar.v.a.c;
                    if (ah4Var3 != null) {
                        Function1 function1 = ah4Var3.b;
                        long j2 = this.j;
                        long j3 = ((uug) function1.invoke(new uug(j2))).a;
                        zy zyVarE1 = hpaVar.e1();
                        zyVarE1.getClass();
                        huh huhVar = huh.Ltr;
                        long jA = ((ka3) zyVarE1).a(j2, j3, huhVar);
                        zy zyVar = hpaVar.z;
                        zyVar.getClass();
                        jC = mug.c(jA, zyVar.a(j2, j3, huhVar));
                    } else {
                        jC = 0;
                    }
                }
                return new mug(jC);
        }
    }
}
