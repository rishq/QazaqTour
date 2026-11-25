package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p1z implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ w5x d;

    public /* synthetic */ p1z(Function1 function1, w5x w5xVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        w5x w5xVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke((List) w5xVar.getValue());
                break;
            default:
                function1.invoke(Integer.valueOf(((Number) w5xVar.getValue()).intValue()));
                break;
        }
        return Unit.a;
    }
}
