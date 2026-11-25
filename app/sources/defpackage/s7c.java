package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.y;
import com.qazaqtour.invalid.localmunity.connections.friendsuggestionspage.FriendSuggestionsFragment;
import com.qazaqtour.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.qazaqtour.qazaqtour.ui.FullscreenActivity;
import com.qazaqtour.qazaqtour.ui.foryou.ForYouActivity;
import com.qazaqtour.qazaqtour.ui.gdpremailsignup.GdprEmailSignupFragment;
import com.qazaqtour.qazaqtour.ui.guides.GuidesLandingPageActivity;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.qazaqtour.qazaqtour.ui.settings.facebookconnection.FacebookConnectionFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.FullProfilePhotoFragment;
import com.qazaqtour.multiuseravatar.HorizontalMultiUserAvatar;
import com.qazaqtour.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s7c implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s7c(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:180:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:200:0x04c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x04d1 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Boolean bool;
        Object fctVar;
        Iterable<File> iterableX;
        char c;
        char c2;
        int i;
        Object fctVar2;
        boolean z;
        Object obj;
        ebx ebxVar;
        Object fctVar3;
        byte b = this.b;
        int i2 = 6;
        int i3 = 3;
        byte b2 = 5;
        String strC = "";
        boolean z2 = false;
        z2 = false;
        boolean zBooleanValue = true;
        zBooleanValue = true;
        Continuation continuation = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                el20 el20Var = ((FacebookConnectionFragment) obj2).g;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                ((mfc) obj2).G6(new l07((byte) 20));
                return Unit.a;
            case 2:
                mys mysVar = (mys) ((zs5) ((xs5) obj2)).r.c;
                if (mysVar != null && (bool = mysVar.l) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 3:
                uy2 uy2Var = (uy2) obj2;
                try {
                    ect ectVar = gct.c;
                    fctVar = ((File) ((v2y) uy2Var.e).getValue()).listFiles();
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                boolean z3 = fctVar instanceof fct;
                Object obj3 = fctVar;
                if (z3) {
                    obj3 = null;
                }
                File[] fileArr = (File[]) obj3;
                if (fileArr == null || (iterableX = w52.X(fileArr)) == null) {
                    iterableX = y9a.b;
                }
                ArrayList arrayList = new ArrayList();
                for (File file : iterableX) {
                    String name = file.getName();
                    name.getClass();
                    List listSplit$default = StringsKt__StringsKt.split$default(name, new String[]{"_"}, false, 0, i2, null);
                    String str = (String) CollectionsKt.f0(listSplit$default);
                    Continuation continuation2 = continuation;
                    if (!Intrinsics.f(str, "v1.json") || listSplit$default.size() != 7) {
                        if (Intrinsics.f(str, "v2.json") && listSplit$default.size() == 9) {
                            usx usxVar = vsx.Companion;
                            String str2 = (String) listSplit$default.get(0);
                            usxVar.getClass();
                            str2.getClass();
                            vsx vsxVar = (vsx) vsx.e.get(str2);
                            if (vsxVar == null) {
                                ect ectVar3 = gct.c;
                                fctVar3 = new fct(new IllegalArgumentException("Invalid priority: ".concat(name)));
                            } else {
                                Long lQ0 = StringsKt.q0((String) listSplit$default.get(1));
                                if (lQ0 != null) {
                                    long jLongValue = lQ0.longValue();
                                    String str3 = (String) listSplit$default.get(2);
                                    String str4 = (String) listSplit$default.get(3);
                                    c = 4;
                                    Boolean boolO0 = StringsKt.o0((String) listSplit$default.get(4));
                                    if (boolO0 != null) {
                                        boolean zBooleanValue2 = boolO0.booleanValue();
                                        ntp ntpVar = otp.Companion;
                                        c2 = 5;
                                        String str5 = (String) listSplit$default.get(5);
                                        ntpVar.getClass();
                                        str5.getClass();
                                        otp otpVar = (otp) otp.d.get(str5);
                                        if (otpVar == null) {
                                            otpVar = otp.UNKNOWN;
                                        }
                                        otp otpVar2 = otpVar;
                                        i = 6;
                                        String str6 = (String) listSplit$default.get(6);
                                        String str7 = Intrinsics.f(str6, "none") ? "" : str6;
                                        String str8 = (String) listSplit$default.get(7);
                                        String str9 = Intrinsics.f(str8, "none") ? "" : str8;
                                        ect ectVar4 = gct.c;
                                        fctVar2 = new ebx(jLongValue, str3, str4, vsxVar, zBooleanValue2, otpVar2, str7, str9, 64);
                                    } else {
                                        c2 = 5;
                                        i = 6;
                                        ect ectVar5 = gct.c;
                                        fctVar2 = new fct(new IllegalArgumentException("Invalid completeness state: ".concat(name)));
                                    }
                                } else {
                                    c = 4;
                                    c2 = 5;
                                    i = 6;
                                    ect ectVar6 = gct.c;
                                    fctVar2 = new fct(new IllegalArgumentException("Invalid timestamp: ".concat(name)));
                                }
                            }
                        } else {
                            c = 4;
                            c2 = 5;
                            i = 6;
                            ect ectVar7 = gct.c;
                            fctVar2 = new fct(new IllegalArgumentException("Invalid filename: ".concat(name)));
                        }
                        z = fctVar2 instanceof fct;
                        obj = fctVar2;
                        if (z) {
                            obj = continuation2;
                        }
                        ebxVar = (ebx) obj;
                        if (ebxVar == null) {
                            try {
                                file.delete();
                            } catch (Throwable unused) {
                                ect ectVar8 = gct.c;
                            }
                        }
                        if (ebxVar != null) {
                            arrayList.add(ebxVar);
                        }
                        i2 = i;
                        continuation = continuation2;
                        break;
                    } else {
                        usx usxVar2 = vsx.Companion;
                        String str10 = (String) listSplit$default.get(0);
                        usxVar2.getClass();
                        str10.getClass();
                        vsx vsxVar2 = (vsx) vsx.e.get(str10);
                        if (vsxVar2 == null) {
                            ect ectVar9 = gct.c;
                            fctVar3 = new fct(new IllegalArgumentException("Invalid priority: ".concat(name)));
                        } else {
                            Long lQ1 = StringsKt.q0((String) listSplit$default.get(1));
                            if (lQ1 != null) {
                                long jLongValue2 = lQ1.longValue();
                                String str11 = (String) listSplit$default.get(2);
                                String str12 = (String) listSplit$default.get(3);
                                Boolean boolO1 = StringsKt.o0((String) listSplit$default.get(4));
                                if (boolO1 != null) {
                                    boolean zBooleanValue3 = boolO1.booleanValue();
                                    ntp ntpVar2 = otp.Companion;
                                    String str13 = (String) listSplit$default.get(5);
                                    ntpVar2.getClass();
                                    str13.getClass();
                                    otp otpVar3 = (otp) otp.d.get(str13);
                                    if (otpVar3 == null) {
                                        otpVar3 = otp.UNKNOWN;
                                    }
                                    otp otpVar4 = otpVar3;
                                    ect ectVar10 = gct.c;
                                    fctVar3 = new ebx(jLongValue2, str11, str12, vsxVar2, zBooleanValue3, otpVar4, (String) null, (String) null, 448);
                                } else {
                                    ect ectVar11 = gct.c;
                                    fctVar3 = new fct(new IllegalArgumentException("Invalid completeness state: ".concat(name)));
                                }
                            } else {
                                ect ectVar12 = gct.c;
                                fctVar3 = new fct(new IllegalArgumentException("Invalid timestamp: ".concat(name)));
                            }
                        }
                    }
                    c = 4;
                    c2 = 5;
                    i = 6;
                    fctVar2 = fctVar3;
                    z = fctVar2 instanceof fct;
                    obj = fctVar2;
                    if (z) {
                        obj = continuation2;
                    }
                    ebxVar = (ebx) obj;
                    if (ebxVar == null) {
                        file.delete();
                    }
                    if (ebxVar != null) {
                        arrayList.add(ebxVar);
                    }
                    i2 = i;
                    continuation = continuation2;
                    break;
                }
                return new CopyOnWriteArraySet(arrayList);
            case 4:
                ((zpc) obj2).invoke();
                return Boolean.FALSE;
            case 5:
                ozq ozqVar = ((und) obj2).a;
                rnd rndVar = rnd.FocusedSegment;
                t8h t8hVar = u8h.d;
                try {
                    t8hVar.getClass();
                    strC = t8hVar.c(cn3.V(qnd.Companion.serializer()), null);
                    break;
                } catch (Exception unused2) {
                    Unit unit = Unit.a;
                }
                return new ucb(ozqVar.b(rndVar, strC), t8hVar, (byte) 11);
            case 6:
                npd npdVar = (npd) obj2;
                rjc rjcVar = npdVar.e;
                a36 a36Var = ((qjc) rjcVar).b;
                sdi sdiVar = a36Var.h;
                if (sdiVar == null) {
                    return null;
                }
                npdVar.f.f.K(new wz5(a36Var.f, sdiVar, npdVar.i, npdVar.j, rjcVar instanceof qjc ? ((qjc) rjcVar).b.d : null));
                return Unit.a;
            case 7:
                int i4 = ForYouActivity.M;
                ((ForYouActivity) obj2).W().b();
                return Unit.a;
            case 8:
                return (kol) gn1.U(h.b, new jn5(obj2, continuation, (byte) 25));
            case 9:
                el20 el20Var2 = ((FriendSuggestionsFragment) obj2).f;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 10:
                qhn qhnVar = ((n1e) obj2).f;
                k8c k8cVar = new k8c(new m1e(zBooleanValue ? (byte) 1 : (byte) 0), (byte) 18);
                qhnVar.getClass();
                return new qin(qhnVar, k8cVar, (byte) 0);
            case 11:
                FullProfilePhotoFragment fullProfilePhotoFragment = (FullProfilePhotoFragment) obj2;
                r2e r2eVar = (r2e) fullProfilePhotoFragment.c.getValue();
                spu spuVar = r2eVar.e;
                spuVar.getClass();
                Long l = (Long) spuVar.b.h("USER_REMOTE_ID");
                if (l != null) {
                    long jLongValue3 = l.longValue();
                    r2eVar.g.b(new xh6(null, ar0.Photo, String.valueOf(jLongValue3), cr0.ThirdPartyProfile));
                    c06.b(r2eVar.f, jLongValue3, null, 6);
                }
                ReportAndBlockPostConfirmationDialogFragment reportAndBlockPostConfirmationDialogFragment = new ReportAndBlockPostConfirmationDialogFragment();
                y parentFragmentManager = fullProfilePhotoFragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                reportAndBlockPostConfirmationDialogFragment.e0(parentFragmentManager, new l2e(fullProfilePhotoFragment, z2 ? (byte) 1 : (byte) 0));
                return Unit.a;
            case 12:
                int i5 = FullscreenActivity.f;
                return w7.h(((FullscreenActivity) obj2).getIntent());
            case 13:
                int i6 = GalleryPagerActivity.r;
                String stringExtra = ((GalleryPagerActivity) obj2).getIntent().getStringExtra("GALLERY KEY");
                return stringExtra == null ? "" : stringExtra;
            case 14:
                pce pceVar = (pce) obj2;
                if (pceVar.j && pceVar.e) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 15:
                ede edeVar = (ede) obj2;
                dde ddeVar = ede.c;
                try {
                    dde ddeVar2 = (dde) new Gson().fromJson(edeVar.a.b("garmin_connect_configuration_android"), dde.class);
                    return ddeVar2 == null ? ddeVar : ddeVar2;
                } catch (Exception unused3) {
                    y.c("GetGarminConnectConfiguration", "Error deserializing Garmin configuration", true);
                    return ddeVar;
                }
            case 16:
                el20 el20Var3 = ((GdprEmailSignupFragment) obj2).f;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 17:
                int i7 = e8f.a[((f8f) obj2).a().ordinal()];
                if (i7 == 1) {
                    i3 = 0;
                } else if (i7 == 2) {
                    i3 = 1;
                } else if (i7 == 3) {
                    i3 = 2;
                } else if (i7 != 4) {
                    k530.a();
                    return null;
                }
                return Integer.valueOf(i3);
            case 18:
                ((nbf) obj2).invoke();
                return Unit.a;
            case 19:
                idf idfVar = (idf) obj2;
                v93 v93Var = idfVar.h.h;
                v93Var.getClass();
                return oo3.U(cn1.i(xc5.b(new vf3(v93Var, b2))), a930.G(idfVar), i5w.a, c4y.a);
            case 20:
                el20 el20Var4 = ((GuidesLandingPageActivity) obj2).q;
                if (el20Var4 != null) {
                    return el20Var4;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 21:
                ((bkf) obj2).e.f.invoke();
                return Unit.a;
            case 22:
                dkf dkfVar = (dkf) obj2;
                PagedCommunityFeedFragment pagedCommunityFeedFragment = (PagedCommunityFeedFragment) dkfVar.j;
                pagedCommunityFeedFragment.b0().i.a.b(new t85(cf0.NoRecentActivityMessageDismissed));
                e6x e6xVar = pagedCommunityFeedFragment.c0().s;
                Boolean bool2 = Boolean.TRUE;
                e6xVar.getClass();
                e6xVar.m(null, bool2);
                dkfVar.v();
                return Unit.a;
            case 23:
                clf clfVar = dlf.a;
                Context context = ((qlf) obj2).a;
                clfVar.getClass();
                int iB = clf.b(context, "com.google.android.apps.healthdata");
                if (iB == 1) {
                    k530.o("SDK version too low");
                    return null;
                }
                if (iB != 2) {
                    return Build.VERSION.SDK_INT >= 34 ? new llf(context) : new glf(new xnv(context, new d860("com.google.android.apps.healthdata", (byte) 2)));
                }
                k530.f("Service not available");
                return null;
            case 24:
                return Integer.valueOf(((gpf) obj2).c.b.size());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return HorizontalMultiUserAvatar.a((HorizontalMultiUserAvatar) obj2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                spu spuVar2 = ((n1g) obj2).d;
                spuVar2.getClass();
                Long l2 = (Long) spuVar2.b.h("parkId");
                if (l2 != null) {
                    return l2;
                }
                k530.f("Missing parkId");
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((u5g) obj2).h.c("huc_network_request", vq1.DROP);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Float.valueOf(cn3.S(((to6) obj2).getCoroutineContext()));
            default:
                Object systemService = ((View) ((lng) obj2).c).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
        }
    }
}
