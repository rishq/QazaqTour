package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.widget.FrameLayout;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import com.qazaqtour.qazaqtour.ui.guides.GuidesLandingPageActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivityNavigationBehavior;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivityNavigationBehavior$MapCtaDestination$NavigateToParkListMap;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i4p implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ParkActivity c;

    public /* synthetic */ i4p(ParkActivity parkActivity, byte b) {
        this.b = b;
        this.c = parkActivity;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                wlp wlpVar = (wlp) obj;
                int i = ParkActivity.L;
                if (wlpVar != null) {
                    boolean z = wlpVar instanceof qlp;
                    ParkActivity parkActivity = this.c;
                    if (z) {
                        qlp qlpVar = (qlp) wlpVar;
                        String string = parkActivity.getString(R.string.share_via);
                        String str = qlpVar.a;
                        d0f.V0(parkActivity, string, str, parkActivity.getString(R.string.share_text, str, qlpVar.b), null, new h4p(parkActivity, (byte) 4), new vpo((byte) 12), 16);
                    } else if (wlpVar instanceof olp) {
                        Intent intent = new Intent("android.intent.action.DIAL");
                        intent.setData(Uri.parse(((olp) wlpVar).a));
                        parkActivity.startActivity(intent);
                    } else if (wlpVar instanceof plp) {
                        Object value = parkActivity.u.getValue();
                        value.getClass();
                        ((jiu) value).a(new SaveToListItem(((plp) wlpVar).a, x120.Trail, 0L, 12), vbh.B(parkActivity.getLifecycle()));
                    } else if (wlpVar instanceof ulp) {
                        gn.n(parkActivity, ((ulp) wlpVar).a);
                    } else if (wlpVar instanceof ilp) {
                        ln1.f0(vbh.B(parkActivity.getLifecycle()), null, null, new l4p(parkActivity, ((ilp) wlpVar).a, null), 3);
                    } else if (wlpVar instanceof llp) {
                        llp llpVar = (llp) wlpVar;
                        ParkActivityNavigationBehavior parkActivityNavigationBehavior = llpVar.b;
                        long j = llpVar.a;
                        if (Intrinsics.f(parkActivityNavigationBehavior, ParkActivityNavigationBehavior.Default.b) || Intrinsics.f(parkActivityNavigationBehavior, ParkActivityNavigationBehavior.WelcomeToParkAutoDownload.b) || Intrinsics.f(parkActivityNavigationBehavior, ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused.b)) {
                            parkActivity.I(Long.valueOf(j));
                        } else {
                            if (!Intrinsics.f(parkActivityNavigationBehavior, ParkActivityNavigationBehavior$MapCtaDestination$NavigateToParkListMap.b)) {
                                k530.a();
                                return null;
                            }
                            y supportFragmentManager = parkActivity.getSupportFragmentManager();
                            supportFragmentManager.getClass();
                            m4p m4pVar = parkActivity.F;
                            if (m4pVar == null) {
                                Intrinsics.l("parkActivityViewBinding");
                                throw null;
                            }
                            new zxm(supportFragmentManager, (FrameLayout) m4pVar.t.c).J(new aki(j));
                        }
                    } else if (wlpVar instanceof hlp) {
                        hlp hlpVar = (hlp) wlpVar;
                        Long lValueOf = Long.valueOf(hlpVar.a);
                        if (hlpVar.b) {
                            parkActivity.I(lValueOf);
                        } else {
                            dol dolVar = parkActivity.v;
                            if (dolVar == null) {
                                Intrinsics.l("navController");
                                throw null;
                            }
                            if (!dolVar.b.C()) {
                                parkActivity.finish();
                            }
                        }
                    } else if (wlpVar instanceof klp) {
                        klp klpVar = (klp) wlpVar;
                        v2y v2yVar = gn.a;
                        long j2 = klpVar.a;
                        String str2 = klpVar.b;
                        int i2 = GuideActivity.C;
                        parkActivity.startActivity(fos.t(j2, parkActivity, str2));
                    } else if (wlpVar instanceof jlp) {
                        v2y v2yVar2 = gn.a;
                        int i3 = GuidesLandingPageActivity.s;
                        parkActivity.startActivity(pjf.z(parkActivity));
                    } else {
                        if (wlpVar instanceof mlp) {
                            mlp mlpVar = (mlp) wlpVar;
                            dol dolVar2 = parkActivity.v;
                            if (dolVar2 == null) {
                                Intrinsics.l("navController");
                                throw null;
                            }
                            g7p g7pVar = mlpVar.a;
                            if (g7pVar instanceof a7p) {
                                a7p a7pVar = (a7p) g7pVar;
                                long j3 = a7pVar.a;
                                String strName = a7pVar.b.name();
                                String str3 = a7pVar.c;
                                strName.getClass();
                                String strQ = c.q(c.q(c.q("park_page/gallery?parkIdArg={parkIdArg}&initialTabArg={initialTabArg}&startingPhotoUrlArg={startingPhotoUrlArg}&topStartingPhotoCursorArg={topStartingPhotoCursorArg}", "{parkIdArg}", String.valueOf(j3), false), "{initialTabArg}", strName, false), "{startingPhotoUrlArg}", "null", false);
                                dol.d(dolVar2, str3 != null ? c.q(strQ, "{topStartingPhotoCursorArg}", str3, false) : c.q(strQ, "{topStartingPhotoCursorArg}", "null", false), null, 6);
                            } else if (g7pVar instanceof d7p) {
                                d7p d7pVar = (d7p) g7pVar;
                                dol.d(dolVar2, cy3.i(d7pVar.a, "park_hours_and_contact/", "/", d7pVar.b), null, 6);
                            } else if (g7pVar instanceof c7p) {
                                c7p c7pVar = (c7p) g7pVar;
                                dol.d(dolVar2, cy3.i(c7pVar.a, "alert_details/", "/", c7pVar.b), null, 6);
                            } else if (g7pVar instanceof b7p) {
                                b7p b7pVar = (b7p) g7pVar;
                                dol.d(dolVar2, cy3.i(b7pVar.a, "park_accessibility/", "/", b7pVar.b), null, 6);
                            } else if (g7pVar instanceof e7p) {
                                e7p e7pVar = (e7p) g7pVar;
                                dol.d(dolVar2, cy3.i(e7pVar.a, "park_passes_and_fees/", "/", e7pVar.b), null, 6);
                            } else if (g7pVar instanceof f7p) {
                                f7p f7pVar = (f7p) g7pVar;
                                dol.d(dolVar2, c.q(c.q("park_page/sights_gallery?parkIdArg={parkIdArg}&photoUrlArg={photoUrlArg}", "{parkIdArg}", String.valueOf(f7pVar.a), false), "{photoUrlArg}", f7pVar.b, false), null, 6);
                            } else {
                                if (!(g7pVar instanceof z6p)) {
                                    k530.a();
                                    return null;
                                }
                                z6p z6pVar = (z6p) g7pVar;
                                long j4 = z6pVar.a;
                                String str4 = z6pVar.b;
                                Integer num = z6pVar.c;
                                ntk ntkVar = z6pVar.d;
                                yo0 yo0Var = z6pVar.e;
                                yo0Var.getClass();
                                int iIntValue = num != null ? num.intValue() : 0;
                                long j5 = ntkVar != null ? (long) ntkVar.a : 0L;
                                int iOrdinal = yo0Var.ordinal();
                                StringBuilder sbS = rr4.s(j4, "park_download_education/", "?name=", str4);
                                sbS.append("&trailCount=");
                                sbS.append(iIntValue);
                                sbS.append("&sizeMb=");
                                sbS.append(j5);
                                sbS.append("&location=");
                                sbS.append(iOrdinal);
                                dol.d(dolVar2, sbS.toString(), null, 6);
                            }
                        } else if (wlpVar instanceof rlp) {
                            int i4 = HomepageActivity.O1;
                            long j6 = ((rlp) wlpVar).a;
                            Intent intent2 = new Intent(parkActivity, (Class<?>) HomepageActivity.class);
                            intent2.putExtra("ParkIdKey", j6);
                            intent2.putExtra("ParkLandingMapKey", false);
                            intent2.setFlags(131072);
                            parkActivity.startActivity(intent2);
                        } else if (wlpVar instanceof slp) {
                            UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.ParkCellCoverageCalloutCta;
                            yj yjVar = parkActivity.K;
                            baw bawVar = parkActivity.t;
                            if (bawVar == null) {
                                Intrinsics.l("showUpsellUseCase");
                                throw null;
                            }
                            ((car) bawVar).c(parkActivity, paywall, yjVar);
                        } else if (wlpVar instanceof tlp) {
                            UpsellTrigger.Feature.Paywall paywall2 = UpsellTrigger.Feature.Paywall.WelcomeToParkAutoDownload;
                            yj yjVar2 = parkActivity.I;
                            baw bawVar2 = parkActivity.t;
                            if (bawVar2 == null) {
                                Intrinsics.l("showUpsellUseCase");
                                throw null;
                            }
                            ((car) bawVar2).c(parkActivity, paywall2, yjVar2);
                        } else if (wlpVar instanceof nlp) {
                            gn.o(parkActivity, Uri.parse(((nlp) wlpVar).a));
                        } else if (wlpVar instanceof vlp) {
                            vlp vlpVar = (vlp) wlpVar;
                            f000 f000Var = parkActivity.D;
                            if (f000Var == null) {
                                Intrinsics.l("tripAssistantLauncher");
                                throw null;
                            }
                            f000Var.w(parkActivity, new ft00(ot00.ParkPage, Long.valueOf(vlpVar.a), 4));
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                kce kceVar = (kce) obj;
                int i5 = ParkActivity.L;
                boolean z2 = kceVar instanceof hce;
                ParkActivity parkActivity2 = this.c;
                if (z2) {
                    gn.m(parkActivity2, ((hce) kceVar).a);
                } else if (kceVar instanceof gce) {
                    UpsellTrigger.Feature.Paywall paywall3 = ((gce) kceVar).a ? UpsellTrigger.Feature.Paywall.PhotoTourParkPreviewUnlockCta : UpsellTrigger.Feature.Paywall.PhotoTourParkPreviewEnded;
                    baw bawVar3 = parkActivity2.t;
                    if (bawVar3 == null) {
                        Intrinsics.l("showUpsellUseCase");
                        throw null;
                    }
                    ((car) bawVar3).c(parkActivity2, paywall3, parkActivity2.J);
                } else if (!(kceVar instanceof fce) && !Intrinsics.f(kceVar, ice.a) && !Intrinsics.f(kceVar, jce.a)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
        }
    }
}
