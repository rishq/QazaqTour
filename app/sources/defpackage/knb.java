package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class knb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ kmd d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ knb(String str, kmd kmdVar, Function0 function0, byte b) {
        this.b = b;
        this.c = str;
        this.d = kmdVar;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                if (this.c.length() == 0) {
                    kmd.a(this.d);
                }
                this.e.invoke();
                break;
            default:
                if (this.c.length() == 0) {
                    kmd.a(this.d);
                }
                this.e.invoke();
                break;
        }
        return Unit.a;
    }
}
