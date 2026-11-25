package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class haf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rkj c;

    public /* synthetic */ haf(rkj rkjVar, byte b) {
        this.b = b;
        this.c = rkjVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        byte b = this.b;
        rkj rkjVar = this.c;
        switch (b) {
            case 0:
                fFloatValue = ((Number) rkjVar.getValue()).floatValue();
                break;
            case 1:
                fFloatValue = ((Number) rkjVar.getValue()).floatValue();
                break;
            case 2:
                fFloatValue = ((Number) rkjVar.getValue()).floatValue();
                break;
            default:
                fFloatValue = ((Number) rkjVar.getValue()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
