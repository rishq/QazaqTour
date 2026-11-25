package com.qazaqtour.model.filter.conversion;

import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.LocationFilter;
import defpackage.arb;
import defpackage.b0f;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import defpackage.hzg;
import defpackage.jaa;
import defpackage.jxm;
import defpackage.luv;
import defpackage.lxm;
import defpackage.psb;
import defpackage.rob;
import defpackage.sob;
import defpackage.sqb;
import defpackage.uob;
import defpackage.vc5;
import defpackage.veb;
import defpackage.vqb;
import defpackage.wc5;
import defpackage.wqb;
import defpackage.xqb;
import defpackage.yob;
import defpackage.yqb;
import defpackage.zqb;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\u00020\u00172\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u0010\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0000*\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/qazaqtour/model/filter/Filter;", "Lsob;", "viewport", "Lwc5;", "systemList", "Llxm;", "networkConstraintTier", "Lpsb;", "sort", "", "Lvqb;", "recordTypesToReturn", "Lzqb;", "resultsToInclude", "Lgct;", "Larb;", "toExploreSearchRequest", "(Lcom/qazaqtour/model/filter/Filter;Lsob;Lwc5;Llxm;Lpsb;Ljava/util/Set;Ljava/util/Set;)Ljava/lang/Object;", "Lsqb;", "location", "Lyqb;", "getRecordTypeLimits", "(Lsqb;Llxm;)Lyqb;", "Lyob;", "(Lyob;Ljava/util/Set;Ljava/util/Set;)Ljava/lang/Object;", "Lveb;", "toFilter", "(Lveb;)Lcom/qazaqtour/model/filter/Filter;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class FilterToExploreSearchRequestConversionsKt {
    private static final yqb getRecordTypeLimits(sqb sqbVar, lxm lxmVar) {
        if (lxmVar.a()) {
            return wqb.d;
        }
        Set set = arb.o;
        return new xqb((b0f.A(sqbVar) || b0f.z(sqbVar)) ? 30 : null, 20, 20);
    }

    public static final Object toExploreSearchRequest(Filter filter, sob sobVar, wc5 wc5Var, lxm lxmVar, psb psbVar, Set<? extends vqb> set, Set<? extends zqb> set2) {
        filter.getClass();
        sobVar.getClass();
        wc5Var.getClass();
        lxmVar.getClass();
        psbVar.getClass();
        set.getClass();
        set2.getClass();
        try {
            ect ectVar = gct.c;
            Object exploreSearchRequestLocation = FilterToExploreLocationKt.toExploreSearchRequestLocation(filter);
            hzg.W(exploreSearchRequestLocation);
            sqb sqbVar = (sqb) exploreSearchRequestLocation;
            if (!sqbVar.f() || !sqbVar.d()) {
                sobVar = rob.b;
            }
            Object exploreSearchRequestFilters = FilterToExploreFiltersKt.toExploreSearchRequestFilters(filter, sobVar, wc5Var);
            hzg.W(exploreSearchRequestFilters);
            uob uobVar = (uob) exploreSearchRequestFilters;
            boolean expandSearch = filter.getExpandSearch();
            yqb recordTypeLimits = getRecordTypeLimits(sqbVar, lxmVar);
            String nlsQuery = filter.getNlsQuery();
            if (!filter.isNls()) {
                nlsQuery = null;
            }
            return new arb(psbVar, sqbVar, uobVar, null, set, null, set2, recordTypeLimits, expandSearch, nlsQuery, Boolean.valueOf(filter.isNls()), 8480);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object toExploreSearchRequest$default(Filter filter, sob sobVar, wc5 wc5Var, lxm lxmVar, psb psbVar, Set set, Set set2, int i, Object obj) {
        if ((i & 8) != 0) {
            psbVar = psb.BestMatch;
        }
        psb psbVar2 = psbVar;
        if ((i & 16) != 0) {
            set = luv.b(vqb.Trail);
        }
        Set set3 = set;
        if ((i & 32) != 0) {
            set2 = jaa.b;
        }
        return toExploreSearchRequest(filter, sobVar, wc5Var, lxmVar, psbVar2, set3, set2);
    }

    private static final Filter toFilter(veb vebVar) {
        return new Filter(null, null, false, new LocationFilter(null, null, vebVar, null, null, false, 51, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 16777207, null);
    }

    public static Object toExploreSearchRequest$default(yob yobVar, Set set, Set set2, int i, Object obj) {
        if ((i & 1) != 0) {
            set = luv.b(vqb.Trail);
        }
        if ((i & 2) != 0) {
            set2 = jaa.b;
        }
        return toExploreSearchRequest(yobVar, set, set2);
    }

    public static final Object toExploreSearchRequest(yob yobVar, Set<? extends vqb> set, Set<? extends zqb> set2) {
        Filter filter;
        yobVar.getClass();
        set.getClass();
        set2.getClass();
        veb vebVar = yobVar.e;
        if (vebVar != null && (filter = toFilter(vebVar)) != null) {
            return toExploreSearchRequest$default(filter, rob.b, vc5.a, jxm.c, null, set, set2, 8, null);
        }
        ect ectVar = gct.c;
        return new fct(new Error("No exploreLocation found."));
    }
}
