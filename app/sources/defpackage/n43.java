package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n43 {
    public static final r1r a(y50 y50Var) {
        y50Var.getClass();
        if (m43.a[y50Var.ordinal()] != 1) {
            return null;
        }
        efe efeVar = efe.b;
        return new r1r(UpsellTrigger.Feature.Paywall.MapLayerSheetOsGreatBritainLayer, UpsellTrigger.Feature.Paywall.MapLayerSheetOsGreatBritainDownload);
    }
}
