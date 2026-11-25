package defpackage;

import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.interactions.FeaturesetFeature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lg1 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ og1 i;
    public final /* synthetic */ Map j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg1(og1 og1Var, Map map, byte b) {
        super(2);
        this.h = b;
        this.i = og1Var;
        this.j = map;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0178  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        lrq lrqVar;
        boolean zBooleanValue;
        lrq lrqVar2;
        Function1 function1;
        Function1 function2;
        lrq lrqVar3;
        boolean zBooleanValue2;
        byte b = this.h;
        boolean z = true;
        Map map = this.j;
        og1 og1Var = this.i;
        boolean z2 = false;
        switch (b) {
            case 0:
                FeaturesetFeature featuresetFeature = (FeaturesetFeature) obj;
                featuresetFeature.getClass();
                ((InteractionContext) obj2).getClass();
                String strOptString = featuresetFeature.getProperties().optString(og1Var.f(), "");
                if (Intrinsics.f(strOptString, "") || (lrqVar = (lrq) map.get(strOptString)) == null) {
                    return Boolean.FALSE;
                }
                ArrayList<orq> arrayList = og1Var.s;
                if (arrayList == null || !arrayList.isEmpty()) {
                    for (orq orqVar : arrayList) {
                        switch (orqVar.a) {
                            case 0:
                                Function1 function3 = (Function1) ((nqw) ((rrq) orqVar.b).f).getValue();
                                if (function3 != null) {
                                    zBooleanValue = ((Boolean) function3.invoke(lrqVar)).booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                break;
                            default:
                                Function1 function4 = (Function1) ((nqw) ((yrq) orqVar.b).d).getValue();
                                if (function4 != null) {
                                    zBooleanValue = ((Boolean) function4.invoke(lrqVar)).booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                break;
                        }
                        if (zBooleanValue) {
                            z2 = true;
                        }
                    }
                }
                LinkedHashMap linkedHashMap = og1Var.h;
                ArrayList arrayList2 = og1Var.u;
                LinkedHashMap linkedHashMap2 = og1Var.g;
                String str = lrqVar.a;
                if (linkedHashMap2.containsKey(str)) {
                    lrqVar.e = !lrqVar.e;
                    linkedHashMap2.put(str, lrqVar);
                    Iterator it = arrayList2.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            rbc.f();
                            return null;
                        }
                        if (lrqVar.e) {
                            throw null;
                        }
                        throw null;
                    }
                } else if (linkedHashMap.containsKey(str)) {
                    lrqVar.e = !lrqVar.e;
                    linkedHashMap.put(str, lrqVar);
                    Iterator it2 = arrayList2.iterator();
                    if (it2.hasNext()) {
                        if (it2.next() != null) {
                            rbc.f();
                            return null;
                        }
                        if (lrqVar.e) {
                            throw null;
                        }
                        throw null;
                    }
                } else {
                    MapboxLogger.logW("AnnotationManagerImpl", "Can't select annotation: " + lrqVar + ", the annotation isn't an active annotation.");
                }
                return Boolean.valueOf(z2);
            case 1:
                FeaturesetFeature featuresetFeature2 = (FeaturesetFeature) obj;
                featuresetFeature2.getClass();
                ((InteractionContext) obj2).getClass();
                String strOptString2 = featuresetFeature2.getProperties().optString(og1Var.f(), "");
                if (Intrinsics.f(strOptString2, "") || (lrqVar2 = (lrq) map.get(strOptString2)) == null) {
                    return Boolean.FALSE;
                }
                if (lrqVar2.d) {
                    for (prq prqVar : og1Var.r) {
                        switch (prqVar.a) {
                            case 0:
                                lrq lrqVar4 = lrqVar2 instanceof lrq ? lrqVar2 : null;
                                if (lrqVar4 != null && (function2 = (Function1) ((nqw) ((rrq) prqVar.b).h).getValue()) != null) {
                                    function2.invoke(lrqVar4);
                                }
                                break;
                            default:
                                lrq lrqVar5 = lrqVar2 instanceof lrq ? lrqVar2 : null;
                                if (lrqVar5 != null && (function1 = (Function1) ((nqw) ((yrq) prqVar.b).f).getValue()) != null) {
                                    function1.invoke(lrqVar5);
                                }
                                break;
                        }
                    }
                    og1Var.f = lrqVar2;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                FeaturesetFeature featuresetFeature3 = (FeaturesetFeature) obj;
                featuresetFeature3.getClass();
                ((InteractionContext) obj2).getClass();
                String strOptString3 = featuresetFeature3.getProperties().optString(og1Var.f(), "");
                if (Intrinsics.f(strOptString3, "") || (lrqVar3 = (lrq) map.get(strOptString3)) == null) {
                    return Boolean.FALSE;
                }
                ArrayList<qrq> arrayList3 = og1Var.t;
                if (arrayList3 == null || !arrayList3.isEmpty()) {
                    for (qrq qrqVar : arrayList3) {
                        switch (qrqVar.a) {
                            case 0:
                                Function1 function5 = (Function1) ((nqw) ((rrq) qrqVar.b).g).getValue();
                                if (function5 != null) {
                                    zBooleanValue2 = ((Boolean) function5.invoke(lrqVar3)).booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                break;
                            default:
                                Function1 function6 = (Function1) ((nqw) ((yrq) qrqVar.b).e).getValue();
                                if (function6 != null) {
                                    zBooleanValue2 = ((Boolean) function6.invoke(lrqVar3)).booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                break;
                        }
                        if (zBooleanValue2) {
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
