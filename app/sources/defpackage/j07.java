package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j07 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ int f;

    public /* synthetic */ j07(String str, String str2, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
        this.e = function0;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Function0 function0 = this.e;
        String str = this.d;
        String str2 = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                yqk.d(str2, str, function0, rk5Var, p45.i0(i | 1));
                break;
            default:
                num.getClass();
                iym.i(str2, str, function0, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
