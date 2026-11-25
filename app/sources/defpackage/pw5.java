package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Instant;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.b;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pw5 implements jh9, o7t, er4, yin {
    public pw5(jpi jpiVar, ti00 ti00Var, sfk sfkVar, v1k v1kVar, io6 io6Var, ofy ofyVar) {
        jpiVar.getClass();
        ti00Var.getClass();
        sfkVar.getClass();
        v1kVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
    }

    public static Bundle c(qzi qziVar, String str) {
        qziVar.getClass();
        Pair pair = new Pair("arg:title", str);
        t8h t8hVar = u8h.d;
        t8hVar.getClass();
        return ut3.X(pair, new Pair("arg:config", t8hVar.c(qzi.Companion.serializer(), qziVar)));
    }

    public static w8h e(int i, w8h w8hVar) {
        k9h k9hVarK = w8hVar.get(i);
        w8h w8hVar2 = k9hVarK instanceof w8h ? (w8h) k9hVarK : null;
        if (w8hVar2 != null) {
            if (Intrinsics.f(n(w8hVar2), "interpolate")) {
                return w8hVar2;
            }
            if (Intrinsics.f(n(w8hVar2), "case") && w8hVar2.b.size() >= 4) {
                k9h k9hVarK2 = w8hVar2.get(3);
                if (k9hVarK2 instanceof w8h) {
                    return (w8h) k9hVarK2;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    public static ArrayList f(w8h w8hVar) {
        Pair pair;
        Long lP0;
        if (Intrinsics.f(n(w8hVar), "interpolate") && w8hVar.b.size() >= 3) {
            ArrayList<List> arrayListN = CollectionsKt.N(2, CollectionsKt.Q(3, w8hVar));
            ArrayList arrayList = new ArrayList();
            for (List list : arrayListN) {
                if (list.size() < 2) {
                    pair = null;
                } else {
                    Object obj = list.get(0);
                    hah hahVar = obj instanceof hah ? (hah) obj : null;
                    if (hahVar != null) {
                        cmg cmgVar = l9h.a;
                        Double dF = b.f(hahVar.k());
                        if (dF != null) {
                            Object obj2 = list.get(1);
                            hah hahVar2 = obj2 instanceof hah ? (hah) obj2 : null;
                            if (hahVar2 == null) {
                                pair = null;
                            } else {
                                String strK = hahVar2 instanceof y9h ? null : hahVar2.k();
                                if (strK != null) {
                                    String strY = StringsKt.Y("#", strK);
                                    if (strY.length() != 6) {
                                        strY = null;
                                    }
                                    Long lValueOf = (strY == null || (lP0 = StringsKt.p0(16, strY)) == null) ? null : Long.valueOf(lP0.longValue() | 4278190080L);
                                    if (lValueOf != null) {
                                        pair = new Pair(dF, lValueOf);
                                    } else {
                                        pair = null;
                                    }
                                } else {
                                    pair = null;
                                }
                            }
                        } else {
                            pair = null;
                        }
                    } else {
                        pair = null;
                    }
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            if (arrayList.size() >= 2) {
                return arrayList;
            }
        }
        return null;
    }

    public static gp8 g(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new gp8(httpURLConnection);
    }

    public static String i(double d, int i) {
        return String.format(Locale.getDefault(), d6e.h(i, "%.", "f"), Arrays.copyOf(new Object[]{Float.valueOf((float) d)}, 1));
    }

    public static adg j(leg legVar, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        float fA = legVar.a();
        int iC = legVar.c();
        int iB = legVar.b();
        if (iC <= i && iB <= Integer.MAX_VALUE) {
            return new adg(iC, iB);
        }
        if (iC <= i || iB > Integer.MAX_VALUE) {
            return (iC > i || iB <= Integer.MAX_VALUE) ? new adg((int) (2.1474836E9f * fA), (int) (i / fA)) : new adg((int) (2.1474836E9f * fA), Integer.MAX_VALUE);
        }
        return new adg(i, (int) (i / fA));
    }

    public static z4f k(LocalTime localTime) {
        Object next;
        Iterator<E> it = z4f.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((z4f) next).containsLocalTime(localTime)) {
                return (z4f) next;
            }
        }
        next = null;
        return (z4f) next;
    }

    public static int l(szc szcVar) {
        switch (uzc.a[szcVar.d.ordinal()]) {
            case 1:
            case 6:
                return 19;
            case 2:
            case 3:
                return 18;
            case 4:
                return 10;
            case 5:
                return 20;
            default:
                k530.a();
                return 0;
        }
    }

    public static String n(w8h w8hVar) {
        Object objFirstOrNull = CollectionsKt.firstOrNull(w8hVar);
        hah hahVar = objFirstOrNull instanceof hah ? (hah) objFirstOrNull : null;
        if (hahVar == null) {
            return null;
        }
        cmg cmgVar = l9h.a;
        if (hahVar instanceof y9h) {
            return null;
        }
        return hahVar.k();
    }

    public static String o(Context context, qzi qziVar) {
        context.getClass();
        if (qziVar instanceof hzi) {
            return context.getString(R.string.plan_tab_favorites_title);
        }
        if (qziVar instanceof yyi) {
            return context.getString(R.string.user_recorded);
        }
        if (qziVar instanceof czi) {
            return context.getString(R.string.user_completed);
        }
        if (qziVar instanceof nzi) {
            return context.getString(R.string.user_lists);
        }
        if (qziVar instanceof fzi) {
            return context.getString(R.string.custom_routes_list_item_title);
        }
        if (qziVar instanceof kzi) {
            return "";
        }
        if ((qziVar instanceof gzi) || (qziVar instanceof ozi) || (qziVar instanceof pzi)) {
            return null;
        }
        k530.a();
        return null;
    }

    public static boolean p(String str) {
        return str != null && (c.t(str, "publish", false) || c.t(str, "manage", false) || zhj.f.contains(str));
    }

    public static ContentListFragment q(pw5 pw5Var, qzi qziVar, String str, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        boolean z = (i & 4) == 0;
        pw5Var.getClass();
        qziVar.getClass();
        ContentListFragment contentListFragment = new ContentListFragment();
        ContentListFragment.i1.getClass();
        Bundle bundleC = c(qziVar, str);
        bundleC.putBoolean("arg:emitCommunityFeedScrollEvents", z);
        contentListFragment.setArguments(bundleC);
        return contentListFragment;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    public static String s(k9h k9hVar) {
        String strK;
        w8h w8hVar = k9hVar instanceof w8h ? (w8h) k9hVar : null;
        if (w8hVar != null) {
            List list = w8hVar.b;
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    strK = null;
                    break;
                }
                k9h k9hVar2 = (k9h) it.next();
                hah hahVar = k9hVar2 instanceof hah ? (hah) k9hVar2 : null;
                if (hahVar != null) {
                    cmg cmgVar = l9h.a;
                    strK = hahVar instanceof y9h ? null : hahVar.k();
                    if (strK == null || !c.m(strK, "week", false)) {
                        strK = null;
                    }
                } else {
                    strK = null;
                }
            } while (strK == null);
            if (strK != null) {
                return strK;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String strS = s((k9h) it2.next());
                if (strS != null) {
                    return strS;
                }
            }
        }
        return null;
    }

    public static xi50 t(i34 i34Var, ov9 ov9Var) {
        ugc ugcVarV;
        xi50 xi50Var = new xi50((Object) i34Var, (byte) 15);
        Set set = (Set) ov9Var.d;
        chj.D("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + ov9Var + ", lensFacing = " + i34Var.f());
        List list = (List) ov9Var.f;
        if (set.isEmpty() && list.isEmpty()) {
            return null;
        }
        List list2 = (List) ov9Var.g;
        if (set.isEmpty() && list.isEmpty()) {
            k530.l("Must have at least one required or preferred feature");
            return null;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                iq10 iq10Var = (iq10) it.next();
                uq10.Companion.getClass();
                if (sq10.a(iq10Var) == uq10.UNDEFINED) {
                    ugcVarV = new sgc(iq10Var);
                    break;
                }
            } else {
                Iterator it2 = set.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            tgc tgcVarX = xi50.x((f8f) obj, list2);
                            if (tgcVarX != null) {
                                chj.D("DefaultFeatureGroupResolver", "resolveFeatureGroup: filtered out preferred feature due to " + tgcVarX);
                            } else {
                                tgcVarX = null;
                            }
                            if (tgcVarX == null) {
                                arrayList.add(obj);
                            }
                        }
                        chj.D("DefaultFeatureGroupResolver", "resolveFeatureGroup: filteredPreferredFeatures = " + arrayList);
                        ugcVarV = xi50Var.v(ov9Var, arrayList, 0, y9a.b);
                        break;
                    }
                    tgc tgcVarX2 = xi50.x((f8f) it2.next(), list2);
                    if (tgcVarX2 != null) {
                        ugcVarV = tgcVarX2;
                        break;
                    }
                }
            }
        }
        if (ugcVarV instanceof qgc) {
            xi50 xi50Var2 = ((qgc) ugcVarV).a;
            chj.D("ResolvedFeatureGroup", "resolvedFeatureGroup = " + xi50Var2);
            return xi50Var2;
        }
        if (ugcVarV instanceof rgc) {
            k530.l("Feature group is not supported");
            return null;
        }
        if (ugcVarV instanceof sgc) {
            i1f.h(((sgc) ugcVarV).a, " is not supported");
            return null;
        }
        if (!(ugcVarV instanceof tgc)) {
            k530.a();
            return null;
        }
        tgc tgcVar = (tgc) ugcVarV;
        i1f.j(tgcVar.a, " must be added for ", tgcVar.b);
        return null;
    }

    public static hkb u(List list, i1r i1rVar) {
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof v0o) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!(((x0o) obj2) instanceof v0o)) {
                arrayList2.add(obj2);
            }
        }
        return new hkb(arrayList, arrayList2, i1rVar);
    }

    @Override // defpackage.jh9
    public File b(wgh wghVar) {
        return null;
    }

    @Override // defpackage.yin
    public bjn call() {
        return new fjn(16);
    }

    @Override // defpackage.er4
    public osg d() {
        Instant instantNow = Instant.now();
        instantNow.getClass();
        osg osgVar = osg.d;
        return cm60.B(instantNow.getNano(), instantNow.getEpochSecond());
    }

    public ArrayList h(List list, List list2, double d, double d2, List list3) {
        Object next;
        List<szc> list4 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list4) {
            if (list3.contains(((szc) obj).a)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (szc szcVar : list4) {
            if (!list3.contains(szcVar.a)) {
                Iterator it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!r((szc) next, szcVar, d, d2, true));
                if (((szc) next) == null) {
                    arrayList2.add(szcVar);
                }
            }
        }
        return arrayList2;
    }

    public zhj m() {
        if (zhj.g == null) {
            synchronized (this) {
                zhj.g = new zhj();
                Unit unit = Unit.a;
            }
        }
        zhj zhjVar = zhj.g;
        if (zhjVar != null) {
            return zhjVar;
        }
        Intrinsics.l("instance");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    public boolean r(szc szcVar, szc szcVar2, double d, double d2, boolean z) {
        double d3;
        vie vieVarC;
        vie vieVar;
        double dL;
        vie vieVar2;
        if (z && szcVar.d == szcVar2.d) {
            return false;
        }
        vie vieVar3 = szcVar.b;
        vie vieVarC2 = null;
        if (vieVar3 != null) {
            double d4 = vieVar3.b;
            d3 = d2;
            double dL2 = ((double) l(szcVar)) * fik.b(d4, d4, d3);
            vie vieVar4 = szcVar.b;
            if (vieVar4 != null) {
                vieVarC = vieVar4.c(dL2, d);
            }
            vieVar = szcVar2.b;
            if (vieVar != null) {
                double d5 = vieVar.b;
                dL = ((double) l(szcVar2)) * fik.b(d5, d5, d3);
                vieVar2 = szcVar2.b;
                if (vieVar2 != null) {
                    vieVarC2 = vieVar2.c(dL, d);
                }
            }
            if (vieVarC == null && vieVarC2 != null) {
                return vieVarC.b(vieVarC2) < (fik.b(vieVarC.b, vieVarC2.b, d3) / 1000.0d) * ((double) ((l(szcVar2) + l(szcVar)) + 14));
            }
        }
        d3 = d2;
        vieVarC = null;
        vieVar = szcVar2.b;
        if (vieVar != null) {
            double d6 = vieVar.b;
            dL = ((double) l(szcVar2)) * fik.b(d6, d6, d3);
            vieVar2 = szcVar2.b;
            if (vieVar2 != null) {
                vieVarC2 = vieVar2.c(dL, d);
            }
        }
        return vieVarC == null ? false : false;
    }

    @Override // defpackage.jh9
    public void clear() {
    }

    @Override // defpackage.jh9
    public void a(wgh wghVar, mq50 mq50Var) {
    }
}
