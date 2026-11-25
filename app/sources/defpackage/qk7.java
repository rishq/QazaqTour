package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qk7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gl7 c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ qk7(gl7 gl7Var, Function0 function0, byte b) {
        this.b = b;
        this.c = gl7Var;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                if (this.c.e) {
                    this.d.invoke();
                }
                break;
            default:
                if (this.c.e) {
                    this.d.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
