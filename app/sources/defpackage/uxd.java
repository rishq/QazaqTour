package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.view.Window;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.friendsuggestionspage.FriendSuggestionsFragment;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.a;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.d;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import com.alltrails.alltrails.ui.photo.PhotoSuggestHideSuccessDialogFragment;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditActivity;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import com.alltrails.model.MapIdentifier;
import com.alltrails.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.CameraOptions;
import io.ktor.http.HeaderValueParam;
import io.ktor.http.auth.HeaderValueEncoding;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uxd implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uxd(ir5 ir5Var, r2e r2eVar, String str) {
        this.b = (byte) 2;
        this.c = r2eVar;
        this.d = str;
    }

    private final Object a(Object obj) {
        Pair pair;
        oph ophVar = (oph) this.c;
        List list = (List) this.d;
        yr9 yr9Var = (yr9) obj;
        yr9Var.getClass();
        int i = nph.a[ophVar.ordinal()];
        if (i == 1) {
            pair = new Pair(new z1o(0L), new z1o((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)));
        } else if (i == 2) {
            pair = new Pair(new z1o(0L), new z1o((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(0.0f)))));
        } else if (i == 3) {
            pair = new Pair(new z1o((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)), new z1o(0L));
        } else {
            if (i != 4) {
                k530.a();
                return null;
            }
            pair = new Pair(new z1o((((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32))) << 32)), new z1o(0L));
        }
        yr9.K(yr9Var, new rci(list, null, ((z1o) pair.b).a, ((z1o) pair.c).a, 0), 0L, 0L, 0.0f, null, 126);
        return Unit.a;
    }

    private final Object b(Object obj) {
        yth ythVar = (yth) this.c;
        Function0 function0 = (Function0) this.d;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (((z1o) obj).a & 4294967295L));
        float f = ythVar.a;
        int iD = ixr.d((int) (fIntBitsToFloat / f), 0, ythVar.b - 1);
        ((nqw) ythVar.c).setValue(Integer.valueOf(iD));
        ((nqw) ythVar.d).setValue(Boolean.TRUE);
        ythVar.e.h(iD * f);
        function0.invoke();
        return Unit.a;
    }

    private final Object c(Object obj) {
        Function1 function1 = (Function1) this.c;
        yth ythVar = (yth) this.d;
        function1.invoke(Integer.valueOf(ixr.d((int) (Float.intBitsToFloat((int) (((z1o) obj).a & 4294967295L)) / ythVar.a), 0, ythVar.b - 1)));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:212:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x027b A[LOOP:2: B:54:0x0275->B:56:0x027b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0311 A[LOOP:3: B:65:0x030b->B:67:0x0311, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [y9a] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r15v17, types: [kotlin.jvm.functions.Function1, shg] */
    /* JADX WARN: Type inference failed for: r2v2, types: [v7f, w7f] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        ?? arrayList;
        s16 s16Var;
        Integer num;
        Collection collection;
        ArrayList arrayList2;
        Long mapLocalId;
        Object fctVar;
        ArrayList arrayList3;
        gk gkVar;
        axu owuVar;
        Iterator it;
        byte b = this.b;
        int i = -1;
        byte b2 = 8;
        byte b3 = 4;
        byte b4 = 6;
        byte b5 = 3;
        ?? r12 = 0;
        ?? r13 = 0;
        boolean z = true;
        byte b6 = 0;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                final y yVar = (y) obj4;
                final uhl uhlVar = (uhl) obj3;
                ((gj9) obj).getClass();
                uwd uwdVar = new uwd() { // from class: vxd
                    @Override // defpackage.uwd
                    public final void onBackStackChanged() {
                        uhlVar.setValue(Boolean.valueOf(yVar.K() > 0));
                    }
                };
                uhlVar.setValue(Boolean.valueOf(yVar.K() > 0));
                yVar.o.add(uwdVar);
                return new wx2(yVar, uwdVar, b5);
            case 1:
                ?? r2 = (w7f) obj4;
                FriendSuggestionsFragment friendSuggestionsFragment = (FriendSuggestionsFragment) obj3;
                qyi qyiVar = (qyi) obj;
                if (qyiVar != null) {
                    if (qyiVar instanceof nyi) {
                        arrayList = new ArrayList(10);
                        for (int i2 = 0; i2 < 10; i2++) {
                            arrayList.add(new b36(i2, (byte) 0));
                        }
                    } else if (qyiVar instanceof kyi) {
                        Iterable iterable = (Iterable) ((kyi) qyiVar).a;
                        ArrayList arrayList4 = new ArrayList();
                        int i3 = 0;
                        for (Object obj5 : iterable) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                iz4.p();
                                throw null;
                            }
                            d26 d26Var = (d26) obj5;
                            Context contextRequireContext = friendSuggestionsFragment.requireContext();
                            contextRequireContext.getClass();
                            a36 a36VarQ = p9q.Q(d26Var, contextRequireContext, true, false, false, 12);
                            if (a36VarQ == null) {
                                s16Var = null;
                            } else {
                                long remoteId = d26Var.getConnection().getUser().getRemoteId();
                                int i5 = 0;
                                jv1 jv1Var = new jv1(2, (n1e) friendSuggestionsFragment.i.getValue(), n1e.class, "executeConnectionUpdate", "executeConnectionUpdate(Lcom/alltrails/alltrails/community/connections/model/ConnectionActionDetails;Lcom/alltrails/alltrails/util/analytics/AnalyticsEnumerations$CommunityConnectActionLocationValues;)V", i5, (byte) 25);
                                rud rudVar = new rud(1, friendSuggestionsFragment, FriendSuggestionsFragment.class, "onUserClicked", "onUserClicked(J)V", i5, (byte) 1);
                                l8i viewLifecycleOwner = friendSuggestionsFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                wic wicVar = friendSuggestionsFragment.g;
                                if (wicVar == null) {
                                    Intrinsics.l("feedAnalyticsLogger");
                                    throw null;
                                }
                                b06 b06Var = friendSuggestionsFragment.h;
                                if (b06Var == null) {
                                    Intrinsics.l("analyticsResourcesFactory");
                                    throw null;
                                }
                                s16Var = new s16(remoteId, a36VarQ, jv1Var, rudVar, viewLifecycleOwner, wicVar, 0, b06Var.a(x16.SuggestionsPage), 192);
                            }
                            if (s16Var != null) {
                                arrayList4.add(s16Var);
                            }
                            i3 = i4;
                        }
                        arrayList = arrayList4;
                    } else {
                        obj2 = null;
                        if (qyiVar instanceof myi) {
                            arrayList = y9a.b;
                        }
                    }
                    r2.l(arrayList);
                    return Unit.a;
                }
                obj2 = null;
                k530.a();
                return obj2;
            case 2:
                s2e s2eVar = (s2e) ((r2e) obj4).d.d.b.getValue();
                s2eVar.getClass();
                return s2e.c(s2eVar, null, (String) obj3, null, false, null, 29);
            case 3:
                GalleryPagerFragment galleryPagerFragment = (GalleryPagerFragment) obj4;
                n8e n8eVar = (n8e) obj3;
                lcq lcqVar = (lcq) obj;
                lcqVar.getClass();
                if (lcqVar instanceof gcq) {
                    List list = (List) galleryPagerFragment.a0().d.d();
                    if (list != null && (num = (Integer) galleryPagerFragment.a0().e.d()) != null) {
                        y8e y8eVar = (y8e) list.get(num.intValue());
                        pd00 pd00Var = (pd00) y8eVar.c.d();
                        if (pd00Var != null) {
                            Long l = (Long) y8eVar.h.d();
                            long jLongValue = l != null ? l.longValue() : 0L;
                            if (hzg.J(Long.valueOf(jLongValue))) {
                                t8k t8kVar = galleryPagerFragment.g;
                                if (t8kVar == null) {
                                    Intrinsics.l("mapPhotoWorker");
                                    throw null;
                                }
                                ut3.l0(ln1.D0(ln1.R(new rew(new m8k(t8kVar, jLongValue, (byte) 2), b6).m().s(new k8c(new r8e(galleryPagerFragment, b6), (byte) 22), Integer.MAX_VALUE)), "GalleryPagerFragment", null, null, new bz0(galleryPagerFragment, jLongValue, b2), 6), galleryPagerFragment);
                            } else {
                                int i6 = ShareActivity.I;
                                Context contextRequireContext2 = galleryPagerFragment.requireContext();
                                contextRequireContext2.getClass();
                                galleryPagerFragment.startActivity(wku.i(contextRequireContext2, pd00Var.getTrailRemoteId(), false));
                            }
                        }
                    }
                    Unit unit = Unit.a;
                } else if (lcqVar instanceof kcq) {
                    new PhotoSuggestHideSuccessDialogFragment().b0(galleryPagerFragment.getChildFragmentManager(), "PhotoSuggestHideSuccessDialogFragment");
                    Unit unit2 = Unit.a;
                } else if (lcqVar instanceof dcq) {
                    q activity = galleryPagerFragment.getActivity();
                    long j = ((dcq) lcqVar).a;
                    int i7 = TrailPhotoEditActivity.q;
                    Intent intent = new Intent(activity, (Class<?>) TrailPhotoEditActivity.class);
                    intent.putExtra("TRAIL_PHOTO_LOCAL_ID", j);
                    galleryPagerFragment.requireActivity().startActivity(intent);
                    Unit unit3 = Unit.a;
                } else if (lcqVar instanceof jcq) {
                    Resources resources = galleryPagerFragment.getResources();
                    resources.getClass();
                    k8c k8cVar = new k8c(galleryPagerFragment, (byte) 23);
                    ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                    sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 501, confirmationDialogFragment);
                    confirmationDialogFragment.g0(resources.getString(R.string.photo_delete_title));
                    confirmationDialogFragment.c0(resources.getString(R.string.photo_delete_confirmation));
                    confirmationDialogFragment.f0(resources.getString(R.string.photo_delete_delete_button));
                    String string = resources.getString(R.string.photo_delete_keep_button);
                    string.getClass();
                    confirmationDialogFragment.d0(string);
                    confirmationDialogFragment.u = new pv8(k8cVar, (byte) 0);
                    confirmationDialogFragment.b0(galleryPagerFragment.getChildFragmentManager(), "GalleryPagerFragment");
                    Unit unit4 = Unit.a;
                } else if (lcqVar instanceof fcq) {
                    vyx vyxVar = galleryPagerFragment.i;
                    if (vyxVar == null) {
                        Intrinsics.l("syncService");
                        throw null;
                    }
                    vyxVar.s(p2y.PhotoDeleted);
                    if (n8eVar.d.size() == 1) {
                        galleryPagerFragment.requireActivity().finish();
                    } else {
                        int i8 = 0;
                        for (y8e y8eVar2 : n8eVar.d) {
                            y8eVar2.getClass();
                            pd00 pd00Var2 = (pd00) y8eVar2.c.d();
                            if (pd00Var2 == null || pd00Var2.getRemoteId() != ((fcq) lcqVar).a) {
                                i8++;
                            } else {
                                i = i8;
                                ArrayList arrayListO0 = CollectionsKt.O0(n8eVar.d);
                                arrayListO0.remove(i);
                                n8eVar.d = arrayListO0;
                                n8eVar.notifyItemRemoved(i);
                            }
                        }
                        ArrayList arrayListO1 = CollectionsKt.O0(n8eVar.d);
                        arrayListO1.remove(i);
                        n8eVar.d = arrayListO1;
                        n8eVar.notifyItemRemoved(i);
                    }
                    q activity2 = galleryPagerFragment.getActivity();
                    if (activity2 != null) {
                        activity2.setResult(1);
                        Unit unit5 = Unit.a;
                    }
                } else if (lcqVar instanceof icq) {
                    ReportAndBlockPostConfirmationDialogFragment reportAndBlockPostConfirmationDialogFragment = new ReportAndBlockPostConfirmationDialogFragment();
                    y childFragmentManager = galleryPagerFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    reportAndBlockPostConfirmationDialogFragment.e0(childFragmentManager, new r8e(galleryPagerFragment, b5));
                    Unit unit6 = Unit.a;
                } else {
                    if (!lcqVar.equals(ecq.a) && !lcqVar.equals(hcq.a)) {
                        k530.a();
                        return null;
                    }
                    Unit unit7 = Unit.a;
                }
                return Unit.a;
            case 4:
                CameraOptions cameraOptions = (CameraOptions) obj;
                cameraOptions.getClass();
                ((Function1) obj4).invoke(new x7k(cameraOptions, (soj) obj3));
                return Unit.a;
            case 5:
                d dVar = (d) obj4;
                MapOptionsArgs.MapTypeArgs mapTypeArgs = (MapOptionsArgs.MapTypeArgs) obj3;
                Optional optional = (Optional) obj;
                optional.getClass();
                String str = (String) optional.orElse(null);
                dVar.getClass();
                y50.Companion.getClass();
                ArrayList arrayListA = k50.a();
                MapIdentifier mapIdentifier = mapTypeArgs.b;
                if (mapIdentifier != null && (mapLocalId = mapIdentifier.getMapLocalId()) != null) {
                    gfw gfwVarF = ((qty) dVar.d).f(mapLocalId.longValue());
                    try {
                        ect ectVar = gct.c;
                        fctVar = (List) gn1.U(h.b, new a(gfwVarF, null));
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    collection = (List) (fctVar instanceof fct ? null : fctVar);
                    if (collection == null) {
                        collection = y9a.b;
                    }
                    break;
                } else {
                    collection = y9a.b;
                }
                Collection collection2 = collection;
                HashSet hashSet = new HashSet(collection2.size());
                Iterator it2 = collection2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((s0k) it2.next()).c);
                }
                wra entries = y50.getEntries();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj6 : entries) {
                    if (hashSet.contains(((y50) obj6).getLayerUid())) {
                        arrayList5.add(obj6);
                    }
                }
                y.a("GetSupportedMapTypesUseCase", "downloadedMapLayers: " + arrayList5);
                y.a("GetSupportedMapTypesUseCase", "mapType: " + mapTypeArgs + ", country: " + str);
                if (str == null || str.equals("US")) {
                    arrayList2 = new ArrayList();
                    for (Object obj7 : arrayListA) {
                        if (w52.a0(new u50[]{u50.Unspecified, u50.OnlyUS}).contains(((y50) obj7).getSupportedRegionLimitations())) {
                            arrayList2.add(obj7);
                        }
                    }
                    y.a("GetSupportedMapTypesUseCase", "supportedMaps: " + arrayList2);
                } else {
                    arrayList2 = new ArrayList();
                    for (Object obj8 : arrayListA) {
                        if (((y50) obj8).getSupportedRegionLimitations() == u50.Unspecified) {
                            arrayList2.add(obj8);
                        }
                    }
                    y.a("GetSupportedMapTypesUseCase", "supportedMaps: " + arrayList2);
                }
                return CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.s0(arrayList2, arrayList5)));
            case 6:
                cyx cyxVar = (cyx) obj;
                cyxVar.getClass();
                ((nqw) cyxVar.x0).setValue(new s05(z6f.c((Map) obj4, new e49((LinkedHashMap) obj3, z ? (byte) 1 : (byte) 0))));
                String key = p9d.Cluster.getKey();
                key.getClass();
                b5c[] b5cVarArr = {new b5c(key)};
                y4c y4cVar = new y4c("has");
                y4cVar.a(b5cVarArr[0]);
                ((nqw) cyxVar.U0).setValue(new lyc((Value) y4cVar.c()));
                ((nqw) cyxVar.R0).setValue(new ujj(11L));
                return Unit.a;
            case 7:
                zaf zafVar = (zaf) obj;
                zafVar.getClass();
                long j2 = ((faf) ((jdf) obj3).b).a;
                yaf yafVar = zafVar.b;
                yafVar.getClass();
                ((Function1) obj4).invoke(new zaf(j2, yafVar));
                return Unit.a;
            case 8:
                bcf bcfVar = (bcf) obj4;
                Function1 function1 = (Function1) obj3;
                zaf zafVar2 = (zaf) obj;
                zafVar2.getClass();
                yaf yafVarA = zafVar2.b;
                if (yafVarA instanceof kaf) {
                    yafVarA = kaf.a((kaf) yafVarA, bcfVar.a().toAnalyticsValue(), null, null, 30);
                }
                function1.invoke(new zaf(0L, yafVarA));
                return Unit.a;
            case 9:
                lbf lbfVar = (lbf) obj4;
                idf idfVar = (idf) obj3;
                mpd mpdVar = idfVar.q;
                ir5 ir5Var = idfVar.e;
                ((jdf) obj).getClass();
                if (lbfVar != null) {
                    if (lbfVar instanceof kbf) {
                        g0r g0rVar = idfVar.i;
                        kbf kbfVar = (kbf) lbfVar;
                        iaf iafVar = kbfVar.a;
                        mpdVar.getClass();
                        mpdVar.c = kbfVar;
                        if (!iafVar.g && !g0rVar.a.getBoolean("HAS_SHOWN_GUIDE_LANGUAGE_DIALOG", false)) {
                            ln1.f0(a930.G(idfVar), null, null, new edf(idfVar, r12 == true ? 1 : 0, b6), 3);
                            g0rVar.h("HAS_SHOWN_GUIDE_LANGUAGE_DIALOG", true);
                        }
                        Object value = ((c6x) idfVar.m.getValue()).getValue();
                        value.getClass();
                        d4y d4yVar = (d4y) value;
                        boolean zE = g0rVar.e();
                        om9 om9Var = idfVar.f;
                        mr4 mr4VarG = a930.G(idfVar);
                        ir5Var.getClass();
                        om9Var.getClass();
                        long j3 = iafVar.a;
                        ArrayList arrayList6 = iafVar.e;
                        kcf kcfVar = iafVar.b;
                        String str2 = iafVar.d;
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj9 : arrayList6) {
                            byte b7 = b6;
                            if (obj9 instanceof acf) {
                                arrayList7.add(obj9);
                            }
                            b6 = b7;
                        }
                        byte b8 = b6;
                        ArrayList arrayList8 = new ArrayList();
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            oz4.w(arrayList8, ((acf) it3.next()).c);
                        }
                        ArrayList arrayList9 = new ArrayList(jz4.q(10, arrayList8));
                        Iterator it4 = arrayList8.iterator();
                        int i9 = b8;
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                iz4.p();
                                throw null;
                            }
                            ncf ncfVar = (ncf) next;
                            long j4 = ncfVar.j;
                            ArrayList arrayList10 = arrayList6;
                            long j5 = ncfVar.j;
                            arrayList9.add(new scf(ncfVar, fhz.o(new y60(-1L, j4, new x60(null, null), -1L), d4yVar), new jc8(j5, (byte) 17), new jc8(j5, (byte) 16), ir5.m(ncfVar, d4yVar), i10, oo3.U(om9Var.a(j5, ncfVar.k), mr4VarG, i5w.b, pm9.c)));
                            it4 = it4;
                            str2 = str2;
                            arrayList6 = arrayList10;
                            kcfVar = kcfVar;
                            i9 = i10;
                        }
                        return new jdf(new faf(j3, new r9f(arrayList6, kcfVar, str2, arrayList9, zE, iafVar.f), iafVar.g));
                    }
                    if (lbfVar instanceof jbf) {
                        o05 o05VarD6 = idfVar.D6();
                        ir5Var.getClass();
                        return new jdf(new eaf(o05VarD6));
                    }
                    if (lbfVar instanceof ibf) {
                        Throwable th2 = ((ibf) lbfVar).a;
                        y.c("GuideViewModel", "Error loading guide: " + th2.getMessage(), true);
                        mpdVar.c = null;
                        o05 o05VarD7 = idfVar.D6();
                        ir5Var.getClass();
                        return new jdf(new caf(th2, o05VarD7));
                    }
                }
                k530.a();
                return null;
            case 10:
                idf idfVar2 = (idf) obj4;
                d4y d4yVar2 = (d4y) obj3;
                ir5 ir5Var2 = idfVar2.e;
                jdf jdfVar = (jdf) idfVar2.c.d.b.getValue();
                d4yVar2.getClass();
                ir5Var2.getClass();
                jdfVar.getClass();
                gaf gafVar = jdfVar.b;
                faf fafVar = gafVar instanceof faf ? (faf) gafVar : null;
                if (fafVar == null) {
                    return jdfVar;
                }
                r9f r9fVar = fafVar.b;
                List<scf> list2 = r9fVar.d;
                ArrayList arrayList11 = new ArrayList(jz4.q(10, list2));
                for (scf scfVar : list2) {
                    ncf ncfVar2 = scfVar.a;
                    arrayList11.add(new scf(ncfVar2, fhz.o(new y60(-1L, ncfVar2.j, new x60(null, null), -1L), d4yVar2), scfVar.c, scfVar.d, ir5.m(ncfVar2, d4yVar2), scfVar.f, scfVar.g));
                }
                return new jdf(new faf(fafVar.a, new r9f(r9fVar.a, r9fVar.b, r9fVar.c, arrayList11, r9fVar.e, r9fVar.f), fafVar.c));
            case 11:
                cls clsVar = (cls) obj4;
                cls clsVar2 = (cls) obj3;
                MatchResult matchResult = (MatchResult) obj;
                if (clsVar.b == -1) {
                    clsVar.b = matchResult.c().b;
                }
                clsVar2.b = matchResult.c().c + 1;
                return "";
            case 12:
                m1i m1iVar = (m1i) obj4;
                gwh gwhVar = (gwh) obj;
                gwhVar.getClass();
                Class<m1i> cls = m1i.class;
                cd2.B(gwhVar, m1iVar.e().b, new q2e(0, m1iVar, cls, "retry", "retry()V", 0, (byte) 20));
                gwh.g(gwhVar, m1iVar.c(), new cpg(m1iVar), new gh5(true, 2145165090, new fr(m1iVar, (gh5) obj3, b2)), 12);
                cd2.B(gwhVar, m1iVar.e().c, new q2e(0, m1iVar, cls, "retry", "retry()V", 0, (byte) 21));
                if (m1iVar.c() > 3) {
                    j15 j15VarE = m1iVar.e();
                    j15VarE.getClass();
                    if (j15VarE.c.a) {
                        gwhVar.d("EndOfList", new b7a(b5), "EndOfList", nn1.e);
                    }
                }
                return Unit.a;
            case 13:
                ysf ysfVar = (ysf) obj4;
                Function1 function2 = (Function1) obj3;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                fos.v(m0iVar, R.string.hike_together_upcoming, ysfVar.a, false, function2);
                fos.v(m0iVar, R.string.hike_together_past, ysfVar.b, true, function2);
                if (ysfVar.d) {
                    m0i.e(m0iVar, null, null, sao.b, 3);
                }
                return Unit.a;
            case 14:
                return HttpAuthHeader.Parameterized.render$lambda$4((HttpAuthHeader.Parameterized) obj4, (HeaderValueEncoding) obj3, (HeaderValueParam) obj);
            case 15:
                t5g t5gVar = (t5g) obj4;
                Throwable th3 = (Throwable) obj3;
                ggl gglVar = (ggl) obj;
                gglVar.getClass();
                long jD = t5gVar.c.d();
                String str3 = gglVar.b;
                String str4 = gglVar.a;
                String canonicalName = th3.getClass().getCanonicalName();
                if (canonicalName == null) {
                    canonicalName = th3.getClass().getSimpleName();
                }
                String message = th3.getMessage();
                if (message == null) {
                    message = "Unexpected error";
                }
                bqj bqjVar = new bqj();
                bqjVar.put("url.full", str3);
                bqjVar.put("http.request.method", str4);
                bqjVar.put("error.type", canonicalName);
                bqjVar.put("exception.message", message);
                bqjVar.put("user_agent.name", "HttpURLConnection");
                bqjVar.put("user_agent.version", String.valueOf(Build.VERSION.SDK_INT));
                Map mapB = bqjVar.b();
                e4a e4aVar = e4a.c;
                ufy ufyVar = t5gVar.d;
                String str5 = str4 + ServerSentEventKt.SPACE + t5gVar.j.invoke();
                AtomicLong atomicLong = t5gVar.k;
                long j6 = atomicLong.get() == -1 ? t5gVar.g : atomicLong.get();
                gta gtaVar = gta.c;
                ajv ajvVar = e4aVar.b;
                if (ajvVar != ajv.DEFAULT) {
                    mapB = sjk.i(mapB, new Pair("emb.private.send_mode", ajvVar.name()));
                }
                zti.K(ufyVar, str5, j6, jD, gtaVar, null, e4aVar, mapB, null, 720);
                return Unit.a;
            case 16:
                uhg uhgVar = (uhg) obj4;
                ?? r15 = (shg) obj3;
                g36 g36Var = (g36) obj;
                g36Var.getClass();
                qyi qyiVar2 = g36Var.a;
                if (qyiVar2 instanceof kyi) {
                    Object obj10 = ((kyi) qyiVar2).a;
                    if (obj10 instanceof h56) {
                        ln1.f0(uhgVar.f, null, null, new tzf(uhgVar, (h56) obj10, r13 == true ? 1 : 0, b3), 3);
                    }
                }
                uhgVar.h.g(g36Var.b);
                if (r15 != null) {
                    r15.invoke(g36Var);
                }
                return Unit.a;
            case 17:
                ld4 ld4Var = (ld4) obj4;
                uqg uqgVar = (uqg) obj3;
                prg prgVar = (prg) obj;
                prgVar.getClass();
                tfg tfgVar = prgVar.d;
                ArrayList arrayList12 = new ArrayList(jz4.q(10, tfgVar));
                for (nqg jqgVar : tfgVar.b) {
                    if (jqgVar instanceof jqg) {
                        kd4 kd4Var = ld4Var.i;
                        jd4 jd4Var = kd4Var.a;
                        jd4Var.getClass();
                        eir eirVar = yog.a[jd4Var.ordinal()] == 1 ? eir.Completed : eir.InProgress;
                        int i11 = kd4Var.c;
                        int i12 = kd4Var.g;
                        String str6 = kd4Var.d;
                        String str7 = kd4Var.e;
                        float f = kd4Var.f;
                        eirVar.getClass();
                        str6.getClass();
                        jqgVar = new jqg(eirVar, i11, i12, str6, str7, f);
                    }
                    arrayList12.add(jqgVar);
                }
                tfg tfgVarC0 = isg.c0(arrayList12);
                trg trgVar = new trg(rqg.a[ld4Var.i.a.ordinal()] == 1 ? R.string.challenges_toast_joined_success_message : R.string.challenges_toast_left_success_message);
                uqgVar.g.getClass();
                return prg.a(prgVar, tfgVarC0, trgVar, null, vge.L(ld4Var), false, false, arg.a, vge.N(ld4Var), vge.M(ld4Var), 7975);
            case 18:
                a0h a0hVar = (a0h) obj4;
                jdq jdqVar = (jdq) obj3;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                if (((Number) a0hVar.q.e()).floatValue() > 0.0f) {
                    idq.y(idqVar, jdqVar, 0, 0, new ojd(a0hVar, (byte) 25), 4);
                }
                return Unit.a;
            case 19:
                zbh zbhVar = (zbh) obj4;
                Throwable cause = (Throwable) obj3;
                ufy ufyVar2 = (ufy) obj;
                ufyVar2.getClass();
                qtg qtgVar = zbhVar.i;
                t7a t7aVar = zbhVar.j;
                String strA = qtgVar.h.A();
                pfy pfyVar = new pfy(null);
                x4i.Companion.getClass();
                x4i x4iVarA = w4i.a(cause);
                pfyVar.a("exception.type", x4iVarA.a, true);
                String str8 = x4iVarA.b;
                pfyVar.a("exception.message", str8 != null ? str8 : "", true);
                List list3 = x4iVarA.c;
                mgh mghVar = KTypeProjection.c;
                fgh fghVarB = tos.b(String.class);
                mghVar.getClass();
                egh eghVarH0 = jq6.h0(tos.c(List.class, mgh.a(fghVarB)));
                t7aVar.getClass();
                pfyVar.a("exception.stacktrace", ta20.C(c7a.a.c(eghVarH0, list3)), true);
                pfyVar.a("log.record.uid", strA, true);
                pfyVar.a("emb.android.crash_number", String.valueOf(d3j.O(qtgVar.i, ibo.CRASH, null, null, 6)), true);
                n4a.d.getClass();
                String str9 = n4a.e;
                ArrayList arrayList13 = new ArrayList();
                while (cause != null && !cause.equals(cause.getCause())) {
                    x4i.Companion.getClass();
                    x4i x4iVarA2 = w4i.a(cause);
                    if (arrayList13.contains(x4iVarA2)) {
                        mgh mghVar2 = KTypeProjection.c;
                        fgh fghVarB2 = tos.b(x4i.class);
                        mghVar2.getClass();
                        pfyVar.a(str9, ta20.C(c7a.a.c(jq6.h0(tos.c(List.class, mgh.a(fghVarB2))), arrayList13)), true);
                        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
                        allStackTraces.getClass();
                        arrayList3 = new ArrayList(allStackTraces.size());
                        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                            Thread key2 = entry.getKey();
                            key2.getClass();
                            StackTraceElement[] value2 = entry.getValue();
                            value2.getClass();
                            rry rryVarI = y7.i(key2, value2, 200);
                            arrayList3.add(new hry(rryVarI.a, rryVarI.b, rryVarI.c, rryVarI.d, rryVarI.e, rryVarI.f));
                        }
                        mgh mghVar3 = KTypeProjection.c;
                        fgh fghVarB3 = tos.b(hry.class);
                        mghVar3.getClass();
                        pfyVar.a("emb.android.threads", ta20.C(c7a.a.c(jq6.h0(tos.c(List.class, mgh.a(fghVarB3))), arrayList3)), true);
                        gkVar = zbhVar.m;
                        if (gkVar != null || (owuVar = (axu) gkVar.invoke(pfyVar)) == null) {
                            owuVar = new owu(pfyVar, (byte) 3);
                        }
                        zti.y(ufyVar2, owuVar, kfj.ERROR, "", null, 24);
                        it = zbhVar.l.iterator();
                        while (it.hasNext()) {
                            ((rp6) it.next()).d(strA);
                        }
                        return Unit.a;
                    }
                    arrayList13.add(0, x4iVarA2);
                    cause = cause.getCause();
                }
                mgh mghVar4 = KTypeProjection.c;
                fgh fghVarB4 = tos.b(x4i.class);
                mghVar4.getClass();
                pfyVar.a(str9, ta20.C(c7a.a.c(jq6.h0(tos.c(List.class, mgh.a(fghVarB4))), arrayList13)), true);
                Map<Thread, StackTraceElement[]> allStackTraces2 = Thread.getAllStackTraces();
                allStackTraces2.getClass();
                arrayList3 = new ArrayList(allStackTraces2.size());
                while (r0.hasNext()) {
                    Thread key3 = entry.getKey();
                    key3.getClass();
                    StackTraceElement[] value3 = entry.getValue();
                    value3.getClass();
                    rry rryVarI2 = y7.i(key3, value3, 200);
                    arrayList3.add(new hry(rryVarI2.a, rryVarI2.b, rryVarI2.c, rryVarI2.d, rryVarI2.e, rryVarI2.f));
                }
                mgh mghVar5 = KTypeProjection.c;
                fgh fghVarB5 = tos.b(hry.class);
                mghVar5.getClass();
                pfyVar.a("emb.android.threads", ta20.C(c7a.a.c(jq6.h0(tos.c(List.class, mgh.a(fghVarB5))), arrayList3)), true);
                gkVar = zbhVar.m;
                if (gkVar != null) {
                    owuVar = new owu(pfyVar, (byte) 3);
                } else {
                    owuVar = new owu(pfyVar, (byte) 3);
                }
                zti.y(ufyVar2, owuVar, kfj.ERROR, "", null, 24);
                it = zbhVar.l.iterator();
                while (it.hasNext()) {
                    ((rp6) it.next()).d(strA);
                }
                return Unit.a;
            case 20:
                ugh ughVar = (ugh) obj3;
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                float fFloatValue = (((Number) ((Function0) obj4).invoke()).floatValue() * 0.100000024f) + 1.0f;
                rdtVar.s(fFloatValue);
                rdtVar.v(fFloatValue);
                rdtVar.f(ughVar == ugh.GRAPHICS_LAYER);
                return Unit.a;
            case 21:
                k930 k930Var = (k930) obj3;
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) k930Var.c;
                y.b("KeyedDisposableQueue - " + obj4, "failed, next in queue: " + concurrentHashMap.get(obj4), th4);
                xd5 xd5Var = (xd5) concurrentHashMap.remove(obj4);
                if (xd5Var != null) {
                    byte b9 = 21;
                    ((ConcurrentHashMap) k930Var.d).put(obj4, cn1.i0(xd5Var, new uxd(obj4, k930Var, b9), new y2e(k930Var, obj4, b9)));
                }
                return Unit.a;
            case 22:
                xr xrVar = (xr) obj;
                xrVar.getClass();
                xr.c(xrVar, new m9v(0.5f), new gh5(true, 1710293580, new ydc(obj4, obj3, (byte) 29)), 14);
                return Unit.a;
            case 23:
                tfg tfgVar2 = (tfg) obj4;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0i.g(m0iVar2, tfgVar2.b.size(), new wl(tfgVar2, b4), new gh5(true, -2032513828, new fr(tfgVar2, (cph) obj3, (byte) 9)), 4);
                return Unit.a;
            case 24:
                return a(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                r8i r8iVar = (r8i) obj;
                r8iVar.getClass();
                return new grh(r8iVar, (xtx) obj4, (Function0) obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Window window = (Window) obj4;
                uhl uhlVar2 = (uhl) obj3;
                ((gj9) obj).getClass();
                n530 n530Var = window != null ? new n530(window, window.getDecorView()) : null;
                boolean zC = n530Var != null ? n530Var.a.c() : false;
                if (n530Var != null) {
                    n530Var.a(false);
                }
                ((Function1) uhlVar2.getValue()).invoke(Boolean.TRUE);
                return new xrh(n530Var, zC, uhlVar2);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return b(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return c(obj);
            default:
                lwh lwhVar = (lwh) obj3;
                hs8 hs8VarB = ((uwh) obj4).b(((Integer) obj).intValue());
                int i13 = hs8VarB.b;
                List list4 = hs8VarB.a;
                ArrayList arrayList14 = new ArrayList(list4.size());
                int size = list4.size();
                int i14 = 0;
                for (int i15 = 0; i15 < size; i15++) {
                    int i16 = (int) ((d5f) list4.get(i15)).a;
                    arrayList14.add(new Pair(Integer.valueOf(i13), new b96(lwhVar.a(i14, i16))));
                    i13++;
                    i14 += i16;
                }
                return arrayList14;
        }
    }

    public /* synthetic */ uxd(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ uxd(Function1 function1, oqe oqeVar, soj sojVar) {
        this.b = (byte) 4;
        this.c = function1;
        this.d = sojVar;
    }
}
