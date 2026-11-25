package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.FilterKt;
import com.qazaqtour.model.filter.conversion.FilterToExploreSearchRequestConversionsKt;
import com.appsflyer.AdRevenueScheme;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iu {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public iu(b79 b79Var, dkl dklVar, eh8 eh8Var, p410 p410Var, of20 of20Var, mb3 mb3Var, p79 p79Var, d310 d310Var, List list) {
        dklVar.getClass();
        eh8Var.getClass();
        mb3Var.getClass();
        list.getClass();
        this.a = b79Var;
        this.b = dklVar;
        this.c = eh8Var;
        this.d = p410Var;
        this.e = of20Var;
        this.f = mb3Var;
        this.g = p79Var;
        this.h = new d310(this, d310Var, list, "Deserializer for \"" + eh8Var.getName() + '\"', p79Var != null ? p79Var.j() : "[container not found]");
        this.i = new cuk(this);
    }

    public static rie l(kqb kqbVar) {
        pqb pqbVar = kqbVar.b;
        double d = pqbVar.a;
        double d2 = pqbVar.b;
        vie vieVar = new vie(d, d2, (n3l) null);
        pqb pqbVar2 = kqbVar.d;
        double d3 = pqbVar2.a;
        double d4 = pqbVar2.b;
        vie vieVar2 = new vie(d3, d4, (n3l) null);
        pqb pqbVar3 = kqbVar.c;
        vie vieVar3 = pqbVar3 != null ? new vie(pqbVar3.a, pqbVar3.b, (n3l) null) : new vie(d, d4, (n3l) null);
        pqb pqbVar4 = kqbVar.e;
        return new rie(vieVar3, vieVar, vieVar2, pqbVar4 != null ? new vie(pqbVar4.a, pqbVar4.b, (n3l) null) : new vie(d3, d2, (n3l) null));
    }

    public static arb m(arb arbVar, vie vieVar) {
        return vieVar == null ? arbVar : arb.a(arbVar, null, null, null, new pqb(vieVar.b, vieVar.c), 8191);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object a(boolean z, boolean z2, Filter filter, eqb eqbVar, vie vieVar, rie rieVar, yk6 yk6Var) {
        uqc uqcVar;
        osb osbVar;
        rie rieVar2;
        Filter filter2;
        vie vieVar2;
        boolean z3;
        rie rieVar3;
        rie rieVar4;
        boolean zW0;
        if (yk6Var instanceof uqc) {
            uqcVar = (uqc) yk6Var;
            int i = uqcVar.q;
            if ((i & Level.ALL_INT) != 0) {
                uqcVar.q = i - Level.ALL_INT;
            } else {
                uqcVar = new uqc(this, yk6Var);
            }
        } else {
            uqcVar = new uqc(this, yk6Var);
        }
        Object obj = uqcVar.o;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uqcVar.q;
        boolean z4 = true;
        faa daaVar = null;
        if (i2 == 0) {
            hzg.W(obj);
            osbVar = eqbVar.a;
            tfj.i(((ofy) this.c).a(), "FetchExploreSearchesUseCase", d6e.h(osbVar.a().size(), "Ran Explore API search, ", " trails returned"), null, 12);
            msb msbVar = osbVar.b;
            ksb ksbVar = msbVar instanceof ksb ? (ksb) msbVar : null;
            if (ksbVar != null) {
                rieVar2 = new rie(ksbVar.a, ksbVar.b, ksbVar.d, ksbVar.c);
            } else {
                rieVar2 = null;
            }
            rie rieVar5 = z ? rieVar2 : null;
            List list = osbVar.i;
            filter2 = filter;
            uqcVar.i = filter2;
            vieVar2 = vieVar;
            uqcVar.j = vieVar2;
            uqcVar.k = rieVar;
            uqcVar.l = osbVar;
            uqcVar.m = rieVar2;
            uqcVar.n = rieVar5;
            z3 = z2;
            uqcVar.h = z3;
            uqcVar.q = 1;
            if (f(list) == vo6Var) {
                return vo6Var;
            }
            rieVar3 = rieVar5;
            rieVar4 = rieVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z5 = uqcVar.h;
            rieVar3 = uqcVar.n;
            rieVar2 = uqcVar.m;
            osbVar = uqcVar.l;
            rieVar4 = uqcVar.k;
            vie vieVar3 = uqcVar.j;
            Filter filter3 = uqcVar.i;
            hzg.W(obj);
            z3 = z5;
            vieVar2 = vieVar3;
            filter2 = filter3;
        }
        rie rieVar6 = rieVar2;
        List list2 = osbVar.i;
        nsb nsbVar = osbVar.h;
        wrb wrbVar = osbVar.e;
        ArrayList arrayListO0 = CollectionsKt.O0(list2);
        if (wrbVar != null) {
            arrayListO0.add(wrbVar);
        }
        boolean z6 = osbVar.f && !FilterKt.isDistanceAwayApplied(filter2);
        tpb tpbVar = rieVar3 != null ? new tpb(rieVar3, !z3) : null;
        if (rieVar4 == null) {
            rieVar4 = rieVar6;
        }
        boolean z7 = (rieVar4 == null || vieVar2 == null || rieVar4.b(vieVar2)) ? false : true;
        String str = osbVar.c;
        String str2 = str == null ? null : str;
        vrb vrbVar = osbVar.d;
        jsb jsbVar = vrbVar != null ? vrbVar : wrbVar;
        String str3 = osbVar.a;
        wpb wpbVar = osbVar.k;
        boolean z8 = osbVar.g;
        w2v w2vVar = osbVar.j;
        List list3 = osbVar.i;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            do {
                if (!it.hasNext()) {
                    z4 = false;
                    break;
                }
                jsb jsbVar2 = (jsb) it.next();
                int iA = hza.A(jsbVar2);
                if (iA == 0) {
                    zW0 = true;
                } else if (iA == 1) {
                    zW0 = d0f.w0((vrb) jsbVar2);
                } else {
                    if (iA != 2) {
                        k530.a();
                        return null;
                    }
                    zW0 = false;
                }
            } while (!zW0);
        } else {
            z4 = false;
            break;
        }
        Integer num = nsbVar.b;
        if ((num != null && num.intValue() == 0) || !z4) {
            int iAppliedFilterCount = FilterKt.appliedFilterCount(filter2);
            if (iAppliedFilterCount > 0) {
                daaVar = new daa(iAppliedFilterCount);
            } else {
                daaVar = z6 ? eaa.a : caa.a;
            }
        }
        return new upb(tpbVar, rieVar6, arrayListO0, str3, str2, jsbVar, wpbVar, z6, nsbVar, w2vVar, z8, daaVar, z7);
    }

    public iu b(eh8 eh8Var, List list, dkl dklVar, p410 p410Var, of20 of20Var, mb3 mb3Var) {
        list.getClass();
        dklVar.getClass();
        mb3Var.getClass();
        b79 b79Var = (b79) this.a;
        int i = mb3Var.b;
        if ((i != 1 || mb3Var.c < 4) && i <= 1) {
            of20Var = (of20) this.e;
        }
        return new iu(b79Var, dklVar, eh8Var, p410Var, of20Var, mb3Var, (p79) this.g, (d310) this.h, list);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:76:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0176  */
    /* JADX WARN: Code duplicated, block: B:82:0x017f  */
    public Object d(sob sobVar, Filter filter, psb psbVar, wc5 wc5Var, boolean z, vie vieVar, yk6 yk6Var) {
        vqc vqcVar;
        arb arbVarA;
        Filter filter2;
        boolean z2;
        arb arbVar;
        Filter filter3;
        boolean z3;
        sqb sqbVar;
        int iZ;
        if (yk6Var instanceof vqc) {
            vqcVar = (vqc) yk6Var;
            int i = vqcVar.m;
            if ((i & Level.ALL_INT) != 0) {
                vqcVar.m = i - Level.ALL_INT;
            } else {
                vqcVar = new vqc(this, yk6Var);
            }
        } else {
            vqcVar = new vqc(this, yk6Var);
        }
        Object obj = vqcVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vqcVar.m;
        rie rieVarL = null;
        if (i2 != 0) {
            if (i2 == 1) {
                z2 = vqcVar.j;
                arb arbVar2 = vqcVar.i;
                Filter filter4 = vqcVar.h;
                hzg.W(obj);
                arbVarA = arbVar2;
                filter2 = filter4;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z3 = vqcVar.j;
                arbVar = vqcVar.i;
                filter3 = vqcVar.h;
                hzg.W(obj);
            }
            fqb fqbVar = (fqb) obj;
            boolean z4 = !arbVar.b.f() || z3 || filter3.getExpandSearch();
            sqbVar = arbVar.b;
            iZ = hza.z(sqbVar);
            if (iZ != 0) {
                rieVarL = l((kqb) sqbVar);
            } else if (iZ == 1) {
                rieVarL = l(((jqb) sqbVar).c);
            }
            return new tqc(z4, fqbVar, rieVarL);
        }
        hzg.W(obj);
        Object exploreSearchRequest$default = FilterToExploreSearchRequestConversionsKt.toExploreSearchRequest$default(filter, sobVar, wc5Var, ((ene) this.g).a(), psbVar, null, null, 48, null);
        Throwable thB = gct.b(exploreSearchRequest$default);
        if (thB != null) {
            tfj.k(((ofy) this.c).a(), "FetchExploreSearchesUseCase", "Problem converting search request to API model", thB, null, null, 24);
            return new tqc(false, null, null);
        }
        arb arbVarM = m((arb) exploreSearchRequest$default, vieVar);
        arbVarM.getClass();
        sqb sqbVar2 = arbVarM.b;
        oqb oqbVar = sqbVar2 instanceof oqb ? (oqb) sqbVar2 : null;
        nqb nqbVar = oqbVar != null ? oqbVar.c : null;
        nqb nqbVar2 = nqb.Area;
        boolean z5 = nqbVar == nqbVar2;
        Set set = arb.o;
        boolean zA = b0f.A(sqbVar2);
        Set setD = muv.d(zqb.SearchResults, zqb.BoundingBox, zqb.Summary);
        zqb zqbVar = zqb.PlaceGeometry;
        if (z5) {
            setD.add(zqbVar);
        }
        zqb zqbVar2 = zqb.Place;
        if (z5) {
            setD.add(zqbVar2);
        } else {
            jqb jqbVar = sqbVar2 instanceof jqb ? (jqb) sqbVar2 : null;
            if ((jqbVar != null ? jqbVar.b.c : null) == nqbVar2 || zA || b0f.z(sqbVar2)) {
                setD.add(zqbVar2);
            } else {
                Set set2 = arb.o;
                oqb oqbVar2 = sqbVar2 instanceof oqb ? (oqb) sqbVar2 : null;
                if (CollectionsKt.O(oqbVar2 != null ? oqbVar2.c : null, set2)) {
                    setD.add(zqbVar2);
                }
            }
        }
        zqb zqbVar3 = zqb.SearchConfig;
        if (arbVarM.l != null) {
            setD.add(zqbVar3);
        }
        Set setA0 = w52.a0(new vqb[]{vqb.Area, vqb.Poi, vqb.Trail});
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (zA || b0f.z(sqbVar2)) {
            oz4.x(linkedHashSet, uqb.getEntries().toArray(new uqb[0]));
        }
        arbVarA = arb.a(arbVarM, setA0, linkedHashSet, setD, null, 16271);
        filter2 = filter;
        vqcVar.h = filter2;
        vqcVar.i = arbVarA;
        z2 = z;
        vqcVar.j = z2;
        vqcVar.m = 1;
        ((v7b) this.e).f(new vz(arbVarA, (byte) 8));
        if (Unit.a != vo6Var) {
        }
        return vo6Var;
        dfo dfoVar = (dfo) this.f;
        vqcVar.h = filter2;
        vqcVar.i = arbVarA;
        vqcVar.j = z2;
        vqcVar.m = 2;
        Object objA = dfoVar.a(arbVarA, vqcVar);
        if (objA != vo6Var) {
            arbVar = arbVarA;
            filter3 = filter2;
            obj = objA;
            z3 = z2;
            fqb fqbVar2 = (fqb) obj;
            if (arbVar.b.f()) {
            }
            sqbVar = arbVar.b;
            iZ = hza.z(sqbVar);
            if (iZ != 0) {
                rieVarL = l((kqb) sqbVar);
            } else if (iZ == 1) {
                rieVarL = l(((jqb) sqbVar).c);
            }
            return new tqc(z4, fqbVar2, rieVarL);
        }
        return vo6Var;
    }

    public void e(final qv2 qv2Var, int i) {
        byte[] bArr;
        long j;
        Iterable iterable;
        vq2 vq2Var;
        String str;
        qb4 qb4VarB;
        String str2;
        Integer numValueOf;
        String str3;
        Iterator it;
        Iterable iterable2;
        iu iuVar;
        final iu iuVar2 = this;
        final qv2 qv2Var2 = qv2Var;
        byte[] bArr2 = qv2Var2.b;
        tfu tfuVar = (tfu) iuVar2.f;
        rq00 rq00VarA = ((m2l) iuVar2.b).a(qv2Var2.a);
        if (fy2.OK == null) {
            k530.j("Null status");
            return;
        }
        long jMax = 0;
        while (((Boolean) tfuVar.g(new q2y(iuVar2) { // from class: ci10
            public final /* synthetic */ iu c;

            {
                this.c = iuVar2;
            }

            @Override // defpackage.q2y
            public final Object a() {
                Boolean bool;
                byte b = b;
                qv2 qv2Var3 = qv2Var2;
                iu iuVar3 = this.c;
                switch (b) {
                    case 0:
                        tfu tfuVar2 = (tfu) iuVar3.c;
                        SQLiteDatabase sQLiteDatabaseA = tfuVar2.a();
                        sQLiteDatabaseA.beginTransaction();
                        try {
                            Long lB = tfu.b(sQLiteDatabaseA, qv2Var3);
                            if (lB == null) {
                                bool = Boolean.FALSE;
                            } else {
                                Cursor cursorRawQuery = tfuVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                                try {
                                    Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                    cursorRawQuery.close();
                                    bool = boolValueOf;
                                } catch (Throwable th) {
                                    cursorRawQuery.close();
                                    throw th;
                                }
                            }
                            sQLiteDatabaseA.setTransactionSuccessful();
                            sQLiteDatabaseA.endTransaction();
                            return bool;
                        } catch (Throwable th2) {
                            sQLiteDatabaseA.endTransaction();
                            throw th2;
                        }
                    default:
                        tfu tfuVar3 = (tfu) iuVar3.c;
                        tfuVar3.getClass();
                        return (Iterable) tfuVar3.c(new tg5(tfuVar3, qv2Var3, (byte) 8));
                }
            }
        })).booleanValue()) {
            final byte b = 1;
            Iterable iterable3 = (Iterable) tfuVar.g(new q2y(iuVar2) { // from class: ci10
                public final /* synthetic */ iu c;

                {
                    this.c = iuVar2;
                }

                @Override // defpackage.q2y
                public final Object a() {
                    Boolean bool;
                    byte b2 = b;
                    qv2 qv2Var3 = qv2Var2;
                    iu iuVar3 = this.c;
                    switch (b2) {
                        case 0:
                            tfu tfuVar2 = (tfu) iuVar3.c;
                            SQLiteDatabase sQLiteDatabaseA = tfuVar2.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lB = tfu.b(sQLiteDatabaseA, qv2Var3);
                                if (lB == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = tfuVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseA.endTransaction();
                                throw th2;
                            }
                        default:
                            tfu tfuVar3 = (tfu) iuVar3.c;
                            tfuVar3.getClass();
                            return (Iterable) tfuVar3.c(new tg5(tfuVar3, qv2Var3, (byte) 8));
                    }
                }
            });
            if (!iterable3.iterator().hasNext()) {
                return;
            }
            if (rq00VarA == null) {
                ut3.j0("Uploader", "Unknown backend for %s, deleting event batch for it...", qv2Var2);
                vq2Var = new vq2(fy2.FATAL_ERROR, -1L);
                bArr = bArr2;
                j = jMax;
                iterable = iterable3;
            } else {
                ArrayList<ys2> arrayList = new ArrayList();
                Iterator it2 = iterable3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((iu2) it2.next()).c);
                }
                String str4 = "proto";
                if (bArr2 != null) {
                    tfu tfuVar2 = (tfu) iuVar2.i;
                    Objects.requireNonNull(tfuVar2);
                    hq4 hq4Var = (hq4) tfuVar.g(new o6s(tfuVar2, (byte) 14));
                    xs2 xs2Var = new xs2();
                    xs2Var.i = new HashMap();
                    xs2Var.g = Long.valueOf(((qyx) iuVar2.g).a());
                    xs2Var.h = Long.valueOf(((qyx) iuVar2.h).a());
                    xs2Var.b = "GDT_CLIENT_METRICS";
                    zaa zaaVar = new zaa("proto");
                    hq4Var.getClass();
                    k930 k930Var = hnr.a;
                    k930Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        k930Var.i(hq4Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    xs2Var.f = new paa(zaaVar, byteArrayOutputStream.toByteArray());
                    arrayList.add(((rb4) rq00VarA).a(xs2Var.b()));
                }
                rb4 rb4Var = (rb4) rq00VarA;
                HashMap map = new HashMap();
                for (ys2 ys2Var : arrayList) {
                    String str5 = ys2Var.a;
                    if (map.containsKey(str5)) {
                        ((List) map.get(str5)).add(ys2Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(ys2Var);
                        map.put(str5, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = map.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    ys2 ys2Var2 = (ys2) ((List) entry.getValue()).get(0);
                    dtr dtrVar = dtr.DEFAULT;
                    long jA = rb4Var.f.a();
                    long jA2 = rb4Var.e.a();
                    cr2 cr2Var = new cr2(fq4.ANDROID_FIREBASE, new sq2(Integer.valueOf(ys2Var2.b("sdk-version")), ys2Var2.a("model"), ys2Var2.a("hardware"), ys2Var2.a("device"), ys2Var2.a("product"), ys2Var2.a("os-uild"), ys2Var2.a("manufacturer"), ys2Var2.a("fingerprint"), ys2Var2.a("locale"), ys2Var2.a(AdRevenueScheme.COUNTRY), ys2Var2.a("mcc_mnc"), ys2Var2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (ys2 ys2Var3 : (List) entry.getValue()) {
                        byte[] bArr3 = bArr2;
                        paa paaVar = ys2Var3.c;
                        zaa zaaVar2 = paaVar.a;
                        byte[] bArr4 = paaVar.b;
                        long j2 = jMax;
                        if (zaaVar2.equals(new zaa(str4))) {
                            iuVar = new iu();
                            iuVar.e = bArr4;
                        } else {
                            if (zaaVar2.equals(new zaa("json"))) {
                                String str6 = new String(bArr4, Charset.forName("UTF-8"));
                                iu iuVar3 = new iu();
                                iuVar3.f = str6;
                                iuVar = iuVar3;
                            } else {
                                str3 = str4;
                                it = it3;
                                iterable2 = iterable3;
                                if (Log.isLoggable("TRuntime.CctTransportBackend", 5)) {
                                    Log.w("TRuntime.CctTransportBackend", "Received event of unsupported encoding " + zaaVar2 + ". Skipping...");
                                }
                            }
                            bArr2 = bArr3;
                            jMax = j2;
                            iterable3 = iterable2;
                            it3 = it;
                            str4 = str3;
                        }
                        byte[] bArr5 = ys2Var3.j;
                        byte[] bArr6 = ys2Var3.i;
                        Integer num = ys2Var3.g;
                        it = it3;
                        iterable2 = iterable3;
                        iuVar.a = Long.valueOf(ys2Var3.d);
                        iuVar.d = Long.valueOf(ys2Var3.e);
                        String str7 = (String) ys2Var3.f.get("tz-offset");
                        iuVar.g = Long.valueOf(str7 == null ? 0L : Long.valueOf(str7).longValue());
                        str3 = str4;
                        iuVar.h = new eu2(cxm.forNumber(ys2Var3.b("net-type")), bxm.forNumber(ys2Var3.b("mobile-subtype")));
                        Integer num2 = ys2Var3.b;
                        if (num2 != null) {
                            iuVar.b = num2;
                        }
                        if (num != null) {
                            zk60 zk60VarA = vf5.a();
                            ox50 ox50VarA = z6c.a();
                            kx50 kx50VarA = y6c.a();
                            kx50VarA.q(num);
                            ox50VarA.m(kx50VarA.a());
                            zk60VarA.B(ox50VarA.a());
                            zk60VarA.C(uf5.EVENT_OVERRIDE);
                            iuVar.c = zk60VarA.c();
                        }
                        if (bArr6 != null || bArr5 != null) {
                            i550 i550VarA = w4b.a();
                            if (bArr6 != null) {
                                i550VarA.A(bArr6);
                            }
                            if (bArr5 != null) {
                                i550VarA.B(bArr5);
                            }
                            iuVar.i = i550VarA.d();
                        }
                        String strConcat = ((Long) iuVar.a) == null ? " eventTimeMs" : "";
                        if (((Long) iuVar.d) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) iuVar.g) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            k530.f("Missing required properties:".concat(strConcat));
                            return;
                        }
                        arrayList4.add(new xt2(((Long) iuVar.a).longValue(), (Integer) iuVar.b, (dr2) iuVar.c, ((Long) iuVar.d).longValue(), (byte[]) iuVar.e, (String) iuVar.f, ((Long) iuVar.g).longValue(), (eu2) iuVar.h, (at2) iuVar.i));
                        bArr2 = bArr3;
                        jMax = j2;
                        iterable3 = iterable2;
                        it3 = it;
                        str4 = str3;
                    }
                    arrayList3.add(new zt2(jA, jA2, cr2Var, numValueOf, str2, arrayList4, dtrVar));
                }
                bArr = bArr2;
                j = jMax;
                iterable = iterable3;
                wq2 wq2Var = new wq2(arrayList3);
                URL urlB = rb4Var.d;
                if (bArr != null) {
                    try {
                        hs3 hs3VarA = hs3.a(bArr);
                        str = hs3VarA.b;
                        if (str == null) {
                            str = null;
                        }
                        String str8 = hs3VarA.a;
                        if (str8 != null) {
                            urlB = rb4.b(str8);
                        }
                    } catch (IllegalArgumentException unused3) {
                        vq2Var = new vq2(fy2.FATAL_ERROR, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    rt60 rt60Var = new rt60(urlB, wq2Var, str);
                    e42 e42Var = new e42(rb4Var, (byte) 1);
                    int i2 = 5;
                    do {
                        qb4VarB = e42Var.b(rt60Var);
                        URL url = qb4VarB.b;
                        if (url != null) {
                            ut3.j0("CctTransportBackend", "Following redirect to: %s", url);
                            rt60Var = new rt60(url, (wq2) rt60Var.c, (String) rt60Var.d);
                        } else {
                            rt60Var = null;
                        }
                        if (rt60Var == null) {
                            break;
                        } else {
                            i2--;
                        }
                    } while (i2 >= 1);
                    int i3 = qb4VarB.a;
                    if (i3 == 200) {
                        vq2Var = new vq2(fy2.OK, qb4VarB.c);
                    } else if (i3 >= 500 || i3 == 404) {
                        vq2Var = new vq2(fy2.TRANSIENT_ERROR, -1L);
                    } else {
                        vq2Var = i3 == 400 ? new vq2(fy2.INVALID_PAYLOAD, -1L) : new vq2(fy2.FATAL_ERROR, -1L);
                    }
                } catch (IOException e) {
                    ut3.n0("CctTransportBackend", "Could not make request to the backend", e);
                    vq2Var = new vq2(fy2.TRANSIENT_ERROR, -1L);
                }
            }
            fy2 fy2Var = fy2.TRANSIENT_ERROR;
            fy2 fy2Var2 = vq2Var.a;
            if (fy2Var2 == fy2Var) {
                final long j3 = j;
                final Iterable iterable4 = iterable;
                tfuVar.g(new q2y() { // from class: di10
                    @Override // defpackage.q2y
                    public final Object a() {
                        iu iuVar4 = this.b;
                        tfu tfuVar3 = (tfu) iuVar4.c;
                        tfuVar3.getClass();
                        Iterable iterable5 = iterable4;
                        if (iterable5.iterator().hasNext()) {
                            String strConcat2 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(tfu.h(iterable5));
                            SQLiteDatabase sQLiteDatabaseA = tfuVar3.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                sQLiteDatabaseA.compileStatement(strConcat2).execute();
                                Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        tfuVar3.f(cursorRawQuery.getInt(0), fdj.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                cursorRawQuery.close();
                                sQLiteDatabaseA.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                            } catch (Throwable th2) {
                                sQLiteDatabaseA.endTransaction();
                                throw th2;
                            }
                        }
                        tfuVar3.c(new n63(((qyx) iuVar4.g).a() + j3, (Object) qv2Var, (byte) 3));
                        return null;
                    }
                });
                ((rt60) this.d).D(qv2Var, i + 1, true);
                return;
            }
            iuVar2 = this;
            qv2Var2 = qv2Var;
            jMax = j;
            Iterable iterable5 = iterable;
            tfuVar.g(new tg5(iuVar2, iterable5, (byte) 10));
            if (fy2Var2 == fy2.OK) {
                jMax = Math.max(jMax, vq2Var.b);
                if (bArr != null) {
                    tfuVar.g(new o6s(iuVar2, (byte) 15));
                }
            } else if (fy2Var2 == fy2.INVALID_PAYLOAD) {
                HashMap map2 = new HashMap();
                Iterator it4 = iterable5.iterator();
                while (it4.hasNext()) {
                    String str9 = ((iu2) it4.next()).c.a;
                    if (map2.containsKey(str9)) {
                        map2.put(str9, Integer.valueOf(((Integer) map2.get(str9)).intValue() + 1));
                    } else {
                        map2.put(str9, 1);
                    }
                }
                tfuVar.g(new tg5(iuVar2, map2, (byte) 11));
            }
            bArr2 = bArr;
        }
        tfuVar.g(new zq5(iuVar2, qv2Var2, jMax));
    }

    public Unit f(List list) {
        int size = list.size();
        List list2 = list;
        int i = 0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if ((((jsb) it.next()) instanceof wrb) && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        ((v7b) this.e).e(size, i);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        if (r1 == r3) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(defpackage.qob r19, com.qazaqtour.model.filter.Filter r20, defpackage.wc5 r21, defpackage.yk6 r22) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu.g(qob, com.qazaqtour.model.filter.Filter, wc5, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x0122  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0151  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:52:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x016c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0184  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x011c, code lost:
    
        if (r1 == r9) goto L41;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x012a, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(defpackage.sob r17, com.qazaqtour.model.filter.Filter r18, defpackage.psb r19, boolean r20, defpackage.wc5 r21, defpackage.yk6 r22) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu.h(sob, com.qazaqtour.model.filter.Filter, psb, boolean, wc5, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(arb arbVar, yk6 yk6Var) {
        zqc zqcVar;
        if (yk6Var instanceof zqc) {
            zqcVar = (zqc) yk6Var;
            int i = zqcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                zqcVar.j = i - Level.ALL_INT;
            } else {
                zqcVar = new zqc(this, yk6Var);
            }
        } else {
            zqcVar = new zqc(this, yk6Var);
        }
        Object objJ = zqcVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zqcVar.j;
        if (i2 == 0) {
            hzg.W(objJ);
            rt60 rt60Var = (rt60) this.a;
            zqcVar.j = 1;
            objJ = rt60Var.j(arbVar, zqcVar);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objJ);
        }
        bqb bqbVar = (bqb) objJ;
        int iY = hza.y(bqbVar);
        if (iY == 0) {
            return new Integer(((aqb) bqbVar).a());
        }
        if (iY != 1 && iY != 2) {
            k530.a();
        }
        return null;
    }

    public void j(SaveToListItem saveToListItem, List list) {
        saveToListItem.getClass();
        list.getClass();
        View view = (View) ((w8r) this.d).invoke();
        if (view != null) {
            Context context = view.getContext();
            context.getClass();
            Resources resources = view.getResources();
            resources.getClass();
            SpannableStringBuilder spannableStringBuilderI = pjf.I(context, resources, list);
            String string = view.getContext().getString(R.string.list_action_edit);
            string.getClass();
            int i = eow.u;
            eow eowVarY = s2j.Y(view);
            eowVarY.o(string);
            eowVarY.q(spannableStringBuilderI);
            eowVarY.n(new eu(this, saveToListItem, (byte) 0));
            eowVarY.p(new eu(list, this));
            mk1 mk1Var = (mk1) this.e;
            BottomNavigationView bottomNavigationView = null;
            v23 v23Var = mk1Var instanceof v23 ? (v23) mk1Var : null;
            if (v23Var != null) {
                BottomNavigationView bottomNavigationViewM = v23Var.M();
                if (bottomNavigationViewM.getVisibility() == 0) {
                    bottomNavigationView = bottomNavigationViewM;
                }
            }
            eowVarY.j(bottomNavigationView);
            l73 l73VarF = eowVarY.f();
            l73VarF.getClass();
            l73VarF.setPadding(l73VarF.getPaddingLeft(), l73VarF.getPaddingTop(), l73VarF.getPaddingRight(), eowVarY.f().getPaddingBottom());
            if (saveToListItem.getC() == x120.Trail) {
                this.h = saveToListItem;
                eowVarY.a((hu) this.i);
            }
            eowVarY.k();
        }
    }

    public void k(SaveToListItem saveToListItem, List list) {
        list.getClass();
        View view = (View) ((w8r) this.d).invoke();
        if (view != null) {
            Context context = view.getContext();
            context.getClass();
            Resources resources = view.getResources();
            resources.getClass();
            SpannableStringBuilder spannableStringBuilderH = pjf.H(context, resources, list);
            String string = view.getContext().getString(R.string.list_action_undo);
            string.getClass();
            int i = eow.u;
            eow eowVarY = s2j.Y(view);
            eowVarY.o(string);
            eowVarY.q(spannableStringBuilderH);
            eowVarY.n(new du(this, list, saveToListItem, (byte) 0));
            mk1 mk1Var = (mk1) this.e;
            BottomNavigationView bottomNavigationView = null;
            v23 v23Var = mk1Var instanceof v23 ? (v23) mk1Var : null;
            if (v23Var != null) {
                BottomNavigationView bottomNavigationViewM = v23Var.M();
                if (bottomNavigationViewM.getVisibility() == 0) {
                    bottomNavigationView = bottomNavigationViewM;
                }
            }
            eowVarY.j(bottomNavigationView);
            l73 l73VarF = eowVarY.f();
            l73VarF.getClass();
            l73VarF.setPadding(l73VarF.getPaddingLeft(), l73VarF.getPaddingTop(), l73VarF.getPaddingRight(), eowVarY.f().getPaddingBottom());
            eowVarY.k();
        }
    }
}
