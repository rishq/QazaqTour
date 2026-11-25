package defpackage;

import android.content.Context;
import android.net.Uri;
import com.qazaqtour.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivityNavigationBehavior$MapCtaDestination$NavigateToParkListMap;
import com.qazaqtour.qazaqtour.ui.parks.a;
import com.qazaqtour.qazaqtour.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.shared.premium.upsell.ui.embedded.ProfilePremiumBannerUpsell$Type;
import com.qazaqtour.trails.ui.playpause.PlayPauseComponent;
import io.ktor.client.engine.okhttp.OkHttpEngineKt;
import io.ktor.http.content.OutgoingContent;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.time.LocalDate;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o0o implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o0o(LocalDate localDate, Function1 function1) {
        this.b = (byte) 14;
        this.d = localDate;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws FileNotFoundException {
        byte b = 1;
        byte b2 = 0;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                ((Function1) this.c).invoke(((bws) this.d).c.b);
                return Unit.a;
            case 1:
                ((Function1) this.c).invoke(((cws) this.d).d.b);
                return Unit.a;
            case 2:
                w1z w1zVar = (w1z) this.c;
                String str = ((z0o) this.d).l;
                w1zVar.getClass();
                w1zVar.a.invoke("offline map data", str);
                return Unit.a;
            case 3:
                return OkHttpEngineKt.convertToOkHttpBody$lambda$4((CoroutineContext) this.c, (OutgoingContent.WriteChannelContent) this.d);
            case 4:
                euw euwVar = (euw) this.c;
                gco gcoVar = (gco) this.d;
                return new sq8(euwVar, CollectionsKt.M0(gcoVar.n), gcoVar.s, gcoVar.k);
            case 5:
                skd skdVar = (skd) this.c;
                gco gcoVar2 = (gco) this.d;
                return new dp8(skdVar, CollectionsKt.M0(gcoVar2.p), gcoVar2.s, gcoVar2.k);
            case 6:
                ((Function1) this.c).invoke(new zlo(((xho) this.d).b));
                return Unit.a;
            case 7:
                aoz aozVar = (aoz) this.c;
                String str2 = (String) this.d;
                aozVar.getClass();
                str2.getClass();
                aozVar.a.invoke(new pqz(str2));
                return Unit.a;
            case 8:
                PagedCommunityFeedFragment pagedCommunityFeedFragment = (PagedCommunityFeedFragment) this.c;
                g65 g65Var = (g65) this.d;
                pagedCommunityFeedFragment.y.c = true;
                pagedCommunityFeedFragment.d0(g65Var.a);
                ln1.f0(nn1.H(pagedCommunityFeedFragment), null, null, new xxo(pagedCommunityFeedFragment, continuation, b2), 3);
                n75 n75Var = pagedCommunityFeedFragment.z;
                if (n75Var == null) {
                    Intrinsics.l("feedPagingExceptionLogger");
                    throw null;
                }
                y1x y1xVar = n75Var.m;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                n75Var.k.set(true);
                n75Var.m = ln1.f0(n75Var.g, n75Var.h, null, new m75(n75Var, continuation, b), 2);
                return Unit.a;
            case 9:
                ((Function1) this.c).invoke(new w5p((Context) this.d));
                return Unit.a;
            case 10:
                p7p p7pVar = (p7p) this.c;
                long j = ((y8p) this.d).b;
                Context context = (Context) p7pVar.c.c;
                int i = ParkActivity.L;
                context.startActivity(a.a(context, j, null, ParkActivityNavigationBehavior$MapCtaDestination$NavigateToParkListMap.b, 4));
                return Unit.a;
            case 11:
                nhp nhpVar = (nhp) this.c;
                boolean z = ((Number) ((w5x) this.d).getValue()).floatValue() < 0.95f;
                z7g z7gVar = z ? y7g.b : x7g.b;
                mx8 mx8Var = zfx.a;
                return new kkf(z7gVar, z, py8.d, true, nhpVar.e);
            case 12:
                ((Function1) this.c).invoke((meq) this.d);
                return Unit.a;
            case 13:
                ((Function1) this.c).invoke(new nvp(((pvp) this.d).a));
                return Unit.a;
            case 14:
                LocalDate localDate = (LocalDate) this.d;
                Function1 function1 = (Function1) this.c;
                if (localDate != null) {
                    function1.invoke(localDate);
                }
                return Unit.a;
            case 15:
                ((Function1) this.c).invoke(((e1q) this.d).a);
                return Unit.a;
            case 16:
                ((Function1) this.c).invoke(Long.valueOf(((o3q) ((p3q) this.d)).a));
                return Unit.a;
            case 17:
                g5q g5qVar = (g5q) this.c;
                Uri uri = (Uri) this.d;
                InputStream inputStreamOpenInputStream = g5qVar.f.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    return inputStreamOpenInputStream;
                }
                lr6.i(uri, "Cannot open pet photo ");
                return null;
            case 18:
                ((ncq) this.c).u.k(new fcq(((pd00) this.d).getRemoteId()));
                return Unit.a;
            case 19:
                a8k a8kVar = (a8k) this.c;
                ncq ncqVar = (ncq) this.d;
                pd00 trailPhoto = a8kVar.getTrailPhoto();
                if (trailPhoto != null) {
                    ncqVar.u.k(new fcq(trailPhoto.getRemoteId()));
                }
                return Unit.a;
            case 20:
                Context context2 = (Context) this.c;
                mgq mgqVar = (mgq) this.d;
                vc0 vc0Var = new vc0(context2);
                vc0Var.a = new nv5();
                vc0Var.c = mgqVar.g;
                if (((lng) vc0Var.c) == null) {
                    k530.l("Please provide a valid listener for purchases updates.");
                    return null;
                }
                if (((nv5) vc0Var.a) == null) {
                    k530.l("Pending purchases for one-time products must be supported.");
                    return null;
                }
                ((nv5) vc0Var.a).getClass();
                lng lngVar = (lng) vc0Var.c;
                nv5 nv5Var = (nv5) vc0Var.a;
                if (lngVar == null) {
                    return vc0Var.a() ? new nt40(nv5Var, context2, vc0Var) : new ua3(nv5Var, context2, vc0Var);
                }
                lng lngVar2 = (lng) vc0Var.c;
                return vc0Var.a() ? new nt40(nv5Var, context2, lngVar2, vc0Var) : new ua3(nv5Var, context2, lngVar2, vc0Var);
            case 21:
                return PlayPauseComponent.a((Context) this.c, (PlayPauseComponent) this.d);
            case 22:
                ((Function1) this.c).invoke(((pzk) ((rzk) this.d)).a.d);
                return Unit.a;
            case 23:
                ((ypq) this.c).b(((irq) ((jrq) this.d)).b);
                return Unit.a;
            case 24:
                ypq ypqVar = (ypq) this.c;
                ilq ilqVar = (ilq) this.d;
                ypqVar.c(ilqVar.a, ilqVar.d);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((wj5) this.c).d = (Function2) this.d;
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Function1) this.c).invoke(((b7r) this.d).c);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                PrivacySettingsFragment privacySettingsFragment = (PrivacySettingsFragment) this.c;
                com.qazaqtour.invalid.localmunity.service.privacy.a aVar = (com.qazaqtour.invalid.localmunity.service.privacy.a) this.d;
                vs5 vs5Var = PrivacySettingsFragment.h;
                m9r m9rVarT = privacySettingsFragment.T();
                m9rVarT.m.l(null);
                ln1.f0(a930.G(m9rVarT), null, null, new gmq((Object) m9rVarT, false, (Object) aVar, (Continuation) null, (byte) 4), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                uhl uhlVar = (uhl) this.c;
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) this.d;
                uhlVar.setValue(Boolean.TRUE);
                xcj xcjVar = privateContentsInListModalDialog.t;
                if (xcjVar == null) {
                    Intrinsics.l("logCollabListModalAnalytics");
                    throw null;
                }
                long j2 = ((t9r) privateContentsInListModalDialog.v.getValue()).a;
                f6l f6lVar = f6l.PrivateContentsInListModal;
                r9r r9rVar = new r9r(privateContentsInListModalDialog, b2);
                f6lVar.getClass();
                xcjVar.a.b((sy0) r9rVar.invoke(new pu4((String) null, String.valueOf(j2), f6lVar.getPrimaryActionType(), f6lVar.getModalType(), (Boolean) null, 49)));
                privateContentsInListModalDialog.w.invoke();
                return Unit.a;
            default:
                jhv jhvVar = (jhv) this.c;
                cer cerVar = ((eer) this.d).c;
                if (jhvVar.i instanceof ProfilePremiumBannerUpsell$Type) {
                    if (cerVar.equals(ber.a)) {
                        jhvVar.F6(UpsellTrigger.Generic.ProfileUpgradeCta);
                    } else {
                        if (!cerVar.equals(aer.a)) {
                            k530.a();
                            return null;
                        }
                        ln1.f0(a930.G(jhvVar), null, null, new jn5((Object) jhvVar, continuation, (byte) 14), 3);
                    }
                }
                return Unit.a;
        }
    }

    public /* synthetic */ o0o(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
