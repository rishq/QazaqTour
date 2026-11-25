package defpackage;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Resources;
import android.location.Location;
import android.net.Uri;
import android.os.Parcelable;
import androidx.fragment.app.y;
import com.alltrails.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.alltrails.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.contentlist.components.alertdialog.ListActionModalDialogConfig;
import com.alltrails.alltrails.ui.contentlist.components.alertdialog.ListActionModalDialogFragment;
import com.alltrails.alltrails.ui.contentlist.listmapview.ListMapViewComposeFragment;
import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.m;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.model.filter.Filter;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xef extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xef(xzg xzgVar) {
        super(1, xzgVar, xzg.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
        this.b = HttpConstants.CR;
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0452  */
    /* JADX WARN: Code duplicated, block: B:148:0x0455  */
    /* JADX WARN: Code duplicated, block: B:152:0x0465  */
    /* JADX WARN: Code duplicated, block: B:157:0x0479  */
    /* JADX WARN: Code duplicated, block: B:158:0x047d  */
    /* JADX WARN: Code duplicated, block: B:289:0x046d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x045f A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        String lowerCase;
        Object value;
        lnh knhVar;
        dgf dgfVarA;
        List listB0;
        cf0 cf0Var;
        Object obj2;
        cmf cmfVarA;
        Object next;
        eqg eqgVar;
        xa6 xa6Var;
        ArrayList arrayList;
        iqg iqgVar;
        String str;
        ofy ofyVar;
        caz cazVar;
        xa6 xa6Var2;
        caz cazVar2;
        Set setA;
        d2w d2wVar;
        Object value2;
        switch (this.b) {
            case 0:
                tff tffVar = (tff) obj;
                tffVar.getClass();
                nff nffVar = (nff) this.receiver;
                nffVar.getClass();
                e6x e6xVar = nffVar.g;
                qdf qdfVar = nffVar.f;
                cef cefVarG6 = nffVar.G6(nffVar.B6());
                String str2 = cefVarG6 != null ? cefVarG6.a : null;
                String strName = tffVar.name();
                Locale locale = Locale.ROOT;
                String lowerCase2 = strName.toLowerCase(locale);
                lowerCase2.getClass();
                lnh lnhVar = (lnh) e6xVar.getValue();
                tff tffVar2 = lnhVar instanceof knh ? ((dgf) ((knh) lnhVar).a).e : null;
                if (tffVar2 != null) {
                    lowerCase = tffVar2.name().toLowerCase(locale);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                qdfVar.getClass();
                if (str2 != null && lowerCase != null) {
                    qdfVar.a.b(new z9f(lowerCase2, str2, lowerCase));
                }
                do {
                    value = e6xVar.getValue();
                    knhVar = (lnh) value;
                    if (knhVar instanceof knh) {
                        dgf dgfVar = (dgf) ((knh) knhVar).a;
                        bgf bgfVar = dgfVar.c;
                        if (bgfVar instanceof agf) {
                            tfg tfgVar = ((agf) bgfVar).a;
                            int i = iff.a[tffVar.ordinal()];
                            if (i == 1) {
                                listB0 = CollectionsKt.B0(tfgVar, new lff((byte) 0));
                            } else if (i == 2) {
                                listB0 = CollectionsKt.B0(tfgVar, new ms7((byte) 28));
                            } else {
                                if (i != 3) {
                                    k530.a();
                                    return null;
                                }
                                listB0 = CollectionsKt.B0(tfgVar, new ms7((byte) 29));
                            }
                            dgfVarA = dgf.a(dgfVar, null, new agf(isg.c0(listB0)), null, tffVar, 11);
                        } else {
                            dgfVarA = dgf.a(dgfVar, null, null, null, tffVar, 15);
                        }
                        knhVar = new knh(dgfVarA);
                    }
                } while (!e6xVar.k(value, knhVar));
                return Unit.a;
            case 1:
                CommunityFeedConfiguration communityFeedConfiguration = (CommunityFeedConfiguration) obj;
                communityFeedConfiguration.getClass();
                PagedCommunityFeedFragment pagedCommunityFeedFragment = (PagedCommunityFeedFragment) ((jkc) this.receiver);
                pagedCommunityFeedFragment.getClass();
                wic wicVar = pagedCommunityFeedFragment.b0().i;
                wicVar.getClass();
                hz0 hz0Var = wicVar.a;
                boolean z = communityFeedConfiguration instanceof CommunityFeedConfiguration.Local;
                if (z) {
                    cf0Var = cf0.ChangeLocationButton;
                } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Timeline) {
                    cf0Var = cf0.AddButtonRouteToConnect;
                } else {
                    if (!(communityFeedConfiguration instanceof CommunityFeedConfiguration.MyFeed) && !(communityFeedConfiguration instanceof CommunityFeedConfiguration.ProfileFeed) && !(communityFeedConfiguration instanceof CommunityFeedConfiguration.Single)) {
                        k530.a();
                        return null;
                    }
                    cf0Var = cf0.Unknown;
                }
                hz0Var.b(new t85(cf0Var));
                if (z) {
                    lnc lncVar = pagedCommunityFeedFragment.k;
                    if (lncVar == null) {
                        Intrinsics.l("communityActivityNavigator");
                        throw null;
                    }
                    ((b55) lncVar).f();
                } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Timeline) {
                    lnc lncVar2 = pagedCommunityFeedFragment.k;
                    if (lncVar2 == null) {
                        Intrinsics.l("communityActivityNavigator");
                        throw null;
                    }
                    ((b55) lncVar2).e();
                }
                return Unit.a;
            case 2:
                kmf kmfVar = (kmf) obj;
                kmfVar.getClass();
                omf omfVar = (omf) this.receiver;
                omfVar.getClass();
                hmf hmfVar = (hmf) omfVar.c;
                cmf cmfVar = (cmf) hmfVar.b.b.getValue();
                if (kmfVar instanceof imf) {
                    obj2 = null;
                    cmfVarA = cmf.a(cmfVar, ((imf) kmfVar).a, null, 2);
                } else {
                    obj2 = null;
                    if (!(kmfVar instanceof jmf)) {
                        k530.a();
                        return null;
                    }
                    cmfVarA = cmf.a(cmfVar, null, ((jmf) kmfVar).a, 1);
                }
                hmfVar.a.m(obj2, cmfVarA);
                return Unit.a;
            case 3:
                esf esfVar = (esf) obj;
                esfVar.getClass();
                ((hsf) this.receiver).D6(esfVar);
                return Unit.a;
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                ((c) this.receiver).F6(str3);
                return Unit.a;
            case 5:
                Filter filter = (Filter) obj;
                filter.getClass();
                ((c) this.receiver).G6(filter);
                return Unit.a;
            case 6:
                return ((HttpsURLConnection) this.receiver).getRequestProperty((String) obj);
            case 7:
                String str4 = (String) obj;
                str4.getClass();
                return Boolean.valueOf(((u6a) this.receiver).b(str4));
            case 8:
                Throwable th = (Throwable) obj;
                th.getClass();
                ((zxg) ((u5g) this.receiver).e).c(qwg.d, new cl5("Unexpected error during HUC instrumentation", th));
                return Unit.a;
            case 9:
                String str5 = (String) obj;
                str5.getClass();
                return Boolean.valueOf(((nwm) ((lwm) this.receiver)).d(str5));
            case 10:
                String str6 = (String) obj;
                str6.getClass();
                uqg uqgVar = (uqg) ((pog) this.receiver);
                uqgVar.getClass();
                Object value3 = uqgVar.n.b.getValue();
                prg prgVar = value3 instanceof prg ? (prg) value3 : null;
                if (prgVar != null) {
                    List list = prgVar.d.b;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list) {
                        if (obj3 instanceof eqg) {
                            arrayList2.add(obj3);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                            xa6Var2 = ((eqg) next).e;
                        } else {
                            next = null;
                        }
                        eqgVar = (eqg) next;
                        if (eqgVar != null) {
                            xa6Var = eqgVar.e;
                        } else {
                            xa6Var = null;
                        }
                        arrayList = new ArrayList();
                        for (Object obj4 : list) {
                            if (obj4 instanceof iqg) {
                                arrayList.add(obj4);
                            }
                        }
                        iqgVar = (iqg) CollectionsKt.firstOrNull(arrayList);
                        if (iqgVar != null) {
                            str = iqgVar.a;
                        } else {
                            str = null;
                        }
                        if (xa6Var != null && str != null) {
                            ps00 ps00Var = uqgVar.r;
                            String strE6 = uqgVar.E6();
                            String str7 = xa6Var.a;
                            String strF6 = uqgVar.F6();
                            ps00Var.getClass();
                            strE6.getClass();
                            ofyVar = (ofy) ps00Var.c;
                            cazVar = (caz) ps00Var.e;
                            ofyVar.f(cazVar);
                            try {
                                new laz(ofyVar, cazVar).a(new tz0(new asg(str7, str6, strF6, strE6, str)));
                                ofyVar.c(cazVar);
                            } catch (Exception e) {
                                ofyVar.e(cazVar);
                                throw e;
                            }
                        }
                        break;
                    } while (!Intrinsics.f(xa6Var2 != null ? xa6Var2.b : null, str6));
                    eqgVar = (eqg) next;
                    if (eqgVar != null) {
                        xa6Var = eqgVar.e;
                    } else {
                        xa6Var = null;
                    }
                    arrayList = new ArrayList();
                    while (r1.hasNext()) {
                        if (obj4 instanceof iqg) {
                            arrayList.add(obj4);
                        }
                    }
                    iqgVar = (iqg) CollectionsKt.firstOrNull(arrayList);
                    if (iqgVar != null) {
                        str = iqgVar.a;
                    } else {
                        str = null;
                    }
                    if (xa6Var != null) {
                        ps00 ps00Var2 = uqgVar.r;
                        String strE7 = uqgVar.E6();
                        String str8 = xa6Var.a;
                        String strF7 = uqgVar.F6();
                        ps00Var2.getClass();
                        strE7.getClass();
                        ofyVar = (ofy) ps00Var2.c;
                        cazVar = (caz) ps00Var2.e;
                        ofyVar.f(cazVar);
                        new laz(ofyVar, cazVar).a(new tz0(new asg(str8, str6, strF7, strE7, str)));
                        ofyVar.c(cazVar);
                    }
                    break;
                }
                dpg dpgVar = uqgVar.h;
                dpgVar.getClass();
                l3j.M(dpgVar.a, Uri.parse(str6), 60);
                return Unit.a;
            case 11:
                long j = ((v30) obj).a;
                uqg uqgVar2 = (uqg) ((pog) this.receiver);
                ps00 ps00Var3 = uqgVar2.r;
                String strF8 = uqgVar2.F6();
                String str9 = uqgVar2.p;
                ofy ofyVar2 = (ofy) ps00Var3.c;
                caz cazVar3 = (caz) ps00Var3.e;
                ofyVar2.f(cazVar3);
                try {
                    laz lazVar = new laz(ofyVar2, cazVar3);
                    ov0 ov0Var = ov0.InspirationalListPage;
                    String strValueOf = String.valueOf(j);
                    am0 am0Var = (am0) ps00Var3.k;
                    cazVar2 = cazVar3;
                    try {
                        lazVar.a(new tz0(new chz(ov0Var, null, null, null, strF8, str9, am0Var, null, null, null, strValueOf, 1834553)));
                        ofyVar2.c(cazVar2);
                        Activity activity = uqgVar2.h.a;
                        Intent intent = new Intent(activity, (Class<?>) TrailDetailsActivity.class);
                        intent.putExtra("TRAIL_REMOTE_ID", j);
                        intent.putExtra("TRAIL_ACTION", (Parcelable) null);
                        intent.putExtra("SHOW_CLOSE_NAV_ID", false);
                        intent.putExtra("TOOLTIP_ID", (String) null);
                        activity.startActivity(intent);
                        return Unit.a;
                    } catch (Exception e2) {
                        e = e2;
                        ofyVar2.e(cazVar2);
                        throw e;
                    }
                } catch (Exception e3) {
                    e = e3;
                    cazVar2 = cazVar3;
                }
                break;
            case 12:
                long j2 = ((v30) obj).a;
                uqg uqgVar3 = (uqg) ((pog) this.receiver);
                ps00 ps00Var4 = uqgVar3.r;
                String strF9 = uqgVar3.F6();
                ofy ofyVar3 = (ofy) ps00Var4.c;
                caz cazVar4 = (caz) ps00Var4.e;
                ofyVar3.f(cazVar4);
                try {
                    new laz(ofyVar3, cazVar4).a(new tz0(new fhu(null, strF9, null, ol0.Unknown, (am0) ps00Var4.k, null, kl0.InspirationalListPage, null, 842)));
                    ofyVar3.c(cazVar4);
                    dpg dpgVar2 = uqgVar3.h;
                    ComponentCallbacks2 componentCallbacks2 = dpgVar2.a;
                    l8i l8iVar = componentCallbacks2 instanceof l8i ? (l8i) componentCallbacks2 : null;
                    if (l8iVar != null) {
                        dpgVar2.c.a(new SaveToListItem(j2, x120.Trail, 0L, 12), vbh.B(l8iVar.getLifecycle()));
                    }
                    return Unit.a;
                } catch (Exception e4) {
                    ofyVar3.e(cazVar4);
                    throw e4;
                }
            case 13:
                Set set = (Set) obj;
                set.getClass();
                xzg xzgVar = (xzg) this.receiver;
                ReentrantLock reentrantLock = xzgVar.d;
                reentrantLock.lock();
                try {
                    List<qzn> listM0 = CollectionsKt.M0(xzgVar.c.values());
                    reentrantLock.unlock();
                    for (qzn qznVar : listM0) {
                        int[] iArr = qznVar.b;
                        int length = iArr.length;
                        if (length == 0) {
                            setA = jaa.b;
                        } else if (length != 1) {
                            ptv ptvVar = new ptv();
                            int length2 = iArr.length;
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < length2) {
                                int i4 = i3 + 1;
                                if (set.contains(Integer.valueOf(iArr[i2]))) {
                                    ptvVar.add(qznVar.c[i3]);
                                }
                                i2++;
                                i3 = i4;
                            }
                            setA = luv.a(ptvVar);
                        } else {
                            setA = set.contains(Integer.valueOf(iArr[0])) ? qznVar.d : jaa.b;
                        }
                        if (!setA.isEmpty()) {
                            qznVar.a.a(setA);
                        }
                    }
                    return Unit.a;
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            case 14:
                long j3 = ((l220) obj).a;
                ((u0h) this.receiver).getClass();
                InviteInformationModalDialog inviteInformationModalDialog = new InviteInformationModalDialog();
                inviteInformationModalDialog.setArguments(ut3.X(new Pair("InviteInformationModalDialog.ArgKeys.RemoteListIdLong", Long.valueOf(j3))));
                return inviteInformationModalDialog;
            case 15:
                ((p7h) this.receiver).k((Throwable) obj);
                return Unit.a;
            case 16:
                zmh zmhVar = (zmh) obj;
                zmhVar.getClass();
                return ((anh) this.receiver).T(zmhVar);
            case 17:
                yt1 yt1Var = (yt1) obj;
                yt1Var.getClass();
                ((ky1) this.receiver).D6(yt1Var);
                return Unit.a;
            case 18:
                yt1 yt1Var2 = (yt1) obj;
                yt1Var2.getClass();
                ((ky1) this.receiver).D6(yt1Var2);
                return Unit.a;
            case 19:
                vyv vyvVar = (vyv) obj;
                vyvVar.getClass();
                eqh eqhVar = (eqh) this.receiver;
                eqhVar.getClass();
                Uri uriB6 = eqhVar.B6();
                if (uriB6 != null) {
                    if (vyvVar.equals(pyv.e)) {
                        d2wVar = d2w.FACEBOOK;
                    } else if (vyvVar.equals(ryv.e)) {
                        d2wVar = d2w.INSTAGRAM;
                    } else if (vyvVar.equals(syv.e)) {
                        d2wVar = d2w.MESSAGES;
                    } else if (vyvVar.equals(tyv.e)) {
                        d2wVar = d2w.NATIVE_PICKER;
                    }
                    ln1.f0(a930.G(eqhVar), null, null, new z1c((Object) eqhVar, (Object) uriB6, (Object) eqhVar.d.t(d2wVar), (Continuation) null, (byte) 21), 3);
                }
                return Unit.a;
            case 20:
                ckl cklVar = (ckl) obj;
                cklVar.getClass();
                return ((oxh) this.receiver).N(cklVar);
            case 21:
                ckl cklVar2 = (ckl) obj;
                cklVar2.getClass();
                return ((oxh) this.receiver).O(cklVar2);
            case 22:
                ListActionModalDialogConfig listActionModalDialogConfig = (ListActionModalDialogConfig) obj;
                listActionModalDialogConfig.getClass();
                ((hei) this.receiver).getClass();
                ListActionModalDialogFragment listActionModalDialogFragment = new ListActionModalDialogFragment();
                listActionModalDialogFragment.setArguments(ut3.X(new Pair("ListActionModalDialog.ArgKeys.Config", listActionModalDialogConfig)));
                return listActionModalDialogFragment;
            case 23:
                fbd fbdVar = (fbd) obj;
                fbdVar.getClass();
                ListMapViewComposeFragment listMapViewComposeFragment = (ListMapViewComposeFragment) this.receiver;
                wvh wvhVar = listMapViewComposeFragment.c;
                if (wvhVar == null) {
                    Intrinsics.l("showMapOptionsBottomSheetDialog");
                    throw null;
                }
                Object obj5 = wvhVar.get();
                obj5.getClass();
                l lVar = (l) obj5;
                y supportFragmentManager = listMapViewComposeFragment.requireActivity().getSupportFragmentManager();
                supportFragmentManager.getClass();
                Resources resources = listMapViewComposeFragment.getResources();
                resources.getClass();
                fio fioVar = new fio(resources, (xak) listMapViewComposeFragment.T().e, (kho) listMapViewComposeFragment.T().d, -1L, (g4y) listMapViewComposeFragment.T().j);
                String layerUid = fbdVar.a;
                if (layerUid == null) {
                    y50.Companion.getClass();
                    layerUid = y50.h.getLayerUid();
                }
                ((m) lVar).a(supportFragmentManager, -1L, fioVar, null, layerUid, false, false, MapPageContext.ListView, true, null, false);
                return Unit.a;
            case 24:
                kki kkiVar = (kki) obj;
                kkiVar.getClass();
                e6x e6xVar2 = ((tki) this.receiver).o;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, kkiVar));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                x8k x8kVar = (x8k) obj;
                x8kVar.getClass();
                tki tkiVar = (tki) this.receiver;
                tkiVar.getClass();
                ef00 ef00Var = (ef00) x9j.A(CollectionsKt.s0(((zi) oo3.s(tkiVar.g.k).b.getValue()).a, ((eli) tkiVar.n.b.getValue()).c()), x8kVar.c());
                if (ef00Var != null) {
                    boolean z2 = tkiVar.C6() instanceof bki;
                    long j4 = ef00Var.j;
                    if (z2) {
                        tkiVar.D6(new uki(j4));
                    } else {
                        tkiVar.D6(new xki(j4));
                    }
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                imi imiVar = (imi) this.receiver;
                imiVar.getClass();
                if (qn10Var instanceof pn10) {
                    ((imu) imiVar.f).a();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                v13 v13Var = (v13) obj;
                v13Var.getClass();
                ((rwi) this.receiver).B6(v13Var);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Location location = (Location) obj;
                location.getClass();
                ((daj) this.receiver).a(location);
                return Unit.a;
            default:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                tfj.k(((daj) this.receiver).b.a(), "LocationObservableBroker", "Location source reported error.  No location information available", th3, null, luv.b(pfj.a), 8);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xef(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xef(anh anhVar) {
        super(1, anhVar, anh.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;", 0);
        this.b = (byte) 16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xef(Object obj) {
        super(1, obj, p7h.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        this.b = (byte) 15;
    }
}
