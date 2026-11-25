package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vl implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;

    public /* synthetic */ vl(tfg tfgVar, byte b) {
        this.b = b;
        this.c = tfgVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int size;
        byte b = this.b;
        tfg tfgVar = this.c;
        switch (b) {
            case 0:
                size = tfgVar.b.size();
                break;
            default:
                size = tfgVar.b.size();
                break;
        }
        return Integer.valueOf(size);
    }
}
