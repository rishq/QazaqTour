package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dic implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ int d;

    public /* synthetic */ dic(int i, int i2, List list) {
        this.b = (byte) 2;
        this.c = list;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        List list = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                wv7.m(list, rk5Var, p45.i0(i | 1));
                break;
            case 1:
                num.intValue();
                xfj.c(list, rk5Var, p45.i0(i | 1));
                break;
            default:
                num.getClass();
                l3j.u(list, i, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dic(List list, int i, byte b) {
        this.b = b;
        this.c = list;
        this.d = i;
    }
}
