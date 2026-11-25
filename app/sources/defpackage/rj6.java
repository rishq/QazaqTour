package defpackage;

import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rj6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ rj6(String str, uhl uhlVar, byte b) {
        this.b = b;
        this.c = str;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.h(mivVar, a.c(new r47(str, new k9(uhlVar, (byte) 21))));
                break;
            default:
                String str2 = (String) obj;
                if (str2 != null) {
                    str = str2;
                }
                uhlVar.setValue(str);
                break;
        }
        return Unit.a;
    }
}
