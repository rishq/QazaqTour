package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uq implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ks c;

    public /* synthetic */ uq(ks ksVar, byte b) {
        this.b = b;
        this.c = ksVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ks ksVar = this.c;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                Integer num = (Integer) ksVar.h().get(ksVar.c);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                int iB = gmk.b(ksVar.l());
                if (iB <= iIntValue2) {
                    iIntValue2 = iB;
                }
                return Integer.valueOf(iIntValue2);
            case 2:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                ksVar.n = guhVar;
                return Unit.a;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((nqw) ksVar.e).setValue(bool);
                return Unit.a;
            case 4:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                Integer num2 = (Integer) CollectionsKt.g0(ksVar.h().values());
                int iIntValue3 = num2 != null ? num2.intValue() : 0;
                float fJ = ksVar.j() - ksVar.i();
                float f = iIntValue3;
                if (fJ > f) {
                    fJ = f;
                }
                rdtVar.C(ixr.c((Float.intBitsToFloat((int) (rdtVar.s & 4294967295L)) - fJ) - ksVar.i.g(), 0.0f, Float.intBitsToFloat((int) (rdtVar.s & 4294967295L))));
                float fA = scj.A(ksVar) * rdtVar.t.b() * 24.0f;
                owt owtVar = pwt.a;
                rdtVar.x(new owt(new zsr(fA), new zsr(fA), new zsr(0.0f), new zsr(0.0f)));
                rdtVar.f(true);
                return Unit.a;
            case 5:
                w6w w6wVar = (w6w) obj;
                w6wVar.getClass();
                return w6wVar.a(ksVar.k());
            case 6:
                float fC = ixr.c(ksVar.f() + ((Float) obj).floatValue(), 0.0f, ksVar.m.g());
                float f2 = fC - ksVar.f();
                ksVar.l.h(fC);
                return Float.valueOf(f2);
            case 7:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.c(ksVar.e(f7w.Collapsed, f7w.MidExpanded));
                return Unit.a;
            case 8:
                rdt rdtVar3 = (rdt) obj;
                rdtVar3.getClass();
                rdtVar3.c(ksVar.e(f7w.Hidden, f7w.MidExpanded));
                return Unit.a;
            default:
                rdt rdtVar4 = (rdt) obj;
                rdtVar4.getClass();
                rdtVar4.c(Math.max(0.01f, scj.A(ksVar)));
                return Unit.a;
        }
    }
}
