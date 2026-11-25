package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yab implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uab c;
    public final /* synthetic */ kab d;

    public /* synthetic */ yab(uab uabVar, kab kabVar, byte b) {
        this.b = b;
        this.c = uabVar;
        this.d = kabVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        kab kabVar = this.d;
        uab uabVar = this.c;
        cpy cpyVar = (cpy) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                cpyVar.getClass();
                uabVar.W(iIntValue, cpyVar, ((hab) kabVar).a);
                break;
            default:
                cpyVar.getClass();
                uabVar.W(iIntValue, cpyVar, ((hab) kabVar).a);
                break;
        }
        return Unit.a;
    }
}
