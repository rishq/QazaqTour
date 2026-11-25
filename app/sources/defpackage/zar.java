package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zar implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ els c;

    public /* synthetic */ zar(els elsVar, byte b) {
        this.b = b;
        this.c = elsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        els elsVar = this.c;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                double dDoubleValue = ((Double) obj2).doubleValue();
                cbr cbrVar = (cbr) elsVar.b;
                return Double.valueOf(Math.max(dDoubleValue, nh60.q(cbrVar.d.a.u(new bbr(cbrVar, (byte) 1))).l(iIntValue)));
            case 1:
                num.getClass();
                Integer num2 = (Integer) obj2;
                num2.getClass();
                elsVar.b = nuv.g(num2, (Set) elsVar.b);
                return Unit.a;
            default:
                num.getClass();
                return Boolean.valueOf(!((Set) elsVar.b).contains(num));
        }
    }
}
