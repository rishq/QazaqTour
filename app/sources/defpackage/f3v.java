package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.StartActivity;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f3v implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f3v(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:181:0x0513  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        v3v v3vVar;
        Object x3vVar;
        g600 g600VarA;
        Object fctVar;
        xob xobVar;
        apb apbVar;
        apb apbVar2;
        Object o3vVar;
        byte b = 6;
        byte b2 = 2;
        switch (this.b) {
            case 0:
                h3v h3vVar = (h3v) this.c;
                List list = (List) obj;
                list.getClass();
                tfj.i(h3vVar.b, "SearchHistoryWorker", d6e.h(list.size(), "Processing ", " recent search items"), luv.b(pfj.a), 4);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (hashSet.add(((b3v) obj2).getAlgoliaId())) {
                        arrayList.add(obj2);
                    }
                }
                List<b3v> listF0 = CollectionsKt.F0(8, arrayList);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listF0));
                for (b3v b3vVar : listF0) {
                    String strJ = coj.H(b3vVar.getName()).J();
                    Long lP0 = StringsKt.p0(10, StringsKt.i0(CoreConstants.DASH_CHAR, b3vVar.getAlgoliaId(), ""));
                    switch (g3v.a[b3vVar.getType().ordinal()]) {
                        case 1:
                            strJ.getClass();
                            String name = b3vVar.getName();
                            String subtext = b3vVar.getSubtext();
                            String algoliaId = b3vVar.getAlgoliaId();
                            epb reviewItem = b3vVar.getReviewItem();
                            if (reviewItem != null) {
                                String strA = reviewItem.a();
                                Double dB = reviewItem.b();
                                String strC = reviewItem.c();
                                if (strC != null) {
                                    g600.Companion.getClass();
                                    g600VarA = a600.a(strC);
                                } else {
                                    g600VarA = null;
                                }
                                v3vVar = new v3v(strA, dB, g600VarA, reviewItem.f(), reviewItem.d(), reviewItem.e());
                            } else {
                                v3vVar = null;
                            }
                            x3vVar = new x3v(strJ, name, algoliaId, subtext, lP0, v3vVar);
                            break;
                        case 2:
                            strJ.getClass();
                            String name2 = b3vVar.getName();
                            String subtext2 = b3vVar.getSubtext();
                            String algoliaId2 = b3vVar.getAlgoliaId();
                            String areaType = b3vVar.getAreaType();
                            if (areaType != null) {
                                try {
                                    ect ectVar = gct.c;
                                    fctVar = xob.valueOf(areaType);
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                if (fctVar instanceof fct) {
                                    fctVar = null;
                                }
                                xobVar = (xob) fctVar;
                                if (xobVar == null) {
                                    xobVar = xob.UNKNOWN;
                                }
                            } else {
                                xobVar = xob.UNKNOWN;
                            }
                            xob xobVar2 = xobVar;
                            List<yob.b> relatedGuides = b3vVar.getRelatedGuides();
                            if (relatedGuides == null) {
                                relatedGuides = y9a.b;
                            }
                            x3vVar = new s3v(strJ, name2, algoliaId2, subtext2, lP0, xobVar2, relatedGuides);
                            break;
                        case 3:
                            strJ.getClass();
                            String name3 = b3vVar.getName();
                            String subtext3 = b3vVar.getSubtext();
                            String algoliaId3 = b3vVar.getAlgoliaId();
                            String stateName = b3vVar.getStateName();
                            String countryName = b3vVar.getCountryName();
                            zob zobVar = apb.Companion;
                            String algoliaId4 = b3vVar.getAlgoliaId();
                            zobVar.getClass();
                            String strM0 = algoliaId4 != null ? StringsKt.m0(CoreConstants.DASH_CHAR, algoliaId4, algoliaId4) : null;
                            if (strM0 != null) {
                                switch (strM0) {
                                    case "city":
                                    case "cityo":
                                        apbVar2 = apb.CITY;
                                        apbVar = apbVar2;
                                        break;
                                    case "state":
                                        apbVar2 = apb.STATE;
                                        apbVar = apbVar2;
                                        break;
                                    case "country":
                                        apbVar2 = apb.COUNTRY;
                                        apbVar = apbVar2;
                                        break;
                                    default:
                                        apbVar = null;
                                        break;
                                }
                            } else {
                                apbVar = null;
                            }
                            x3vVar = new t3v(strJ, name3, algoliaId3, subtext3, lP0, stateName, countryName, apbVar);
                            break;
                        case 4:
                            strJ.getClass();
                            x3vVar = new u3v(strJ, b3vVar.getName(), b3vVar.getAlgoliaId(), b3vVar.getSubtext(), lP0, b3vVar.getSubType());
                            break;
                        case 5:
                            strJ.getClass();
                            o3vVar = new o3v(strJ, b3vVar.getName(), b3vVar.getAlgoliaId(), b3vVar.getFilterAttribute());
                            continue;
                            arrayList2.add(o3vVar);
                            break;
                        case 6:
                            strJ.getClass();
                            String name4 = b3vVar.getName();
                            String algoliaId5 = b3vVar.getAlgoliaId();
                            yob.b guideSearchInfo = b3vVar.getGuideSearchInfo();
                            List<yob.b> relatedGuides2 = b3vVar.getRelatedGuides();
                            if (relatedGuides2 == null) {
                                relatedGuides2 = y9a.b;
                            }
                            x3vVar = new p3v(strJ, name4, algoliaId5, guideSearchInfo, relatedGuides2);
                            break;
                        case 7:
                            strJ.getClass();
                            o3vVar = new w3v(strJ, b3vVar.getName(), b3vVar.getAlgoliaId(), b3vVar.getSponsoredListInfo());
                            continue;
                            arrayList2.add(o3vVar);
                            break;
                        case 8:
                            strJ.getClass();
                            o3vVar = new n3v(strJ, b3vVar.getName(), b3vVar.getAlgoliaId(), b3vVar.getExploreCollectionInfo());
                            continue;
                            arrayList2.add(o3vVar);
                            break;
                        case 9:
                            strJ.getClass();
                            o3vVar = new r3v(strJ, b3vVar.getName(), b3vVar.getAlgoliaId(), b3vVar.getSubType());
                            continue;
                            arrayList2.add(o3vVar);
                            break;
                        case 10:
                            strJ.getClass();
                            o3vVar = new q3v(strJ, b3vVar.getName(), b3vVar.getAlgoliaId());
                            continue;
                            arrayList2.add(o3vVar);
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    o3vVar = x3vVar;
                    arrayList2.add(o3vVar);
                }
                return arrayList2;
            case 1:
                g9q g9qVar = (g9q) this.c;
                wak wakVar = (wak) obj;
                wakVar.getClass();
                if (!(wakVar instanceof rak ? Intrinsics.f(((rak) wakVar).a, g9qVar.b) : false) && (wakVar instanceof nak)) {
                    g9qVar.k();
                }
                return Unit.a;
            case 2:
                hqw hqwVar = (hqw) this.c;
                guh guhVar = (guh) obj;
                guhVar.getClass();
                hqwVar.h((int) (guhVar.g() >> 32));
                return Unit.a;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.c;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                cn1.H(arrayList3, new x4u(idqVar, b));
                return Unit.a;
            case 4:
                Function0 function0 = (Function0) this.c;
                obj.getClass();
                return function0.invoke();
            case 5:
                rwv rwvVar = (rwv) this.c;
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.x(rwvVar);
                rdtVar.f(true);
                return Unit.a;
            case 6:
                vqw vqwVar = (vqw) this.c;
                synchronized (vqwVar.g) {
                    uqw uqwVar = vqwVar.i;
                    uqwVar.getClass();
                    Object obj3 = uqwVar.b;
                    obj3.getClass();
                    int i = uqwVar.d;
                    ugl uglVar = uqwVar.c;
                    if (uglVar == null) {
                        uglVar = new ugl();
                        uqwVar.c = uglVar;
                        uqwVar.f.l(obj3, uglVar);
                        Unit unit = Unit.a;
                    }
                    uqwVar.b(obj, i, obj3, uglVar);
                }
                return Unit.a;
            case 7:
                StartActivity startActivity = (StartActivity) this.c;
                Boolean bool = (Boolean) obj;
                int i2 = StartActivity.K1;
                bool.getClass();
                y.e("StartActivity", "needsUpdate:" + bool);
                ofy ofyVarJ = startActivity.J();
                dvp dvpVar = new dvp("localization_needed", bool);
                qq1 qq1Var = qq1.AppStart;
                ofyVarJ.m(dvpVar, qq1Var);
                if (bool.booleanValue()) {
                    al5 al5Var = startActivity.i;
                    if (al5Var == null) {
                        al5Var = new al5();
                        startActivity.i = al5Var;
                    }
                    rew rewVar = new rew(new pq5(startActivity, (byte) 7), (byte) 1);
                    q0b q0bVar = startActivity.q;
                    if (q0bVar == null) {
                        Intrinsics.l("workerScheduler");
                        throw null;
                    }
                    gfw gfwVarL = rewVar.l(q0bVar);
                    q0b q0bVar2 = startActivity.q;
                    if (q0bVar2 == null) {
                        Intrinsics.l("workerScheduler");
                        throw null;
                    }
                    al5Var.a(ln1.B0(new bfw(gfwVarL.g(q0bVar2), new bis(new o0x(b), (byte) 26), (byte) 0).g(tvu.e), "StartActivity", null, new m79(1, startActivity, StartActivity.class, "handleCanUpdateLocale", "handleCanUpdateLocale(Z)V", 0, (byte) 6), 2));
                } else {
                    startActivity.J().c(qq1Var);
                    ln1.f0(vbh.B(startActivity.getLifecycle()), null, null, new z2x(startActivity, null), 3);
                }
                return Unit.a;
            case 8:
                sxx sxxVar = (sxx) this.c;
                float fFloatValue = ((Float) obj).floatValue();
                fqw fqwVar = sxxVar.g;
                float fG = fqwVar.g() + fFloatValue;
                float fC = ixr.c(fG, sxxVar.k, sxxVar.l);
                float f = fG - fC;
                g8t g8tVar = (g8t) ((nqw) sxxVar.o).getValue();
                float fSin = 0.0f;
                if (g8tVar != null) {
                    float f2 = f < 0.0f ? g8tVar.b : g8tVar.c;
                    if (f2 != 0.0f) {
                        float f3 = g8tVar.a;
                        float f4 = f / f3;
                        if (f4 < -1.0f) {
                            f4 = -1.0f;
                        }
                        if (f4 > 1.0f) {
                            f4 = 1.0f;
                        }
                        fSin = ((float) Math.sin((f4 * 3.1415927f) / 2.0f)) * (f3 / f2);
                    }
                }
                sxxVar.e.h(fC + fSin);
                sxxVar.f.h(f);
                fqwVar.h(fG);
                return Unit.a;
            case 9:
                hvp hvpVar = (hvp) this.c;
                q0e q0eVar = (q0e) obj;
                q0eVar.getClass();
                hvpVar.b("");
                return new de5(new rw7(q0eVar, "TileDBDump", (byte) 0), b2).k(tvu.d);
            case 10:
                return new tp00((pp00) this.c, (byte) 1);
            default:
                py10 py10Var = (py10) this.c;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM userlists WHERE isMarkedForDeletion = 1 OR isMarkedForSync = 1");
                try {
                    int iT = iyi.t(ufuVarI1, "_id");
                    int iT2 = iyi.t(ufuVarI1, "remote_id");
                    int iT3 = iyi.t(ufuVarI1, "created_at");
                    int iT4 = iyi.t(ufuVarI1, "updated_at");
                    int iT5 = iyi.t(ufuVarI1, "user_id");
                    int iT6 = iyi.t(ufuVarI1, "name");
                    int iT7 = iyi.t(ufuVarI1, "description");
                    int iT8 = iyi.t(ufuVarI1, LinkHeader.Parameters.Type);
                    int iT9 = iyi.t(ufuVarI1, "needs_reorder");
                    int iT10 = iyi.t(ufuVarI1, "sort_order");
                    int iT11 = iyi.t(ufuVarI1, "privacy_level");
                    int iT12 = iyi.t(ufuVarI1, "isCollaborative");
                    int iT13 = iyi.t(ufuVarI1, "isMarkedForSync");
                    int iT14 = iyi.t(ufuVarI1, "isMarkedForDeletion");
                    int iT15 = iyi.t(ufuVarI1, "ownerId");
                    ArrayList arrayList4 = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j = ufuVarI1.getLong(iT);
                        long j2 = ufuVarI1.getLong(iT2);
                        String strQ0 = ufuVarI1.isNull(iT3) ? null : ufuVarI1.Q0(iT3);
                        String strQ1 = ufuVarI1.isNull(iT4) ? null : ufuVarI1.Q0(iT4);
                        long j3 = ufuVarI1.getLong(iT5);
                        String strQ2 = ufuVarI1.Q0(iT6);
                        String strQ3 = ufuVarI1.isNull(iT7) ? null : ufuVarI1.Q0(iT7);
                        String strQ4 = ufuVarI1.Q0(iT8);
                        int i3 = iT;
                        s7x s7xVar = py10Var.c;
                        s320 s320VarF = s7x.f(strQ4);
                        int i4 = iT2;
                        int i5 = iT14;
                        int i6 = iT3;
                        int i7 = iT15;
                        arrayList4.add(new m020(j, j2, strQ0, strQ1, j3, strQ2, strQ3, s320VarF, ((int) ufuVarI1.getLong(iT9)) != 0, ufuVarI1.isNull(iT10) ? null : Integer.valueOf((int) ufuVarI1.getLong(iT10)), l7r.b(ufuVarI1.Q0(iT11)), ((int) ufuVarI1.getLong(iT12)) != 0, ((int) ufuVarI1.getLong(iT13)) != 0, ((int) ufuVarI1.getLong(i5)) != 0, ufuVarI1.getLong(i7)));
                        iT3 = i6;
                        iT14 = i5;
                        iT15 = i7;
                        iT2 = i4;
                        iT = i3;
                        break;
                    }
                    return arrayList4;
                } finally {
                    ufuVarI1.close();
                }
        }
    }
}
