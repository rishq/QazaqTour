package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l94 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;

    public /* synthetic */ l94(tfg tfgVar, byte b) {
        this.b = b;
        this.c = tfgVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        tfg tfgVar = this.c;
        switch (b) {
            case 0:
                tfgVar.get(((Number) obj).intValue());
                return null;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                tfgVar.get(iIntValue);
                return new mr9(iIntValue);
            case 2:
                tfgVar.get(((Number) obj).intValue());
                return null;
            case 3:
                tfgVar.get(((Number) obj).intValue());
                return null;
            case 4:
                tfgVar.get(((Number) obj).intValue());
                return null;
            case 5:
                tfgVar.get(((Number) obj).intValue());
                return null;
            default:
                tfgVar.get(((Number) obj).intValue());
                return null;
        }
    }
}
