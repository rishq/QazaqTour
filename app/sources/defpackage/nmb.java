package defpackage;

import android.app.Activity;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import com.qazaqtour.shared.premium.upsell.ui.embedded.ExploreRetentionBannerUpsell$Type;
import com.qazaqtour.shared.premium.upsell.ui.embedded.d;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nmb extends v4e implements Function2 {
    public static final nmb b = new nmb(2, d.class, "onExploreRetentionBannerAction", "onExploreRetentionBannerAction(Lcom/qazaqtour/shared/premium/upsell/ui/embedded/infra/FeatureManagedEmbeddedViewModel;Lcom/qazaqtour/shared/premium/upsell/ui/embedded/ExploreRetentionBannerUpsell$Action;)V", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object value;
        xgc xgcVar = (xgc) obj;
        mmb mmbVar = (mmb) obj2;
        xgcVar.getClass();
        mmbVar.getClass();
        EmbeddedUpsell.FeatureManaged featureManaged = xgcVar.i;
        hz0 hz0Var = xgcVar.j;
        if (featureManaged instanceof ExploreRetentionBannerUpsell$Type) {
            if (mmbVar instanceof lmb) {
                rkx rkxVar = ((lmb) mmbVar).a;
                hz0Var.b(new e2t(Long.valueOf(zti.B(rkxVar)), d.a(rkxVar.b), eq0.Unknown, wd0.Explore));
            } else {
                if (mmbVar instanceof jmb) {
                    rkx rkxVar2 = ((jmb) mmbVar).a;
                    hz0Var.b(new c2t(Long.valueOf(zti.B(rkxVar2)), d.a(rkxVar2.b), eq0.Unknown, wd0.Explore));
                    ln1.f0(a930.G(xgcVar), null, null, new wdb(xgcVar, null, (byte) 1), 3);
                } else if (mmbVar instanceof imb) {
                    hz0Var.b(new d2t(yq0.Unknown, eq0.Unknown, wd0.Explore));
                    kec kecVar = ((imb) mmbVar).a;
                    m4w m4wVar = xgcVar.f;
                    if (((Number) m4wVar.j().getValue()).intValue() > 0) {
                        m4wVar.a(kecVar);
                    } else {
                        Activity activityB6 = xgcVar.B6();
                        if (activityB6 != null) {
                            ((jlx) ((xvh) xgcVar.c.m).getValue()).getClass();
                            activityB6.startActivity(jlx.a(activityB6, new mgx(kecVar)));
                        }
                    }
                } else {
                    if (!(mmbVar instanceof kmb)) {
                        k530.a();
                        return null;
                    }
                    ddc ddcVar = ((kmb) mmbVar).a;
                    icc iccVar = ddcVar instanceof icc ? (icc) ddcVar : null;
                    if (iccVar != null) {
                        ctx ctxVar = xgcVar.l;
                        ctxVar.getClass();
                        e6x e6xVar = ctxVar.a;
                        do {
                            value = e6xVar.getValue();
                        } while (!e6xVar.k(value, nuv.g(featureManaged, (Set) value)));
                        sct sctVarQ = u2j.Q(iccVar);
                        xgcVar.g.mo44trySendJP2dKIU(new v5a(new bpy(R.string.manage_subscription_retention_claimed_dialog_title), dpy.e(R.string.manage_subscription_retention_claimed_dialog_description, dpy.f(sctVarQ.a), new apy(sctVarQ.b)), new bpy(R.string.manage_subscription_success_dialog_cta)));
                    }
                }
            }
        }
        return Unit.a;
    }
}
