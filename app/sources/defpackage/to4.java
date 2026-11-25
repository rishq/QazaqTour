package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class to4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ to4(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        String str = this.c;
        miv mivVar = (miv) obj;
        switch (b) {
            case 0:
                mivVar.getClass();
                jiv.g(mivVar, str);
                break;
            case 1:
                jiv.g(mivVar, str);
                jiv.k(mivVar, 5);
                break;
            default:
                dgh[] dghVarArr = jiv.a;
                mivVar.d(hiv.M, str);
                break;
        }
        return Unit.a;
    }
}
