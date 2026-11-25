package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ivb implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;

    public /* synthetic */ ivb(o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                jq6.e(this.c, rk5Var, p45.i0(1));
                break;
            case 1:
                jq6.g(this.c, rk5Var, p45.i0(1));
                break;
            case 2:
                jq6.f(this.c, rk5Var, p45.i0(1));
                break;
            default:
                jiz.a(this.c, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
