package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qmz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jhv c;

    public /* synthetic */ qmz(jhv jhvVar, byte b) {
        this.b = b;
        this.c = jhvVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        jhv jhvVar = this.c;
        switch (b) {
            case 0:
                jhvVar.F6(UpsellTrigger.Generic.TdpLiteBenefitsCard);
                break;
            default:
                jhvVar.F6(UpsellTrigger.Generic.TdpLiteReviewsSearch);
                break;
        }
        return Unit.a;
    }
}
