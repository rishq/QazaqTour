package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class kft {
    public static final List a(dst dstVar) {
        h30 activity;
        List listA;
        est estVarC = dstVar.getFacets();
        if (estVarC != null && (listA = estVarC.getActivities()) != null) {
            List list = listA;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(b((h30) it.next()));
            }
            return arrayList;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<bmt> listE = dstVar.getReviews();
        if (listE != null) {
            for (bmt bmtVar : listE) {
                if (bmtVar != null && (activity = bmtVar.getActivity()) != null) {
                    linkedHashSet.add(b(activity));
                }
            }
        }
        return CollectionsKt.M0(linkedHashSet);
    }

    public static final jet b(h30 h30Var) {
        String uid = h30Var.getUid();
        if (uid == null) {
            k530.f("uid is a required field");
            return null;
        }
        String name = h30Var.getName();
        if (name == null) {
            name = "";
        }
        return new jet(name, uid);
    }

    public static final rrt c(bmt.e eVar) {
        Integer upvoteCount = eVar.getUpvoteCount();
        int iIntValue = upvoteCount != null ? upvoteCount.intValue() : 0;
        bmt.e.a myVote = eVar.getMyVote();
        return new rrt(iIntValue, (myVote != null ? myVote.getType() : null) == bmt.e.b.Upvote);
    }
}
