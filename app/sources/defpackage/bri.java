package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bri implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ mtk c;

    public /* synthetic */ bri(mtk mtkVar, byte b) {
        this.b = b;
        this.c = mtkVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        mtk mtkVar = this.c;
        switch (b) {
            case 0:
                mtkVar.k(obj);
                break;
            default:
                mtkVar.k(obj);
                break;
        }
        return Unit.a;
    }
}
