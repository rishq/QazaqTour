package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kk6 implements Function0 {
    public final /* synthetic */ byte b;
    public final Function0 c;

    public /* synthetic */ kk6(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                function0.invoke();
                return Unit.a;
            case 1:
                return CollectionsKt.Q0((Iterable) function0.invoke());
            case 2:
                kuk kukVar = (kuk) function0.invoke();
                return kukVar instanceof s5 ? ((s5) kukVar).h() : kukVar;
            case 3:
                function0.invoke();
                return Unit.a;
            default:
                function0.invoke();
                return Unit.a;
        }
    }
}
