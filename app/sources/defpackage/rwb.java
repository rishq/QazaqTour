package defpackage;

import com.qazaqtour.model.filter.Filter;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rwb implements h4j {
    public final Gson a;

    public rwb(Gson gson) {
        gson.getClass();
        this.a = gson;
    }

    public static String a(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            return d6e.B(str, " • ", str2);
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    public static veb c(ppx ppxVar, String str, String str2, dpb dpbVar, Integer num) {
        k8j k8jVar;
        Long l = ppxVar.a;
        String str3 = ppxVar.b;
        cke ckeVar = ppxVar.e;
        cke ckeVar2 = ppxVar.d;
        if (ckeVar2 != null) {
            k8jVar = new k8j(ckeVar2.a, ckeVar2.b, ckeVar != null ? Double.valueOf(ckeVar.a) : null, ckeVar != null ? Double.valueOf(ckeVar.b) : null, ppxVar.f, ppxVar.g, ppxVar.h);
        } else {
            k8jVar = null;
        }
        Double d = ppxVar.c;
        return new veb(l, str, str3, k8jVar, d != null ? d.doubleValue() : 0.0d, str2, null, null, dpbVar, null, null, null, null, num, 64352);
    }

    public static fpb d(npx npxVar) {
        if (npxVar != null) {
            if (npxVar instanceof mpx) {
                mpx mpxVar = (mpx) npxVar;
                String str = mpxVar.a;
                return new yob.c(mpxVar.h, mpxVar.b, str, mpxVar.c, mpxVar.d, mpxVar.e, mpxVar.f, mpxVar.g);
            }
            if (npxVar instanceof lpx) {
                lpx lpxVar = (lpx) npxVar;
                String str2 = lpxVar.a;
                return new yob.a(lpxVar.h, lpxVar.b, str2, lpxVar.c, lpxVar.d, lpxVar.e, lpxVar.f, lpxVar.g);
            }
        }
        k530.a();
        return null;
    }

    public final ArrayList b(qwb qwbVar) {
        Iterator it;
        int i;
        yob yobVar;
        Object next;
        wu9 wu9Var;
        List list = qwbVar.a;
        int i2 = 10;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            pwb pwbVar = (pwb) it2.next();
            if (pwbVar != null) {
                if (pwbVar instanceof owb) {
                    owb owbVar = (owb) pwbVar;
                    String str = owbVar.a;
                    String str2 = owbVar.b;
                    dpb dpbVar = dpb.TRAIL;
                    String str3 = owbVar.c;
                    String strA = a(owbVar.d, owbVar.e);
                    Double d = owbVar.f;
                    double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
                    String str4 = owbVar.e;
                    Double d2 = owbVar.g;
                    g600 g600Var = owbVar.h;
                    String label = g600Var != null ? g600Var.toLabel() : null;
                    Integer num = owbVar.i;
                    n3l n3lVar = d != null ? new n3l(d.doubleValue()) : null;
                    Double d3 = owbVar.j;
                    if (d3 != null) {
                        int iDoubleValue = (int) d3.doubleValue();
                        vu9 vu9Var = wu9.c;
                        wu9Var = new wu9(bb20.G0(iDoubleValue, cv9.MINUTES));
                    } else {
                        wu9Var = null;
                    }
                    it = it2;
                    yobVar = new yob(str2, dpbVar, str, null, c(owbVar.k, owbVar.b, str, dpbVar, null), str3, null, null, strA, null, null, null, null, null, null, null, null, false, dDoubleValue, null, null, new epb(str4, d2, label, num, n3lVar, wu9Var), null, null, null, 129498568);
                    i = i2;
                } else if (pwbVar instanceof kwb) {
                    kwb kwbVar = (kwb) pwbVar;
                    String str5 = kwbVar.a;
                    String str6 = kwbVar.b;
                    dpb dpbVar2 = dpb.PARK;
                    String str7 = kwbVar.c;
                    String str8 = kwbVar.d;
                    String str9 = str8 == null ? "" : str8;
                    String strA2 = a(kwbVar.e, kwbVar.f);
                    xob xobVar = Intrinsics.f(kwbVar.g, "N") ? xob.NATIONAL_PARK : xob.UNKNOWN;
                    List<opx> list2 = kwbVar.i;
                    ArrayList arrayList2 = new ArrayList(jz4.q(i2, list2));
                    for (opx opxVar : list2) {
                        arrayList2.add(new yob.b(opxVar.g, opxVar.b, opxVar.a, opxVar.c, opxVar.d, opxVar.e, opxVar.f, opxVar.h));
                        it2 = it2;
                    }
                    it = it2;
                    List list3 = kwbVar.j;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(d((npx) it3.next()));
                    }
                    yobVar = new yob(str6, dpbVar2, str5, null, c(kwbVar.k, kwbVar.b, str5, dpb.PARK, kwbVar.h), str7, null, null, strA2, null, arrayList2, str9, xobVar, null, null, null, null, false, 0.0d, null, null, null, arrayList3, null, null, 125814216);
                    i = 10;
                } else {
                    it = it2;
                    if (pwbVar instanceof lwb) {
                        lwb lwbVar = (lwb) pwbVar;
                        ppx ppxVar = lwbVar.j;
                        String str10 = lwbVar.a;
                        String str11 = lwbVar.b;
                        dpb dpbVar3 = dpb.PLACE;
                        String str12 = lwbVar.c;
                        String str13 = lwbVar.d;
                        String str14 = str13 == null ? "" : str13;
                        String strA3 = a(lwbVar.e, lwbVar.f);
                        List list4 = lwbVar.i;
                        i = 10;
                        ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
                        Iterator it4 = list4.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(d((npx) it4.next()));
                        }
                        veb vebVarC = c(ppxVar, lwbVar.b, str10, dpb.PLACE, null);
                        zob zobVar = apb.Companion;
                        String str15 = lwbVar.g;
                        if (str15 == null) {
                            str15 = lwbVar.h;
                        }
                        zobVar.getClass();
                        Iterator<E> it5 = apb.getEntries().iterator();
                        do {
                            if (!it5.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it5.next();
                        } while (!Intrinsics.f(((apb) next).getAlgoliaType(), str15));
                        yobVar = new yob(str11, dpbVar3, str10, null, veb.a(vebVarC, null, (apb) next, ppxVar.g, ppxVar.h, 116735), str12, null, null, strA3, null, null, str14, null, null, null, null, null, false, 0.0d, null, null, null, arrayList4, null, null, 125824456);
                    } else {
                        i = 10;
                        if (pwbVar instanceof mwb) {
                            mwb mwbVar = (mwb) pwbVar;
                            String str16 = mwbVar.a;
                            String str17 = mwbVar.b;
                            dpb dpbVar4 = dpb.POI;
                            String str18 = mwbVar.c;
                            String strA4 = a(mwbVar.d, mwbVar.e);
                            bpb bpbVar = cpb.Companion;
                            String str19 = mwbVar.f;
                            bpbVar.getClass();
                            yobVar = new yob(str17, dpbVar4, str16, null, c(mwbVar.g, mwbVar.b, str16, dpbVar4, null), str18, null, bpb.a(str19), strA4, null, null, null, null, null, null, null, null, false, 0.0d, null, null, null, null, null, null, 134216904);
                        } else {
                            if (pwbVar instanceof hwb) {
                                hwb hwbVar = (hwb) pwbVar;
                                String str20 = hwbVar.b;
                                dpb dpbVar5 = dpb.GUIDE;
                                String str21 = hwbVar.a;
                                yobVar = new yob(str20, dpbVar5, str21, null, null, str20, null, null, null, new yob.b(hwbVar.f, hwbVar.c, str21, hwbVar.d, str20, null, hwbVar.e, hwbVar.g), null, null, null, null, null, null, null, false, 0.0d, null, null, null, null, null, null, 134216664);
                            } else if (pwbVar instanceof gwb) {
                                gwb gwbVar = (gwb) pwbVar;
                                String str22 = gwbVar.b;
                                dpb dpbVar6 = dpb.FILTER;
                                String str23 = gwbVar.a;
                                String str24 = gwbVar.c;
                                String str25 = gwbVar.d;
                                yobVar = new yob(str22, dpbVar6, str23, null, null, str24, str25 != null ? (Filter) this.a.fromJson(str25, Filter.class) : null, null, null, null, null, null, null, null, null, null, null, false, 0.0d, null, null, null, null, null, null, 134217624);
                            } else if (pwbVar instanceof jwb) {
                                jwb jwbVar = (jwb) pwbVar;
                                String str26 = jwbVar.b;
                                dpb dpbVar7 = dpb.PAGE;
                                String str27 = jwbVar.a;
                                String str28 = jwbVar.c;
                                bpb bpbVar2 = cpb.Companion;
                                String str29 = jwbVar.d;
                                bpbVar2.getClass();
                                yobVar = new yob(str26, dpbVar7, str27, null, null, str28, null, bpb.a(str29), null, null, null, null, null, null, null, null, null, false, 0.0d, null, null, null, null, null, null, 134217432);
                            } else if (pwbVar instanceof nwb) {
                                nwb nwbVar = (nwb) pwbVar;
                                String str30 = nwbVar.b;
                                dpb dpbVar8 = dpb.SPONSORED_LIST;
                                String str31 = nwbVar.a;
                                yobVar = new yob(str30, dpbVar8, str31, null, null, str30, null, null, null, null, null, null, null, null, null, null, null, false, 0.0d, null, null, null, null, new yob.c(nwbVar.f, nwbVar.c, str31, nwbVar.d, str30, nwbVar.e, nwbVar.g, nwbVar.h), null, 117440472);
                            } else if (pwbVar instanceof fwb) {
                                fwb fwbVar = (fwb) pwbVar;
                                String str32 = fwbVar.b;
                                dpb dpbVar9 = dpb.EXPLORE_COLLECTION;
                                String str33 = fwbVar.a;
                                yobVar = new yob(str32, dpbVar9, str33, null, null, str32, null, null, null, null, null, null, null, null, null, null, null, false, 0.0d, null, null, null, null, null, new yob.a(fwbVar.f, fwbVar.c, str33, fwbVar.d, str32, fwbVar.e, fwbVar.g, fwbVar.h), 100663256);
                            } else if (pwbVar instanceof iwb) {
                                iwb iwbVar = (iwb) pwbVar;
                                String str34 = iwbVar.b;
                                yobVar = new yob(str34, dpb.NLS_QUERY, iwbVar.a, null, null, str34, null, null, null, null, null, null, null, null, null, null, null, false, 0.0d, null, null, null, null, null, null, 134217688);
                            }
                            arrayList.add(yobVar);
                            i2 = i;
                            it2 = it;
                        }
                    }
                }
                arrayList.add(yobVar);
                i2 = i;
                it2 = it;
            }
            k530.a();
            return null;
        }
        return arrayList;
    }
}
