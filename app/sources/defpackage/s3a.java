package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s3a implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ uhl e;

    public /* synthetic */ s3a(Function1 function1, uhl uhlVar, uhl uhlVar2, byte b) {
        this.b = b;
        this.c = function1;
        this.d = uhlVar;
        this.e = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.e;
        uhl uhlVar2 = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                uhlVar2.setValue(Boolean.FALSE);
                function1.invoke((String) uhlVar.getValue());
                break;
            case 1:
                uhlVar2.setValue(Boolean.FALSE);
                function1.invoke((String) uhlVar.getValue());
                break;
            default:
                function1.invoke(new drr((String) uhlVar2.getValue(), (String) uhlVar.getValue()));
                break;
        }
        return Unit.a;
    }
}
