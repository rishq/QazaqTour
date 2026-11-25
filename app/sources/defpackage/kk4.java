package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kk4 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ kk4(Function1 function1, boolean z) {
        this.b = (byte) 2;
        this.d = z;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        boolean z = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.a;
            case 1:
                function1.invoke(Boolean.valueOf(!z));
                return Boolean.TRUE;
            case 2:
                if (!z) {
                    function1.invoke(new lzm(null));
                }
                return Unit.a;
            case 3:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.a;
            case 4:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.a;
            case 5:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.a;
            case 6:
                function1.invoke(new k7y(z));
                return Unit.a;
            case 7:
                function1.invoke(Boolean.valueOf(!z));
                return Unit.a;
            default:
                function1.invoke(new lsz(new jsz(z)));
                return Unit.a;
        }
    }

    public /* synthetic */ kk4(byte b, Function1 function1, boolean z) {
        this.b = b;
        this.c = function1;
        this.d = z;
    }
}
