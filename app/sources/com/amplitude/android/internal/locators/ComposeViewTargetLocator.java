package com.amplitude.android.internal.locators;

import android.view.View;
import androidx.compose.ui.node.Owner;
import defpackage.a41;
import defpackage.bc20;
import defpackage.bvh;
import defpackage.en20;
import defpackage.fn20;
import defpackage.gn20;
import defpackage.hw;
import defpackage.ij5;
import defpackage.iog;
import defpackage.myh;
import defpackage.o7l;
import defpackage.smg;
import defpackage.szr;
import defpackage.t7l;
import defpackage.v2y;
import defpackage.zgj;
import defpackage.zis;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/amplitude/android/internal/locators/ComposeViewTargetLocator;", "Lgn20;", "android"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ComposeViewTargetLocator implements gn20 {
    public final zgj a;
    public final v2y b = myh.b(new hw(this, 17));

    public ComposeViewTargetLocator(zgj zgjVar) {
        this.a = zgjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [guh] */
    /* JADX WARN: Type inference failed for: r0v24, types: [smg] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r26v0, types: [android.view.View, java.lang.Object] */
    @Override // defpackage.gn20
    public final fn20 a(View view, Pair pair, en20 en20Var) {
        zis zisVarK;
        view.getClass();
        en20Var.getClass();
        zis zisVar = null;
        Owner owner = view instanceof Owner ? (Owner) view : null;
        if (owner == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(((a41) owner).getRoot());
        String str = null;
        String strB0 = null;
        String str2 = null;
        String str3 = null;
        boolean z = false;
        while (!arrayDeque.isEmpty()) {
            bvh bvhVar = (bvh) arrayDeque.poll();
            if (bvhVar != null) {
                if (bvhVar.J()) {
                    ij5 ij5Var = (ij5) this.b.getValue();
                    ij5Var.getClass();
                    try {
                        List listU = bvhVar.u();
                        Object objFirstOrNull = CollectionsKt.firstOrNull(listU);
                        t7l t7lVar = (t7l) objFirstOrNull;
                        if (t7lVar == null || !t7lVar.b.i1().o) {
                            objFirstOrNull = zisVar;
                        }
                        t7l t7lVar2 = (t7l) objFirstOrNull;
                        v2y v2yVarB = myh.b(new hw(listU, (byte) 15));
                        if (t7lVar2 == null) {
                            t7lVar2 = (t7l) v2yVarB.getValue();
                        }
                        ?? r0 = t7lVar2 != null ? t7lVar2.b : zisVar;
                        if (r0 == 0) {
                            r0 = (smg) bvhVar.G.d;
                        }
                        zisVarK = szr.k(r0, true);
                    } catch (Exception unused) {
                        ij5Var.a.warn("Could not fetch position for LayoutNode");
                        zisVarK = zisVar;
                    }
                    if (zisVarK == null ? false : zisVarK.a((((long) Float.floatToRawIntBits(((Number) pair.c).floatValue())) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) pair.b).floatValue())) << 32))) {
                        Iterator it = bvhVar.u().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            o7l o7lVar = ((t7l) it.next()).a;
                            if (o7lVar instanceof iog) {
                                iog iogVar = (iog) o7lVar;
                                String strI = iogVar.i();
                                if (strI != null) {
                                    int iHashCode = strI.hashCode();
                                    if (iHashCode != -1964681502) {
                                        if (iHashCode == -1422466648) {
                                            if (strI.equals("testTag")) {
                                                for (bc20 bc20Var : iogVar.g()) {
                                                    if (Intrinsics.f(bc20Var.a, "tag")) {
                                                        Object obj = bc20Var.b;
                                                        if (!(obj instanceof String)) {
                                                            str = null;
                                                            break;
                                                        }
                                                        str = (String) obj;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else if (iHashCode == -932820115 && strI.equals("semantics")) {
                                            for (bc20 bc20Var2 : iogVar.g()) {
                                                if (Intrinsics.f(bc20Var2.a, "properties")) {
                                                    Object obj2 = bc20Var2.b;
                                                    if (obj2 instanceof LinkedHashMap) {
                                                        for (Map.Entry entry : ((LinkedHashMap) obj2).entrySet()) {
                                                            entry.getClass();
                                                            Object key = entry.getKey();
                                                            Object value = entry.getValue();
                                                            if (Intrinsics.f(key, "TestTag")) {
                                                                str = value instanceof String ? (String) value : null;
                                                            } else if (Intrinsics.f(key, "ContentDescription")) {
                                                                List list = value instanceof List ? (List) value : null;
                                                                if (list != null) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    for (Object obj3 : list) {
                                                                        if (obj3 instanceof String) {
                                                                            arrayList.add(obj3);
                                                                        }
                                                                    }
                                                                    strB0 = CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
                                                                } else {
                                                                    strB0 = null;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (strI.equals("clickable")) {
                                        z2 = true;
                                    }
                                }
                                String name = o7lVar.getClass().getName();
                                if (name.equals("androidx.compose.foundation.ClickableElement") || name.equals("androidx.compose.foundation.CombinedClickableElement")) {
                                    z2 = true;
                                }
                            }
                        }
                        if (z2) {
                            if (en20Var == en20.Clickable) {
                                str2 = str;
                                str3 = strB0;
                                z = true;
                            }
                        }
                        z = z;
                    }
                    arrayDeque.addAll(bvhVar.z().h());
                    zisVar = null;
                } else {
                    z = z;
                }
                z = z;
                arrayDeque.addAll(bvhVar.z().h());
                zisVar = null;
            }
        }
        if (z) {
            return new fn20(null, null, null, str2, null, str3, "jetpack_compose", null, false, false);
        }
        return null;
    }
}
