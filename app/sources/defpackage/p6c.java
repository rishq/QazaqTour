package defpackage;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p6c implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ v0g d;

    public /* synthetic */ p6c(Function2 function2, v0g v0gVar, byte b) {
        this.b = b;
        this.c = function2;
        this.d = v0gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        v0g v0gVar = this.d;
        Function2 function2 = this.c;
        switch (b) {
            case 0:
                ((View) obj).getClass();
                function2.invoke(v0gVar, Boolean.TRUE);
                break;
            default:
                ((View) obj).getClass();
                function2.invoke(v0gVar, Boolean.FALSE);
                break;
        }
        return Unit.a;
    }
}
