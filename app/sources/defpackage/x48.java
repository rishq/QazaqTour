package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x48 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;

    public /* synthetic */ x48(float f, byte b) {
        this.b = b;
        this.c = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 1;
        float f = this.c;
        switch (b) {
            case 0:
                ((Integer) obj).getClass();
                return Float.valueOf(f);
            case 1:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.x(pwt.b(f));
                rdtVar.f(true);
                return Unit.a;
            case 2:
                f7w f7wVar = (f7w) obj;
                f7wVar.getClass();
                return new fp9(f7wVar == f7w.Expanded ? f : 0.0f);
            case 3:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.r(f);
                return Unit.a;
            case 4:
                rdt rdtVar3 = (rdt) obj;
                rdtVar3.getClass();
                rdtVar3.c(f);
                rdtVar3.v(f);
                return Unit.a;
            case 5:
                f7w f7wVar2 = (f7w) obj;
                f7wVar2.getClass();
                return new fp9(f7wVar2 == f7w.Expanded ? f : 0.0f);
            case 6:
                rdt rdtVar4 = (rdt) obj;
                rdtVar4.getClass();
                rdtVar4.f(true);
                rdtVar4.x(new z03(f, b2));
                return Unit.a;
            case 7:
                rdt rdtVar5 = (rdt) obj;
                rdtVar5.getClass();
                rdtVar5.c(f);
                return Unit.a;
            case 8:
                rdt rdtVar6 = (rdt) obj;
                rdtVar6.getClass();
                rdtVar6.s(f);
                rdtVar6.v(f);
                rdtVar6.A(go00.a(0.0f, 0.0f));
                return Unit.a;
            case 9:
                rdt rdtVar7 = (rdt) obj;
                rdtVar7.getClass();
                rdtVar7.r(f);
                return Unit.a;
            case 10:
                rdt rdtVar8 = (rdt) obj;
                rdtVar8.getClass();
                rdtVar8.c(f);
                return Unit.a;
            case 11:
                rdt rdtVar9 = (rdt) obj;
                rdtVar9.getClass();
                rdtVar9.c(f);
                return Unit.a;
            case 12:
                rdt rdtVar10 = (rdt) obj;
                rdtVar10.getClass();
                rdtVar10.s(f);
                rdtVar10.v(f);
                rdtVar10.A(go00.a(0.0f, 0.0f));
                return Unit.a;
            case 13:
                f7w f7wVar3 = (f7w) obj;
                f7wVar3.getClass();
                return new fp9(f7wVar3 == f7w.Expanded ? f : 0.0f);
            default:
                rdt rdtVar11 = (rdt) obj;
                rdtVar11.getClass();
                rdtVar11.c(f);
                return Unit.a;
        }
    }
}
