package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.observations.domain.navigation.UploadEntryPoint;
import io.ktor.http.parsing.ParserDslKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hxn implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ hxn(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(UploadEntryPoint.Camera);
                return Unit.a;
            case 1:
                function1.invoke(uxn.b);
                return Unit.a;
            case 2:
                function1.invoke(ot1.a);
                return Unit.a;
            case 3:
                function1.invoke(amo.a);
                return Unit.a;
            case 4:
                function1.invoke(nmo.a);
                return Unit.a;
            case 5:
                function1.invoke(new a6p());
                return Unit.a;
            case 6:
                function1.invoke(new c6p());
                return Unit.a;
            case 7:
                function1.invoke(new t5p());
                return Unit.a;
            case 8:
                function1.invoke(new v5p());
                return Unit.a;
            case 9:
                function1.invoke(new q6p(10106838L));
                return Unit.a;
            case 10:
                function1.invoke(new q6p(10118121L));
                return Unit.a;
            case 11:
                function1.invoke(new b6p());
                return Unit.a;
            case 12:
                function1.invoke(new y5p());
                return Unit.a;
            case 13:
                function1.invoke(new x5p());
                return Unit.a;
            case 14:
                List listJ = iz4.j(1L, 2L, 3L);
                Double dValueOf = Double.valueOf(-70.2489200499867d);
                Double dValueOf2 = Double.valueOf(42.06461162132555d);
                List listC = a.c(iz4.j(iz4.j(dValueOf, dValueOf2), iz4.j(Double.valueOf(-70.19440948491986d), Double.valueOf(42.01277019476348d)), iz4.j(Double.valueOf(-70.15332650953599d), Double.valueOf(42.03543061572703d)), iz4.j(Double.valueOf(-70.18972275262308d), Double.valueOf(42.09145211835802d)), iz4.j(dValueOf, dValueOf2)));
                h010 h010Var = i010.Companion;
                function1.invoke(new z5p(listJ, listC));
                return Unit.a;
            case 15:
                function1.invoke(u5p.a);
                return Unit.a;
            case 16:
                return ParserDslKt.maybe$lambda$0(function1);
            case 17:
                function1.invoke(c8l.a);
                return Unit.a;
            case 18:
                function1.invoke(o8l.a);
                return Unit.a;
            case 19:
                function1.invoke(n8l.a);
                return Unit.a;
            case 20:
                function1.invoke(omo.a);
                return Unit.a;
            case 21:
                function1.invoke(tkx.a);
                return Unit.a;
            case 22:
                function1.invoke(zkx.a);
                return Unit.a;
            case 23:
                function1.invoke(flx.a);
                return Unit.a;
            case 24:
                function1.invoke(UpsellTrigger.Feature.Paywall.TdpLiteBlurredPopularTimes);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(UpsellTrigger.Generic.TdpLiteBlurredTrailTags);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(pmo.a);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(ykq.b);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(b4m.b);
                return Unit.a;
            default:
                function1.invoke(UpsellTrigger.Feature.Paywall.TdpLiteBlurredTrailConditions);
                return Unit.a;
        }
    }
}
