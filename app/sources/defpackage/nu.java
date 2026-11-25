package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nu implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ nu(String str, boolean z, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = z;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.e;
        boolean z = this.d;
        String str = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                u8o.g(str, z, function0, rk5Var, p45.i0(1));
                break;
            default:
                baj.e(str, z, function0, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
