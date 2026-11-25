package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lqm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ drm c;

    public /* synthetic */ lqm(drm drmVar, byte b) {
        this.b = b;
        this.c = drmVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        byte b = this.b;
        drm drmVar = this.c;
        switch (b) {
            case 0:
                zyr zyrVar = (zyr) obj;
                e6x e6xVar = drmVar.j;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, crm.a((crm) value, null, 0L, null, zyrVar, false, false, 0, 119)));
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e6x e6xVar2 = drmVar.j;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, crm.a((crm) value2, null, 0L, null, null, zBooleanValue, false, 0, 111)));
                break;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                e6x e6xVar3 = drmVar.j;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, crm.a((crm) value3, null, 0L, null, null, false, zBooleanValue2, 0, 95)));
                break;
            default:
                int iIntValue = ((Number) obj).intValue();
                e6x e6xVar4 = drmVar.j;
                do {
                    value4 = e6xVar4.getValue();
                } while (!e6xVar4.k(value4, crm.a((crm) value4, null, 0L, null, null, false, false, iIntValue, 63)));
                break;
        }
        return Unit.a;
    }
}
