package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k8p implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ y8p c;
    public final /* synthetic */ p7p d;
    public final /* synthetic */ ahz e;

    public /* synthetic */ k8p(y8p y8pVar, p7p p7pVar, ahz ahzVar, int i, byte b) {
        this.b = b;
        this.c = y8pVar;
        this.d = p7pVar;
        this.e = ahzVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                d3j.g(this.c, this.d, this.e, rk5Var, p45.i0(1));
                break;
            default:
                l8p.c(this.c, this.d, this.e, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
