package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mc10 implements xyz {
    public final Function1 a;

    public mc10(Function1 function1) {
        function1.getClass();
        this.a = function1;
    }

    @Override // defpackage.xyz
    public final void a() {
        this.a.invoke(UpsellTrigger.Feature.Paywall.TDPGalleryUnlockTourTrailCta);
    }

    @Override // defpackage.xyz
    public final void b(azz azzVar) {
        azzVar.getClass();
        this.a.invoke(UpsellTrigger.Feature.Paywall.FlyoversPreview);
    }
}
