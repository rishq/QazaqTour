package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kht implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hqw c;

    public /* synthetic */ kht(hqw hqwVar, byte b) {
        this.b = b;
        this.c = hqwVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hqw hqwVar = this.c;
        switch (b) {
            case 0:
                eny enyVar = (eny) obj;
                enyVar.getClass();
                hqwVar.h(enyVar.b.f);
                break;
            case 1:
                eny enyVar2 = (eny) obj;
                enyVar2.getClass();
                hqwVar.h(enyVar2.b.f);
                break;
            case 2:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                hqwVar.h((int) (guhVar.g() & 4294967295L));
                break;
            case 3:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                hqwVar.h((int) (guhVar2.g() >> 32));
                break;
            case 4:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case 5:
                hqwVar.h((int) (((uug) obj).a >> 32));
                break;
            case 6:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 7:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case 8:
                guh guhVar3 = (guh) obj;
                guhVar3.getClass();
                hqwVar.h((int) (guhVar3.g() & 4294967295L));
                break;
            case 9:
                hqwVar.h((int) (((uug) obj).a >> 32));
                break;
            case 10:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 11:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 12:
                guh guhVar4 = (guh) obj;
                guhVar4.getClass();
                guh guhVarT = guhVar4.T();
                hqwVar.h(gmk.b(Float.intBitsToFloat((int) ((guhVarT != null ? guhVarT.w(guhVar4, 0L) : 0L) & 4294967295L))) + ((int) (guhVar4.g() & 4294967295L)));
                break;
            case 13:
                hqwVar.h(((Integer) obj).intValue());
                break;
            default:
                hqwVar.h(Math.max(hqwVar.g(), (int) (((uug) obj).a & 4294967295L)));
                break;
        }
        return Unit.a;
    }
}
