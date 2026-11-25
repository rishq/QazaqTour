package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g32 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hqw c;

    public /* synthetic */ g32(hqw hqwVar, byte b) {
        this.b = b;
        this.c = hqwVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hqw hqwVar = this.c;
        switch (b) {
            case 0:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case 1:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case 2:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case 3:
                uug uugVar = (uug) obj;
                if (((int) (uugVar.a & 4294967295L)) > hqwVar.g()) {
                    hqwVar.h((int) (uugVar.a & 4294967295L));
                }
                break;
            case 4:
                uug uugVar2 = (uug) obj;
                if (((int) (uugVar2.a & 4294967295L)) > hqwVar.g()) {
                    hqwVar.h((int) (uugVar2.a & 4294967295L));
                }
                break;
            case 5:
                ((i72) obj).getClass();
                hqwVar.h(hqwVar.g() + 1);
                break;
            case 6:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 7:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 8:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 9:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case 10:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                hqwVar.h((int) (guhVar.g() & 4294967295L));
                break;
            case 11:
                ikf ikfVar = (ikf) obj;
                ikfVar.getClass();
                hqwVar.h(ikfVar.c);
                break;
            case 12:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case 13:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 14:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 15:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                hqwVar.h((int) (guhVar2.g() & 4294967295L));
                break;
            case 16:
                guh guhVar3 = (guh) obj;
                guhVar3.getClass();
                hqwVar.h((int) (guhVar3.g() & 4294967295L));
                break;
            case 17:
                hqwVar.h((int) (((uug) obj).a >> 32));
                break;
            case 18:
                hqwVar.h((int) (((uug) obj).a >> 32));
                break;
            case 19:
                hqwVar.h((int) (((uug) obj).a >> 32));
                break;
            case 20:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 21:
                hqwVar.h((int) (((uug) obj).a & 4294967295L));
                break;
            case 22:
                guh guhVar4 = (guh) obj;
                guhVar4.getClass();
                hqwVar.h((int) (guhVar4.g() & 4294967295L));
                break;
            case 23:
                hqwVar.h((int) (((uug) obj).a >> 32));
                break;
            case 24:
                guh guhVar5 = (guh) obj;
                guhVar5.getClass();
                hqwVar.h((int) (guhVar5.g() & 4294967295L));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                hqwVar.h(((Integer) obj).intValue());
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                hqwVar.h(((Integer) obj).intValue());
                break;
            default:
                guh guhVar6 = (guh) obj;
                guhVar6.getClass();
                hqwVar.h((int) (guhVar6.g() & 4294967295L));
                break;
        }
        return Unit.a;
    }
}
