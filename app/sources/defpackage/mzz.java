package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mzz implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fet c;

    public /* synthetic */ mzz(fet fetVar, byte b) {
        this.b = b;
        this.c = fetVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        fet fetVar = this.c;
        switch (b) {
            case 0:
                ((b40) obj).getClass();
                break;
            default:
                ((Throwable) obj).getClass();
                break;
        }
        return fetVar;
    }
}
