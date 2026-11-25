package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kp5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ kp5(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ks6 ks6Var = ks6.a;
        owq owqVar = owq.a;
        ldc ldcVar = ldc.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(omo.a);
                return Unit.a;
            case 1:
                function1.invoke(ms6.a);
                return Unit.a;
            case 2:
                function1.invoke(ks6Var);
                return Unit.a;
            case 3:
                function1.invoke(ks6Var);
                return Unit.a;
            case 4:
                function1.invoke(r37.a);
                return Unit.a;
            case 5:
                function1.invoke(x37.a);
                return Unit.a;
            case 6:
                function1.invoke(s37.a);
                return Unit.a;
            case 7:
                function1.invoke(Boolean.FALSE);
                return Unit.a;
            case 8:
                function1.invoke(Boolean.TRUE);
                return Unit.a;
            case 9:
                function1.invoke(ul9.a);
                return Unit.a;
            case 10:
                ArrayList arrayList = new ArrayList(2);
                for (int i = 0; i < 2; i++) {
                    arrayList.add((leb) function1.invoke(Integer.valueOf(i)));
                }
                return isg.c0(arrayList);
            case 11:
                function1.invoke(Boolean.TRUE);
                return Unit.a;
            case 12:
                function1.invoke(v9c.a);
                return Unit.a;
            case 13:
                function1.invoke(ldcVar);
                return Unit.a;
            case 14:
                function1.invoke(ldcVar);
                return Unit.a;
            case 15:
                function1.invoke(ldcVar);
                return Unit.a;
            case 16:
                function1.invoke(ldcVar);
                return Unit.a;
            case 17:
                function1.invoke(ptd.a);
                return Unit.a;
            case 18:
                function1.invoke(mf2.b);
                return Unit.a;
            case 19:
                function1.invoke(owqVar);
                return Unit.a;
            case 20:
                function1.invoke(owqVar);
                return Unit.a;
            case 21:
                function1.invoke(rwq.a);
                return Unit.a;
            case 22:
                function1.invoke(ahq.a);
                return Unit.a;
            case 23:
                function1.invoke(mbe.a);
                return Unit.a;
            case 24:
                function1.invoke(Boolean.FALSE);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(zrf.a);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(vrf.a);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(xrf.a);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(csf.a);
                return Unit.a;
            default:
                function1.invoke(bsf.a);
                return Unit.a;
        }
    }
}
