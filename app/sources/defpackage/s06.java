package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s06 {
    public static final Object toDomain(uz5 uz5Var, u7n u7nVar) {
        kr10 kr10Var;
        Boolean plus;
        uz5Var.getClass();
        try {
            ect ectVar = gct.c;
            wq10 user = uz5Var.getUser();
            user.setPro((u7nVar == null || (plus = u7nVar.getPlus()) == null) ? false : plus.booleanValue());
            nx10 domain = n6i.toDomain(user);
            List<u26> connectionStatuses = uz5Var.getConnectionStatuses();
            ArrayList arrayList = new ArrayList(jz4.q(10, connectionStatuses));
            Iterator<T> it = connectionStatuses.iterator();
            while (it.hasNext()) {
                Object domain2 = toDomain((u26) it.next());
                hzg.W(domain2);
                arrayList.add((jr10) domain2);
            }
            List<sdi> links = uz5Var.getLinks();
            ArrayList arrayList2 = new ArrayList(jz4.q(10, links));
            Iterator<T> it2 = links.iterator();
            while (it2.hasNext()) {
                Object domain3 = toDomain((sdi) it2.next());
                hzg.W(domain3);
                arrayList2.add((hr10) domain3);
            }
            jpx suggestionContext = uz5Var.getSuggestionContext();
            if (suggestionContext != null) {
                Object domain4 = toDomain(suggestionContext);
                if (domain4 instanceof fct) {
                    domain4 = null;
                }
                kr10Var = (kr10) domain4;
                if (kr10Var == null) {
                    kr10 kr10Var2 = kr10.c;
                    kr10Var = kr10.c;
                }
            } else {
                kr10 kr10Var3 = kr10.c;
                kr10Var = kr10.c;
            }
            return new lr10(domain, arrayList, arrayList2, kr10Var, false);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static /* synthetic */ Object toDomain$default(uz5 uz5Var, u7n u7nVar, int i, Object obj) {
        if ((i & 1) != 0) {
            u7nVar = null;
        }
        return toDomain(uz5Var, u7nVar);
    }

    public static final Object toDomain(u26 u26Var) {
        u26Var.getClass();
        try {
            ect ectVar = gct.c;
            switch (r06.$EnumSwitchMapping$0[u26Var.ordinal()]) {
                case 1:
                    return jr10.BlockedBy;
                case 2:
                    return jr10.Blocking;
                case 3:
                    return jr10.ContactOf;
                case 4:
                    return jr10.FollowRequested;
                case 5:
                    return jr10.FollowRequestedBy;
                case 6:
                    return jr10.Following;
                case 7:
                    return jr10.SuggestedFollow;
                case 8:
                    return jr10.FollowedBy;
                case 9:
                    return jr10.Dismissed;
                case 10:
                    return jr10.IsContactOf;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object toDomain(sdi sdiVar) {
        sdiVar.getClass();
        try {
            ect ectVar = gct.c;
            Object domain = toDomain(sdiVar.getRel());
            hzg.W(domain);
            String href = sdiVar.getHref();
            href.getClass();
            return new hr10((gr10) domain, href, sdiVar.getMethod());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object toDomain(wdi wdiVar) {
        wdiVar.getClass();
        try {
            ect ectVar = gct.c;
            switch (r06.$EnumSwitchMapping$1[wdiVar.ordinal()]) {
                case 1:
                    return gr10.Dismiss;
                case 2:
                    return gr10.RequestFollow;
                case 3:
                    return gr10.RequestFollowBack;
                case 4:
                    return gr10.Block;
                case 5:
                    return gr10.Unblock;
                case 6:
                    return gr10.Unfollow;
                case 7:
                    return gr10.Retract;
                case 8:
                    return gr10.Accept;
                case 9:
                    return gr10.Deny;
                case 10:
                    return gr10.RemoveFollower;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object toDomain(jpx jpxVar) {
        jpxVar.getClass();
        try {
            ect ectVar = gct.c;
            Object domain = toDomain(jpxVar.getPrimaryReason());
            hzg.W(domain);
            ir10 ir10Var = (ir10) domain;
            List<jpx.a> extraReasons = jpxVar.getExtraReasons();
            ArrayList arrayList = new ArrayList(jz4.q(10, extraReasons));
            Iterator<T> it = extraReasons.iterator();
            while (it.hasNext()) {
                Object domain2 = toDomain((jpx.a) it.next());
                hzg.W(domain2);
                arrayList.add((ir10) domain2);
            }
            return new kr10(ir10Var, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object toDomain(jpx.a aVar) {
        aVar.getClass();
        try {
            ect ectVar = gct.c;
            String label = aVar.getLabel();
            String shortLabel = aVar.getShortLabel();
            if (shortLabel == null) {
                shortLabel = "";
            }
            return new ir10(label, shortLabel, aVar.getType(), aVar.getScore());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
