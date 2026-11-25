package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h4b implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ p5b d;

    public /* synthetic */ h4b(Function1 function1, p5b p5bVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = p5bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        p5b p5bVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(p5bVar);
                break;
            case 1:
                function1.invoke(p5bVar);
                break;
            case 2:
                function1.invoke(p5bVar);
                break;
            case 3:
                function1.invoke(p5bVar);
                break;
            default:
                function1.invoke(p5bVar);
                break;
        }
        return Unit.a;
    }
}
