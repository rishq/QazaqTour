package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jic implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ int e;

    public /* synthetic */ jic(String str, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = function0;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Function0 function0 = this.d;
        String str = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                ta20.p(str, function0, rk5Var, p45.i0(i | 1));
                break;
            case 1:
                num.intValue();
                rzi.k(str, function0, rk5Var, p45.i0(i | 1));
                break;
            default:
                num.intValue();
                p2j.a(str, function0, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
