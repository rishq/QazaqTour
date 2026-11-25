package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lu3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zyo c;
    public final /* synthetic */ vge d;

    public /* synthetic */ lu3(zyo zyoVar, vge vgeVar, byte b) {
        this.b = b;
        this.c = zyoVar;
        this.d = vgeVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        vge vgeVar = this.d;
        zyo zyoVar = this.c;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                zyoVar.e(vgeVar, iIntValue, iIntValue2);
                break;
            default:
                zyoVar.e(vgeVar, iIntValue, iIntValue2);
                break;
        }
        return Unit.a;
    }
}
