package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ldb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a6a c;

    public /* synthetic */ ldb(a6a a6aVar, byte b) {
        this.b = b;
        this.c = a6aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        a6a a6aVar = this.c;
        switch (b) {
            case 0:
                a6aVar.d(odb.a);
                break;
            case 1:
                a6aVar.d(ndb.a);
                break;
            case 2:
                a6aVar.d(mdb.a);
                break;
            case 3:
                a6aVar.d(g2m.a);
                break;
            case 4:
                a6aVar.d(h2m.a);
                break;
            case 5:
                a6aVar.d(kom.a);
                break;
            default:
                a6aVar.d(wuv.a);
                break;
        }
        return Unit.a;
    }
}
