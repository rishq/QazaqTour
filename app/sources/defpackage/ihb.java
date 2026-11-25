package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ihb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uad c;

    public /* synthetic */ ihb(uad uadVar, byte b) {
        this.b = b;
        this.c = uadVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        uad uadVar = this.c;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        switch (b) {
            case 0:
                str.getClass();
                uadVar.J4(new k8d(str, zBooleanValue));
                break;
            case 1:
                str.getClass();
                uadVar.J4(new k8d(str, zBooleanValue));
                break;
            default:
                str.getClass();
                uadVar.J4(new k8d(str, zBooleanValue));
                break;
        }
        return Unit.a;
    }
}
