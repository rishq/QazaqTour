package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tt20 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qt20 c;
    public final /* synthetic */ du20 d;

    public /* synthetic */ tt20(byte b, qt20 qt20Var, du20 du20Var) {
        this.b = b;
        this.c = qt20Var;
        this.d = du20Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                this.c.Q2(((cu20) this.d).a);
                break;
            case 1:
                this.c.s1(((cu20) this.d).a);
                break;
            case 2:
                this.c.q6(((cu20) this.d).a);
                break;
            case 3:
                this.c.Q2(((cu20) this.d).a);
                break;
            case 4:
                this.c.s1(((cu20) this.d).a);
                break;
            default:
                this.c.q6(((cu20) this.d).a);
                break;
        }
        return Unit.a;
    }
}
