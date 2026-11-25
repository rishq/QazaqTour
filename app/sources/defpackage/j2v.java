package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j2v implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kmd c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ j2v(kmd kmdVar, Function0 function0, byte b) {
        this.b = b;
        this.c = kmdVar;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ((cih) obj).getClass();
        switch (b) {
            case 0:
                kmd.a(this.c);
                this.d.invoke();
                break;
            default:
                kmd.a(this.c);
                this.d.invoke();
                break;
        }
        return Unit.a;
    }
}
