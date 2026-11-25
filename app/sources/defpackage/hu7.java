package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hu7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w2l c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function0 f;

    public /* synthetic */ hu7(w2l w2lVar, Function0 function0, Function0 function1, Function0 function2, int i, byte b) {
        this.b = b;
        this.c = w2lVar;
        this.d = function0;
        this.e = function1;
        this.f = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(3073);
                this.c.K0(this.d, this.e, this.f, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(3073);
                this.c.L0(this.d, this.e, this.f, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }
}
