package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vlx implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ vlx(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        klo kloVar = klo.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(vkx.a);
                break;
            case 1:
                function1.invoke(wkx.a);
                break;
            case 2:
                function1.invoke(elx.a);
                break;
            case 3:
                function1.invoke(skx.a);
                break;
            case 4:
                function1.invoke(alx.a);
                break;
            case 5:
                function1.invoke(ukx.a);
                break;
            case 6:
                function1.invoke(f2y.a);
                break;
            case 7:
                function1.invoke(f7y.a);
                break;
            case 8:
                function1.invoke(cby.a);
                break;
            case 9:
                function1.invoke(kloVar);
                break;
            case 10:
                function1.invoke(kloVar);
                break;
            case 11:
                function1.invoke(kloVar);
                break;
            case 12:
                function1.invoke(kloVar);
                break;
            case 13:
                function1.invoke(new ilo(rmo.Reviews));
                break;
            case 14:
                function1.invoke(new hlo(dmo.a));
                break;
            case 15:
                function1.invoke(kloVar);
                break;
            case 16:
                function1.invoke(kloVar);
                break;
            case 17:
                function1.invoke(llo.a);
                break;
            case 18:
                function1.invoke(ff2.b);
                break;
            case 19:
                function1.invoke(m8l.a);
                break;
            case 20:
                function1.invoke(a8l.a);
                break;
            case 21:
                function1.invoke(new lsz(gsz.b));
                break;
            case 22:
                function1.invoke(npz.a);
                break;
            case 23:
                function1.invoke(ppz.a);
                break;
            case 24:
                function1.invoke(krz.a);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(new cqz(UpsellTrigger.Feature.Paywall.TdpLiteBlurredWeather));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(nrz.a);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(vsz.a);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(vqz.a);
                break;
            default:
                function1.invoke(jpz.a);
                break;
        }
        return Unit.a;
    }
}
