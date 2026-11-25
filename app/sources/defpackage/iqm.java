package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iqm implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ iqm(Function1 function1, long j, byte b) {
        this.b = b;
        this.c = function1;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                this.c.invoke(new yqm(this.d));
                break;
            case 1:
                this.c.invoke(new yqm(this.d));
                break;
            default:
                this.c.invoke(new v30(this.d));
                break;
        }
        return Unit.a;
    }
}
