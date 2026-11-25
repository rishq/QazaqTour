package defpackage;

import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wlz implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailDetailsActivity c;

    public /* synthetic */ wlz(TrailDetailsActivity trailDetailsActivity, byte b) {
        this.b = b;
        this.c = trailDetailsActivity;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        UpsellTrigger.Generic generic;
        byte b;
        byte b2 = this.b;
        TrailDetailsActivity trailDetailsActivity = this.c;
        switch (b2) {
            case 0:
                kce kceVar = (kce) obj;
                int i = TrailDetailsActivity.I;
                if (!(kceVar instanceof hce)) {
                    if (kceVar instanceof gce) {
                        UpsellTrigger.Feature.Paywall paywall = ((gce) kceVar).a ? UpsellTrigger.Feature.Paywall.PhotoTourTrailPreviewUnlockCta : UpsellTrigger.Feature.Paywall.PhotoTourTrailPreviewEnded;
                        baw bawVar = trailDetailsActivity.z;
                        if (bawVar == null) {
                            Intrinsics.l("showUpsell");
                            throw null;
                        }
                        ((car) bawVar).c(trailDetailsActivity, paywall, trailDetailsActivity.H);
                    } else if (kceVar instanceof fce) {
                        zae zaeVar = ((fce) kceVar).a;
                        if (zaeVar.equals(wae.c)) {
                            generic = UpsellTrigger.Generic.TdpLiteGallerySights;
                        } else {
                            generic = zaeVar.equals(vae.c) ? UpsellTrigger.Generic.TdpLiteGallerySeasons : null;
                        }
                        if (generic != null) {
                            baw bawVar2 = trailDetailsActivity.z;
                            if (bawVar2 == null) {
                                Intrinsics.l("showUpsell");
                                throw null;
                            }
                            ((car) bawVar2).c(trailDetailsActivity, generic, null);
                        }
                    } else if (!Intrinsics.f(kceVar, ice.a) && !Intrinsics.f(kceVar, jce.a)) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            default:
                zjz zjzVar = (zjz) obj;
                int i2 = TrailDetailsActivity.I;
                if (zjzVar == null) {
                    b = -1;
                } else if (zjzVar instanceof xjz) {
                    b = 0;
                } else {
                    b = zjzVar instanceof yjz ? (byte) 1 : (byte) -2;
                }
                if (b != 0) {
                    if (b != 1) {
                        k530.a();
                        return null;
                    }
                    baw bawVar3 = trailDetailsActivity.z;
                    if (bawVar3 == null) {
                        Intrinsics.l("showUpsell");
                        throw null;
                    }
                    ((car) bawVar3).c(trailDetailsActivity, ((yjz) zjzVar).a, null);
                }
                return Unit.a;
        }
    }
}
