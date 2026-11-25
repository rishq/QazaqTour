package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class uyo implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ uyo(int i, int i2, byte b) {
        this.b = b;
        this.c = i;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.d;
        int i2 = this.c;
        miv mivVar = (miv) obj;
        switch (b) {
            case 0:
                mivVar.getClass();
                jiv.j(mivVar, new cfr(i2, new or4(0.0f, i), i));
                break;
            default:
                mivVar.getClass();
                jiv.j(mivVar, new cfr(i2, new or4(0.0f, i), i));
                break;
        }
        return Unit.a;
    }
}
