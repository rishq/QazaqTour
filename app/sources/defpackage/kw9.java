package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kw9 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hb1 c;

    public /* synthetic */ kw9(hb1 hb1Var, byte b) {
        this.b = b;
        this.c = hb1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hb1 hb1Var = this.c;
        switch (b) {
            case 0:
                ((j39) obj).getClass();
                return new mug(((long) gmk.b(((Number) hb1Var.e()).floatValue())) & 4294967295L);
            case 1:
                ((j39) obj).getClass();
                int iB = gmk.b(((Number) hb1Var.e()).floatValue());
                if (iB < 0) {
                    iB = 0;
                }
                return new mug(((long) iB) & 4294967295L);
            case 2:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.c(((Number) hb1Var.e()).floatValue());
                return Unit.a;
            case 3:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.c(((Number) hb1Var.e()).floatValue());
                return Unit.a;
            case 4:
                rdt rdtVar3 = (rdt) obj;
                rdtVar3.getClass();
                rdtVar3.c(((Number) hb1Var.e()).floatValue());
                return Unit.a;
            case 5:
                rdt rdtVar4 = (rdt) obj;
                rdtVar4.getClass();
                rdtVar4.r(((Number) hb1Var.e()).floatValue());
                return Unit.a;
            case 6:
                rdt rdtVar5 = (rdt) obj;
                rdtVar5.getClass();
                rdtVar5.s(((Number) hb1Var.e()).floatValue());
                rdtVar5.v(((Number) hb1Var.e()).floatValue());
                return Unit.a;
            case 7:
                rdt rdtVar6 = (rdt) obj;
                rdtVar6.getClass();
                rdtVar6.c(((Number) hb1Var.e()).floatValue());
                return Unit.a;
            case 8:
                rdt rdtVar7 = (rdt) obj;
                rdtVar7.getClass();
                rdtVar7.c(((Number) hb1Var.e()).floatValue());
                return Unit.a;
            default:
                rdt rdtVar8 = (rdt) obj;
                rdtVar8.getClass();
                rdtVar8.c(((Number) hb1Var.e()).floatValue());
                return Unit.a;
        }
    }
}
