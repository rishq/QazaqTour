package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q0 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ q0(Function1 function1, qs1 qs1Var) {
        this.b = (byte) 11;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ff2 ff2Var = ff2.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(UpsellTrigger.Generic.TdpLiteBlurredTopSights);
                break;
            case 1:
                function1.invoke(UpsellTrigger.Generic.TdpLiteBlurredSurfaceType);
                break;
            case 2:
                function1.invoke(nw8.a);
                break;
            case 3:
                function1.invoke(lw8.a);
                break;
            case 4:
                function1.invoke(ow8.a);
                break;
            case 5:
                function1.invoke(mw8.a);
                break;
            case 6:
                function1.invoke(ca0.b);
                break;
            case 7:
                function1.invoke(nt1.a);
                break;
            case 8:
                function1.invoke(it1.a);
                break;
            case 9:
                function1.invoke(pt1.a);
                break;
            case 10:
                function1.invoke(ot1.a);
                break;
            case 11:
                function1.invoke(vt1.a);
                break;
            case 12:
                function1.invoke(us1.a);
                break;
            case 13:
                function1.invoke(mt1.a);
                break;
            case 14:
                function1.invoke(qt1.a);
                break;
            case 15:
                function1.invoke(ut1.a);
                break;
            case 16:
                function1.invoke(py1.a);
                break;
            case 17:
                function1.invoke(ff2Var);
                break;
            case 18:
                function1.invoke(ff2Var);
                break;
            case 19:
                function1.invoke(lm2.a);
                break;
            case 20:
                function1.invoke(km2.a);
                break;
            case 21:
                function1.invoke(jm2.a);
                break;
            case 22:
                function1.invoke(df2.b);
                break;
            case 23:
                function1.invoke(yk2.a);
                break;
            case 24:
                function1.invoke(Boolean.TRUE);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(Boolean.FALSE);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(rg5.PARK);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(rg5.AREA);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(ujz.a);
                break;
            default:
                function1.invoke(omo.a);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ q0(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }
}
