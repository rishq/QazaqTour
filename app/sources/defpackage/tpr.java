package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tpr implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ypr c;

    public /* synthetic */ tpr(ypr yprVar, byte b) {
        this.b = b;
        this.c = yprVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ypr yprVar = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(yprVar.a() / yprVar.c() < 1.0f ? 0.3f : 1.0f);
            default:
                return Float.valueOf(yprVar.f.g() * 0.5f);
        }
    }
}
