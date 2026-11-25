package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sp3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ sp3(String str, Function0 function0, byte b) {
        this.b = b;
        this.c = str;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function0 function0 = this.d;
        String str = this.c;
        miv mivVar = (miv) obj;
        switch (b) {
            case 0:
                mivVar.getClass();
                jiv.c(mivVar, str, new aj(function0, (byte) 3));
                break;
            default:
                jiv.g(mivVar, str);
                jiv.c(mivVar, null, new k6k(function0, (byte) 4));
                break;
        }
        return Unit.a;
    }
}
