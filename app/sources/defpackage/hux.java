package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hux implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rux c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ int f;

    public /* synthetic */ hux(rux ruxVar, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = ruxVar;
        this.d = function0;
        this.e = o7lVar;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        o7l o7lVar = this.e;
        Function0 function0 = this.d;
        rux ruxVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                d3j.r(ruxVar, function0, o7lVar, rk5Var, p45.i0(i | 1));
                break;
            default:
                d3j.s(ruxVar, function0, o7lVar, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
