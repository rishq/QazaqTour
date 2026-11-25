package com.qazaqtour.model.filter.conversion;

import com.qazaqtour.model.filter.Filter;
import defpackage.eji;
import defpackage.fsb;
import defpackage.h220;
import defpackage.k530;
import defpackage.nuv;
import defpackage.oz4;
import defpackage.r020;
import defpackage.uc5;
import defpackage.vei;
import defpackage.vnb;
import defpackage.wnb;
import defpackage.xnb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Luc5;", "systemList", "", "Lcom/qazaqtour/model/filter/Filter$TrailSavedAndCompleted;", "filterTypes", "Lxnb;", "createSavedAndCompletedTrailsFilter", "(Luc5;Ljava/util/List;)Lxnb;", "filterType", "", "Lfsb;", "trailIdSet", "(Luc5;Lcom/qazaqtour/model/filter/Filter$TrailSavedAndCompleted;)Ljava/util/Set;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class CreateSavedAndCompletedTrailsFilterKt {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Filter.TrailSavedAndCompleted.values().length];
            try {
                iArr[Filter.TrailSavedAndCompleted.Saved.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Filter.TrailSavedAndCompleted.Completed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Filter.TrailSavedAndCompleted.NotSaved.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Filter.TrailSavedAndCompleted.NotCompleted.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final xnb createSavedAndCompletedTrailsFilter(uc5 uc5Var, List<? extends Filter.TrailSavedAndCompleted> list) {
        uc5Var.getClass();
        list.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        boolean zContains = list.contains(Filter.TrailSavedAndCompleted.Completed);
        boolean zContains2 = list.contains(Filter.TrailSavedAndCompleted.NotCompleted);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                LinkedHashSet linkedHashSetY = CollectionsKt.Y(linkedHashSet, linkedHashSet2);
                linkedHashSet.removeAll(linkedHashSetY);
                linkedHashSet2.removeAll(linkedHashSetY);
                boolean z = zContains && !zContains2;
                vei veiVarB = a.b();
                if (!linkedHashSet.isEmpty() || z) {
                    veiVarB.add(new wnb(linkedHashSet, vnb.Include));
                }
                if (!linkedHashSet2.isEmpty()) {
                    veiVarB.add(new wnb(linkedHashSet2, vnb.Exclude));
                }
                return new xnb(a.a(veiVarB));
            }
            Filter.TrailSavedAndCompleted trailSavedAndCompleted = (Filter.TrailSavedAndCompleted) it.next();
            int i = WhenMappings.$EnumSwitchMapping$0[trailSavedAndCompleted.ordinal()];
            if (i == 1 || i == 2) {
                oz4.w(linkedHashSet, trailIdSet(uc5Var, trailSavedAndCompleted));
            } else {
                if (i != 3 && i != 4) {
                    k530.a();
                    return null;
                }
                oz4.w(linkedHashSet2, trailIdSet(uc5Var, trailSavedAndCompleted));
            }
        }
    }

    public static final Set<fsb> trailIdSet(uc5 uc5Var, Filter.TrailSavedAndCompleted trailSavedAndCompleted) {
        uc5Var.getClass();
        List list = uc5Var.a;
        h220 h220Var = uc5Var.d;
        h220 h220Var2 = uc5Var.c;
        trailSavedAndCompleted.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[trailSavedAndCompleted.ordinal()];
        if (i == 1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((eji) obj).getType() == r020.b.Trail) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Long itemRemoteId = ((eji) it.next()).getItemRemoteId();
                fsb fsbVar = itemRemoteId != null ? new fsb(itemRemoteId.longValue()) : null;
                if (fsbVar != null) {
                    arrayList2.add(fsbVar);
                }
            }
            return CollectionsKt.Q0(arrayList2);
        }
        if (i == 2) {
            return nuv.f(FilterToExploreFiltersKt.mapNotNullRemoteIdSet(h220Var2.b), FilterToExploreFiltersKt.mapNotNullRemoteIdSet(h220Var.b));
        }
        if (i != 3) {
            if (i == 4) {
                return nuv.h(FilterToExploreFiltersKt.mapNotNullRemoteIdSet(h220Var2.b), FilterToExploreFiltersKt.mapNotNullRemoteIdSet(h220Var.b));
            }
            k530.a();
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (((eji) obj2).getType() == r020.b.Trail) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Long itemRemoteId2 = ((eji) it2.next()).getItemRemoteId();
            fsb fsbVar2 = itemRemoteId2 != null ? new fsb(itemRemoteId2.longValue()) : null;
            if (fsbVar2 != null) {
                arrayList4.add(fsbVar2);
            }
        }
        return CollectionsKt.Q0(arrayList4);
    }
}
