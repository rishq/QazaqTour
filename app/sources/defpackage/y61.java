package defpackage;

import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import com.qazaqtour.qazaqtour.ui.parks.b;
import com.qazaqtour.model.filter.BoundingBoxFilter;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.FilterKt;
import com.qazaqtour.model.filter.LocationFilter;
import com.qazaqtour.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;
import com.google.android.material.textfield.TextInputEditText;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y61 extends xp implements Function2 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y61(nzu nzuVar, byte b) {
        super(2, nzuVar, nzu.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4);
        this.b = b;
        switch (b) {
            case 19:
                super(2, nzuVar, nzu.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:393:0x0824  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object value;
        ufb ufbVar;
        BoundingBoxFilter exploreBox;
        khm khmVar;
        jhm jhmVar;
        jhm jhmVar2;
        Object obj3;
        iaq iaqVar;
        rbq rbqVar;
        Long l;
        Continuation continuation;
        ilz ilzVar;
        bpy bpyVar;
        Object value2;
        fy fyVar;
        Object value3;
        Object objS0;
        List list;
        Object gyVar;
        bpy bpyVar2;
        fy fyVar2;
        List list2;
        Object fctVar;
        Object next;
        String str;
        byte b = 6;
        Continuation continuation2 = null;
        switch (this.b) {
            case 0:
                String str2 = (String) obj;
                str2.getClass();
                va0.r((va0) this.receiver, str2, (Map) obj2, 4);
                return Unit.a;
            case 1:
                q15 q15Var = (q15) obj;
                la5 la5Var = (la5) this.receiver;
                la5Var.getClass();
                String strM626getIdDKY8Xjw = q15Var.m626getIdDKY8Xjw();
                String str3 = la5Var.n;
                if (!(str3 != null ? jys.m554equalsimpl0(strM626getIdDKY8Xjw, str3) : false)) {
                    return q15Var;
                }
                la5Var.n = null;
                return q15.m623copy4XMZz9o$default(q15Var, null, null, null, null, true, null, null, 111, null);
            case 2:
                aub aubVar = (aub) obj;
                pub pubVar = (pub) this.receiver;
                pubVar.getClass();
                aubVar.getClass();
                if (aubVar instanceof ytb) {
                    pubVar.k.invoke(Boolean.FALSE);
                }
                hvb hvbVar = pubVar.b;
                hvbVar.getClass();
                e6x e6xVar = hvbVar.p;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, i7w.a((i7w) value, aubVar, false, false, 6)));
                return Unit.a;
            case 3:
                yq7 yq7Var = (yq7) this.receiver;
                yq7Var.getClass();
                if (!Intrinsics.f((iu7) obj, iu7.a)) {
                    k530.a();
                    return null;
                }
                ln1.f0(a930.G(yq7Var), yq7Var.y, null, new tl7(yq7Var, null, (byte) 1), 2);
                dl20 dl20Var = yq7Var.h;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                vl7 vl7Var = vl7.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(vl7Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) vl7Var, (Continuation) null, (byte) 29), 3);
                return Unit.a;
            case 4:
                ((yq7) this.receiver).M4(((Boolean) obj).booleanValue());
                return Unit.a;
            case 5:
                String str4 = (String) obj;
                str4.getClass();
                va0.r((va0) this.receiver, str4, (Map) obj2, 4);
                return Unit.a;
            case 6:
                y8b y8bVar = (y8b) obj;
                v7b v7bVar = (v7b) this.receiver;
                v7bVar.getClass();
                y8bVar.getClass();
                v7bVar.b(new s8b(y8bVar));
                return Unit.a;
            case 7:
                ftb ftbVar = (ftb) obj;
                q3c q3cVar = (q3c) this.receiver;
                q3cVar.getClass();
                if (!(ftbVar instanceof zsb)) {
                    q3cVar.D6();
                }
                if (ftbVar != null) {
                    boolean z = ftbVar instanceof btb;
                    itb itbVar = itb.a;
                    if (z) {
                        btb btbVar = (btb) ftbVar;
                        if (btbVar.a().isEmpty()) {
                            q3cVar.k3(itbVar);
                            if (btbVar instanceof atb) {
                                atb atbVar = (atb) btbVar;
                                q3cVar.k3(new gtb(atbVar.b, atbVar.a));
                            } else if (btbVar instanceof ctb) {
                                q3cVar.k3(new htb(((ctb) btbVar).a));
                            } else {
                                k530.a();
                            }
                        } else {
                            q3cVar.k3(new jtb(btbVar.a()));
                            ln1.f0(a930.G(q3cVar), null, null, new o0c(q3cVar, null, b), 3);
                        }
                    } else if (ftbVar instanceof etb) {
                        q3cVar.k3(new jtb(((etb) ftbVar).a()));
                        ln1.f0(a930.G(q3cVar), null, null, new o0c(q3cVar, null, (byte) 28), 3);
                    } else {
                        if (ftbVar instanceof zsb) {
                            q3cVar.k3(itbVar);
                        }
                        k530.a();
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 8:
                Filter filter = (Filter) obj;
                q3c q3cVar2 = (q3c) this.receiver;
                int i = q3c.V2;
                q3cVar2.q.getClass();
                filter.getClass();
                LocationFilter location = filter.getLocation();
                if ((location != null ? location.getBoundingBox() : null) != null || FilterKt.isDistanceAwayApplied(filter)) {
                    ufbVar = null;
                } else {
                    LocationFilter location2 = filter.getLocation();
                    if ((location2 != null ? location2.getExploreBox() : null) != null) {
                        y.e("ExploreViewModel", "Reentering map for " + filter.getLocation());
                        LocationFilter location3 = filter.getLocation();
                        if (location3 == null || (exploreBox = location3.getExploreBox()) == null) {
                            ufbVar = null;
                        } else {
                            ufbVar = new ufb(FilterKt.toSimpleBounds(exploreBox), true);
                        }
                    } else {
                        ufbVar = null;
                    }
                }
                if (ufbVar != null) {
                    y.a("MapBounds", "map change: " + ufbVar);
                    ln1.f0(a930.G(q3cVar2), null, null, new f2c(q3cVar2, null, ufbVar, (byte) 0), 3);
                }
                return Unit.a;
            case 9:
                ((t4y) this.receiver).a((CharSequence) obj);
                return Unit.a;
            case 10:
                ((Toolbar) this.receiver).setTitle((CharSequence) obj);
                return Unit.a;
            case 11:
                ((a) this.receiver).M4(((Boolean) obj).booleanValue());
                return Unit.a;
            case 12:
                iga igaVar = (iga) obj;
                ((nhm) this.receiver).getClass();
                igaVar.getClass();
                hga hgaVar = igaVar.a;
                if (hgaVar == null || (khmVar = (khm) nhm.b.get(hgaVar.a)) == null) {
                    return null;
                }
                String str5 = hgaVar.g;
                if (!Intrinsics.f(str5, "rain")) {
                    if (Intrinsics.f(str5, "snow")) {
                        jhmVar2 = jhm.Snow;
                    } else {
                        jhmVar = null;
                    }
                    return new lhm(khmVar, jhmVar, hgaVar.b, hgaVar.c, hgaVar.d, hgaVar.e, hgaVar.f);
                }
                jhmVar2 = jhm.Rain;
                jhmVar = jhmVar2;
                return new lhm(khmVar, jhmVar, hgaVar.b, hgaVar.c, hgaVar.d, hgaVar.e, hgaVar.f);
            case 13:
                jhp jhpVar = (jhp) obj;
                b bVar = (b) this.receiver;
                if (jhpVar instanceof ihp) {
                    lw2 lw2Var = bVar.f;
                    List list3 = ((ihp) jhpVar).a.a;
                    lw2Var.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list3) {
                        if (obj4 instanceof sgp) {
                            arrayList.add(obj4);
                        }
                    }
                    sgp sgpVar = (sgp) CollectionsKt.firstOrNull(arrayList);
                    if (sgpVar == null || (obj3 = sgpVar.a) == null) {
                        obj3 = y9a.b;
                    }
                    lw2Var.a.l(obj3);
                } else {
                    bVar.getClass();
                }
                return Unit.a;
            case 14:
                jhp jhpVar2 = (jhp) obj;
                b bVar2 = (b) this.receiver;
                bVar2.getClass();
                if (jhpVar2 instanceof ihp) {
                    long j = ((ihp) jhpVar2).a.b.a;
                    if (bVar2.C6() != j) {
                        bVar2.d.c(Long.valueOf(j), "ParkIdKey");
                    }
                    e6x e6xVar2 = bVar2.u;
                    Long lValueOf = Long.valueOf(j);
                    e6xVar2.getClass();
                    e6xVar2.m(null, lValueOf);
                }
                return Unit.a;
            case 15:
                mr00 mr00Var = (mr00) obj;
                ((gaq) this.receiver).getClass();
                mr00Var.getClass();
                sr00 sr00Var = mr00Var.a;
                String str6 = sr00Var != null ? sr00Var.a : null;
                if (str6 == null) {
                    str6 = "";
                }
                List<vr00> list4 = mr00Var.b;
                ArrayList arrayList2 = new ArrayList();
                for (vr00 vr00Var : list4) {
                    o6q o6qVar = vr00Var.a;
                    Long l2 = o6qVar != null ? o6qVar.a : null;
                    ya00 ya00Var = vr00Var.b;
                    sxo sxoVarC = ya00Var != null ? us5.c(ya00Var) : null;
                    if (l2 == null || sxoVarC == null) {
                        iaqVar = null;
                    } else {
                        long jLongValue = l2.longValue();
                        y5q y5qVar = (o6qVar == null || (rbqVar = o6qVar.c) == null || (l = rbqVar.a) == null) ? null : new y5q(l.longValue(), rbqVar.b);
                        String str7 = o6qVar != null ? o6qVar.b : null;
                        String str8 = vr00Var.c;
                        iaqVar = new iaq(jLongValue, y5qVar, str7, str8 == null ? "" : str8, sxoVarC);
                    }
                    if (iaqVar != null) {
                        arrayList2.add(iaqVar);
                    }
                }
                pr00 pr00Var = sr00Var != null ? sr00Var.b : null;
                return new daq(str6, arrayList2, new haq(pr00Var != null ? pr00Var.b : null, pr00Var != null ? pr00Var.c : null, pr00Var != null ? pr00Var.a : null));
            case 16:
                float fFloatValue = ((Number) obj).floatValue();
                ypr yprVar = (ypr) this.receiver;
                boolean zB = yprVar.b();
                fqw fqwVar = yprVar.f;
                float f = 0.0f;
                if (!zB) {
                    if (yprVar.a() > yprVar.c()) {
                        ((Function0) yprVar.b.getValue()).invoke();
                    }
                    ln1.f0(yprVar.a, null, null, new y01(yprVar, f, null, (byte) 2), 3);
                    if (fqwVar.g() == 0.0f || fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    fqwVar.h(0.0f);
                    f = fFloatValue;
                }
                return new Float(f);
            case 17:
                hnt hntVar = (hnt) this.receiver;
                hntVar.getClass();
                hntVar.c.I4(new lgt(hntVar, (xr10) obj, b));
                return Unit.a;
            case 18:
                long j2 = ((ge20) obj).a;
                nzu nzuVar = (nzu) this.receiver;
                ln1.f0(nzuVar.M.c(), null, null, new lzu(nzuVar, j2, null, (byte) 2), 3);
                return Unit.a;
            case 19:
                long j3 = ((ge20) obj).a;
                nzu nzuVar2 = (nzu) this.receiver;
                ln1.f0(nzuVar2.M.c(), null, null, new lzu(nzuVar2, j3, null, (byte) 1), 3);
                return Unit.a;
            case 20:
                fa5 fa5Var = (fa5) obj;
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = (SingleCommunityFeedPostFragment) this.receiver;
                usu usuVar = SingleCommunityFeedPostFragment.D;
                singleCommunityFeedPostFragment.getClass();
                if (fa5Var != null) {
                    if (fa5Var instanceof y95) {
                        jew jewVarB0 = singleCommunityFeedPostFragment.b0();
                        q15 q15Var2 = ((y95) fa5Var).a;
                        String strM626getIdDKY8Xjw2 = q15Var2.m626getIdDKY8Xjw();
                        strM626getIdDKY8Xjw2.getClass();
                        k35 k35Var = jewVarB0.f;
                        kiu kiuVar = new kiu(jewVarB0, (byte) 24);
                        k35Var.getClass();
                        k35Var.f = new i35((byte) 0, strM626getIdDKY8Xjw2, kiuVar);
                        TextInputEditText textInputEditText = singleCommunityFeedPostFragment.c0().u;
                        textInputEditText.setText("");
                        textInputEditText.clearFocus();
                        Object systemService = textInputEditText.getContext().getSystemService("input_method");
                        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                        if (inputMethodManager != null) {
                            inputMethodManager.hideSoftInputFromWindow(textInputEditText.getWindowToken(), 0);
                        }
                        singleCommunityFeedPostFragment.b0().d.g.B();
                        dew dewVarE0 = singleCommunityFeedPostFragment.e0();
                        ydw ydwVar = dewVarE0 instanceof ydw ? (ydw) dewVarE0 : null;
                        pz0 pz0Var = ydwVar != null ? ydwVar.b : null;
                        if (pz0Var != null) {
                            ofw ofwVar = singleCommunityFeedPostFragment.q;
                            if (ofwVar == null) {
                                Intrinsics.l("analyticsLogger");
                                throw null;
                            }
                            ofwVar.c(pz0Var, q15Var2);
                        } else {
                            qyi qyiVar = ((pew) singleCommunityFeedPostFragment.g0().k.b.getValue()).a;
                            kyi kyiVar = qyiVar instanceof kyi ? (kyi) qyiVar : null;
                            if (kyiVar != null) {
                                ofw ofwVar2 = singleCommunityFeedPostFragment.q;
                                if (ofwVar2 == null) {
                                    Intrinsics.l("analyticsLogger");
                                    throw null;
                                }
                                ofwVar2.c(ofwVar2.a((com.qazaqtour.invalid.localmunity.service.feed.models.a) kyiVar.a), q15Var2);
                            }
                        }
                    } else if (fa5Var instanceof x95) {
                        nn1.H(singleCommunityFeedPostFragment).b(new cq7(singleCommunityFeedPostFragment, R.string.error_posting_comment, continuation2, b));
                    } else if (fa5Var instanceof da5) {
                        singleCommunityFeedPostFragment.b0().d.g.C();
                    } else if (fa5Var instanceof aa5) {
                        aa5 aa5Var = (aa5) fa5Var;
                        q15 q15Var3 = aa5Var.b;
                        singleCommunityFeedPostFragment.h0(aa5Var.a);
                        dew dewVarE1 = singleCommunityFeedPostFragment.e0();
                        ydw ydwVar2 = dewVarE1 instanceof ydw ? (ydw) dewVarE1 : null;
                        pz0 pz0Var2 = ydwVar2 != null ? ydwVar2.b : null;
                        if (pz0Var2 != null) {
                            ofw ofwVar3 = singleCommunityFeedPostFragment.q;
                            if (ofwVar3 == null) {
                                Intrinsics.l("analyticsLogger");
                                throw null;
                            }
                            ofwVar3.b(pz0Var2, q15Var3);
                        } else {
                            qyi qyiVar2 = ((pew) singleCommunityFeedPostFragment.g0().k.b.getValue()).a;
                            kyi kyiVar2 = qyiVar2 instanceof kyi ? (kyi) qyiVar2 : null;
                            if (kyiVar2 != null) {
                                ofw ofwVar4 = singleCommunityFeedPostFragment.q;
                                if (ofwVar4 == null) {
                                    Intrinsics.l("analyticsLogger");
                                    throw null;
                                }
                                com.qazaqtour.invalid.localmunity.service.feed.models.a aVar = (com.qazaqtour.invalid.localmunity.service.feed.models.a) kyiVar2.a;
                                q15Var3.getClass();
                                ofwVar4.b(ofwVar4.a(aVar), q15Var3);
                            }
                        }
                    } else {
                        Continuation continuation3 = null;
                        if (fa5Var instanceof z95) {
                            nn1.H(singleCommunityFeedPostFragment).b(new cq7(singleCommunityFeedPostFragment, R.string.error_deleting_comment, continuation3, b));
                        } else if (fa5Var instanceof ba5) {
                            singleCommunityFeedPostFragment.h0(ae3.INSTANCE.toApi(((ba5) fa5Var).a));
                        } else if (fa5Var instanceof ea5) {
                            wvh wvhVar = singleCommunityFeedPostFragment.i;
                            if (wvhVar == null) {
                                Intrinsics.l("feedResourcesProvider");
                                throw null;
                            }
                            ((mnc) wvhVar.get()).r.a.D(((ea5) fa5Var).a, null);
                        } else if (fa5Var instanceof ca5) {
                            ReportAndBlockPostConfirmationDialogFragment reportAndBlockPostConfirmationDialogFragment = new ReportAndBlockPostConfirmationDialogFragment();
                            y parentFragmentManager = singleCommunityFeedPostFragment.getParentFragmentManager();
                            parentFragmentManager.getClass();
                            reportAndBlockPostConfirmationDialogFragment.e0(parentFragmentManager, new mdw((Object) singleCommunityFeedPostFragment, (Object) fa5Var, (byte) 0));
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 21:
                mew mewVar = (mew) obj;
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment2 = (SingleCommunityFeedPostFragment) this.receiver;
                usu usuVar2 = SingleCommunityFeedPostFragment.D;
                singleCommunityFeedPostFragment2.getClass();
                if (mewVar == null) {
                    k530.a();
                    return null;
                }
                ReportAndBlockPostConfirmationDialogFragment reportAndBlockPostConfirmationDialogFragment2 = new ReportAndBlockPostConfirmationDialogFragment();
                y parentFragmentManager2 = singleCommunityFeedPostFragment2.getParentFragmentManager();
                parentFragmentManager2.getClass();
                reportAndBlockPostConfirmationDialogFragment2.e0(parentFragmentManager2, new kiu(singleCommunityFeedPostFragment2, (byte) 23));
                return Unit.a;
            case 22:
                List list5 = (List) obj;
                imz imzVar = (imz) this.receiver;
                b6x b6xVar = imzVar.c;
                DateTimeFormatter dateTimeFormatter = fgz.a;
                list5.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj5 : list5) {
                    x70 x70Var = ((y70) obj5).g;
                    Object arrayList3 = linkedHashMap.get(x70Var);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(x70Var, arrayList3);
                    }
                    ((List) arrayList3).add(obj5);
                }
                u70 u70Var = u70.a;
                List listJ = iz4.j(s70.a, t70.a, w70.a, u70Var);
                ArrayList arrayList4 = new ArrayList();
                Iterator it = listJ.iterator();
                while (true) {
                    continuation = continuation2;
                    if (!it.hasNext()) {
                        List list6 = list5;
                        if (arrayList4.isEmpty()) {
                            imzVar.e = 0;
                            b6xVar.getClass();
                            e6x e6xVar3 = b6xVar.c;
                            do {
                                value3 = e6xVar3.getValue();
                                ((jlz) b6xVar.U4()).getClass();
                            } while (!e6xVar3.k(value3, new jlz()));
                        } else {
                            imzVar.e = list6.size();
                            gy gyVar2 = (gy) CollectionsKt.U(arrayList4);
                            int size = list6.size();
                            fy fyVar3 = gyVar2.b;
                            List list7 = gyVar2.c;
                            int i2 = fmz.a[fyVar3.ordinal()];
                            if (i2 == 1) {
                                ilzVar = ilz.TrailClosure;
                            } else if (i2 != 2) {
                                ilzVar = i2 != 3 ? ilz.Info : ilz.Danger;
                            } else {
                                ilzVar = ilz.Caution;
                            }
                            int i3 = fmz.b[ilzVar.ordinal()];
                            if (i3 == 1) {
                                bpyVar = new bpy(R.string.alert_badge_closed_trail);
                            } else if (i3 == 2) {
                                bpyVar = new bpy(R.string.alert_caution);
                            } else if (i3 == 3) {
                                bpyVar = new bpy(R.string.alert_danger);
                            } else if (i3 == 4) {
                                bpyVar = new bpy(R.string.alert_information);
                            } else {
                                k530.a();
                            }
                            glz elzVar = (size != 1 || (fyVar = gyVar2.b) == fy.Info || fyVar == fy.Closure || list7.size() != 1) ? new elz(size) : new flz(dpy.f(((jy) list7.get(0)).b));
                            hlz hlzVar = new hlz(ilzVar, bpyVar, elzVar);
                            b6xVar.getClass();
                            e6x e6xVar4 = b6xVar.c;
                            do {
                                value2 = e6xVar4.getValue();
                                ((jlz) b6xVar.U4()).getClass();
                            } while (!e6xVar4.k(value2, jlz.c(imzVar.U4(), hlzVar, false, new vy(isg.c0(arrayList4)), 2)));
                        }
                        return Unit.a;
                    }
                    x70 x70Var2 = (x70) it.next();
                    if (Intrinsics.f(x70Var2, u70Var)) {
                        Collection collection = (List) linkedHashMap.get(x70Var2);
                        if (collection == null) {
                            collection = y9a.b;
                        }
                        Collection collection2 = collection;
                        Iterable iterable = (List) linkedHashMap.get(v70.a);
                        if (iterable == null) {
                            iterable = y9a.b;
                        }
                        objS0 = CollectionsKt.s0(collection2, iterable);
                    } else {
                        objS0 = (List) linkedHashMap.get(x70Var2);
                        if (objS0 == null) {
                            objS0 = y9a.b;
                        }
                    }
                    if (((Collection) objS0).isEmpty()) {
                        objS0 = continuation;
                    }
                    if (objS0 != null) {
                        if (x70Var2 != null) {
                            boolean z2 = x70Var2 instanceof s70;
                            if (z2) {
                                bpyVar2 = new bpy(R.string.alert_closure);
                            } else if (x70Var2 instanceof t70) {
                                bpyVar2 = new bpy(R.string.alert_danger);
                            } else if (x70Var2 instanceof w70) {
                                bpyVar2 = new bpy(R.string.alert_caution);
                            } else if ((x70Var2 instanceof u70) || (x70Var2 instanceof v70)) {
                                bpyVar2 = new bpy(R.string.alert_information);
                            }
                            if (z2) {
                                fyVar2 = fy.Closure;
                            } else if (x70Var2 instanceof t70) {
                                fyVar2 = fy.Danger;
                            } else if (x70Var2 instanceof w70) {
                                fyVar2 = fy.Caution;
                            } else if ((x70Var2 instanceof u70) || (x70Var2 instanceof v70)) {
                                fyVar2 = fy.Info;
                            } else {
                                k530.a();
                            }
                            fy fyVar4 = fyVar2;
                            Iterable<y70> iterable2 = (Iterable) objS0;
                            ArrayList arrayList5 = new ArrayList(jz4.q(10, iterable2));
                            for (y70 y70Var : iterable2) {
                                y70Var.getClass();
                                String str9 = y70Var.j;
                                try {
                                    ect ectVar = gct.c;
                                    ZonedDateTime zonedDateTimeAtZone = Instant.parse(str9).atZone(ZoneId.systemDefault());
                                    String str10 = zonedDateTimeAtZone.format(fgz.a);
                                    list2 = list5;
                                    try {
                                        String str11 = zonedDateTimeAtZone.format(fgz.b);
                                        str11.getClass();
                                        String lowerCase = str11.toLowerCase(Locale.ROOT);
                                        lowerCase.getClass();
                                        fctVar = new Pair(str10, lowerCase);
                                    } catch (Throwable th) {
                                        th = th;
                                        ect ectVar2 = gct.c;
                                        fctVar = new fct(th);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    list2 = list5;
                                }
                                Object pair = new Pair(str9, "");
                                if (fctVar instanceof fct) {
                                    fctVar = pair;
                                }
                                Pair pair2 = (Pair) fctVar;
                                arrayList5.add(new jy(y70Var.d, y70Var.f, (String) pair2.c, (String) pair2.b, y70Var.a));
                                list5 = list2;
                                break;
                            }
                            list = list5;
                            gyVar = new gy(bpyVar2, fyVar4, arrayList5);
                        }
                        k530.a();
                    } else {
                        list = list5;
                        gyVar = continuation;
                    }
                    if (gyVar != null) {
                        arrayList4.add(gyVar);
                    }
                    list5 = list;
                    continuation2 = continuation;
                }
                return continuation;
            default:
                pyi pyiVar = (pyi) obj;
                fvz fvzVar = (fvz) this.receiver;
                y1x y1xVar = fvzVar.l;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                t900 t900Var = (t900) pyiVar.b();
                Iterable iterable3 = t900Var != null ? t900Var.a : null;
                if (iterable3 == null) {
                    iterable3 = y9a.b;
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : iterable3) {
                    if (((s900) obj6).a != r900.InfoPermitRequired) {
                        arrayList6.add(obj6);
                    }
                }
                fvzVar.i = arrayList6;
                fvzVar.j = null;
                fvzVar.C6();
                Iterator it2 = fvzVar.i.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        s900 s900Var = (s900) next;
                        if (s900Var.a != r900.ContentGuide || s900Var.d == null) {
                        }
                    } else {
                        next = null;
                    }
                }
                s900 s900Var2 = (s900) next;
                if (s900Var2 != null && (str = s900Var2.d) != null) {
                    fvzVar.l = ln1.f0(a930.G(fvzVar), null, null, new lhy(fvzVar, str, (Continuation) null), 3);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y61(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
