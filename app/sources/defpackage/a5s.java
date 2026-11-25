package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a5s implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ yhz d;

    public /* synthetic */ a5s(Function1 function1, yhz yhzVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = yhzVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                this.c.invoke(new v30(this.d.a));
                break;
            default:
                this.c.invoke(new v30(this.d.a));
                break;
        }
        return Unit.a;
    }
}
