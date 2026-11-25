package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rc1 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fqw c;

    public /* synthetic */ rc1(fqw fqwVar, byte b) {
        this.b = b;
        this.c = fqwVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        fqw fqwVar = this.c;
        switch (b) {
            case 0:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                fqwVar.h(Float.intBitsToFloat((int) (guhVar.C(0L) & 4294967295L)));
                break;
            case 1:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                fqwVar.h((((int) (4294967295L & guhVar2.g())) / 2.0f) / ((int) (guhVar2.g() >> 32)));
                break;
            case 2:
                fqwVar.h((int) (((uug) obj).a >> 32));
                break;
            case 3:
                guh guhVar3 = (guh) obj;
                guhVar3.getClass();
                fqwVar.h(szr.j(guhVar3).d);
                break;
            case 4:
                fqwVar.h(((Float) obj).floatValue());
                break;
            case 5:
                fqwVar.h(((Float) obj).floatValue());
                break;
            case 6:
                fqwVar.h(((Float) obj).floatValue());
                break;
            default:
                guh guhVar4 = (guh) obj;
                guhVar4.getClass();
                fqwVar.h((int) (guhVar4.g() & 4294967295L));
                break;
        }
        return Unit.a;
    }
}
