package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Production;
import com.alltrails.greylock.infra.environment.a;
import com.alltrails.shared.premium.upsell.ui.embedded.ExploreFsaBannerUpsell$Type;
import com.alltrails.shared.premium.upsell.ui.embedded.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qdb extends v4e implements Function2 {
    public static final qdb b = new qdb(2, b.class, "onExploreFsaBannerAction", "onExploreFsaBannerAction(Lcom/alltrails/shared/premium/upsell/ui/embedded/infra/FeatureManagedEmbeddedViewModel;Lcom/alltrails/shared/premium/upsell/ui/embedded/ExploreFsaBannerUpsell$Action;)V", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        xgc xgcVar = (xgc) obj;
        pdb pdbVar = (pdb) obj2;
        xgcVar.getClass();
        hz0 hz0Var = xgcVar.j;
        pdbVar.getClass();
        if (xgcVar.i instanceof ExploreFsaBannerUpsell$Type) {
            if (pdbVar.equals(odb.a)) {
                hz0Var.b(new fix(eu0.HsaFsa, cu0.ExploreResultsList));
            } else {
                Continuation continuation = null;
                if (pdbVar.equals(ndb.a)) {
                    hz0Var.b(new eix(au0.Dismiss, eu0.HsaFsa, cu0.ExploreResultsList));
                    ln1.f0(a930.G(xgcVar), null, null, new wdb(xgcVar, continuation, (byte) 0), 3);
                } else {
                    if (!pdbVar.equals(mdb.a)) {
                        k530.a();
                        return null;
                    }
                    hz0Var.b(new eix(au0.Tap, eu0.HsaFsa, cu0.ExploreResultsList));
                    nn3.Companion.getClass();
                    a apiEnvironment = mn3.a().getApiEnvironment();
                    String strM = d6e.m(apiEnvironment instanceof NetworkEnvironment$Production ? d6e.B("https://www.", ((NetworkEnvironment$Production) apiEnvironment).getWebsiteHost(), "/") : apiEnvironment.getWebsiteUrl(), "hsa-fsa?source=app_banner&app_source=android");
                    Activity activityB6 = xgcVar.B6();
                    if (activityB6 != null) {
                        zi3.H(activityB6, Uri.parse(strM));
                    }
                }
            }
        }
        return Unit.a;
    }
}
