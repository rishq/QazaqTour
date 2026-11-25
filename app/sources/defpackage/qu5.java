package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qu5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ qu5(boolean z, Function0 function0, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function0 function0 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    function0.invoke();
                }
                return Unit.a;
            case 1:
                if (z) {
                    function0.invoke();
                }
                return Unit.a;
            case 2:
                if (z) {
                    function0.invoke();
                }
                return Unit.a;
            case 3:
                if (z) {
                    function0.invoke();
                }
                return Unit.a;
            case 4:
                if (!z) {
                    function0.invoke();
                }
                return Unit.a;
            case 5:
                if (!z) {
                    function0.invoke();
                }
                return Unit.a;
            default:
                return Float.valueOf(z ? ((Number) function0.invoke()).floatValue() : 1.0f);
        }
    }
}
