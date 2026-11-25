package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j3i {
    public static final lr10 a(uz5 uz5Var) {
        kr10 kr10Var;
        gr10 gr10Var;
        jr10 jr10Var;
        uz5Var.getClass();
        wq10 user = uz5Var.getUser();
        long remoteId = user.getRemoteId();
        String firstName = user.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        String lastName = user.getLastName();
        if (lastName == null) {
            lastName = "";
        }
        boolean zIsPro = user.isPro();
        String slug = user.getSlug();
        if (slug == null) {
            slug = "";
        }
        y30 y30Var = z30.Companion;
        String uuid = user.getUuid();
        y30Var.getClass();
        nx10 nx10Var = new nx10(remoteId, firstName, lastName, zIsPro, slug, y30.a(uuid));
        List<u26> connectionStatuses = uz5Var.getConnectionStatuses();
        ArrayList arrayList = new ArrayList(jz4.q(10, connectionStatuses));
        Iterator<T> it = connectionStatuses.iterator();
        while (it.hasNext()) {
            switch (i3i.a[((u26) it.next()).ordinal()]) {
                case 1:
                    jr10Var = jr10.BlockedBy;
                    break;
                case 2:
                    jr10Var = jr10.Blocking;
                    break;
                case 3:
                    jr10Var = jr10.ContactOf;
                    break;
                case 4:
                    jr10Var = jr10.IsContactOf;
                    break;
                case 5:
                    jr10Var = jr10.FollowRequested;
                    break;
                case 6:
                    jr10Var = jr10.FollowRequestedBy;
                    break;
                case 7:
                    jr10Var = jr10.Following;
                    break;
                case 8:
                    jr10Var = jr10.SuggestedFollow;
                    break;
                case 9:
                    jr10Var = jr10.FollowedBy;
                    break;
                case 10:
                    jr10Var = jr10.Dismissed;
                    break;
                default:
                    k530.a();
                    return null;
            }
            arrayList.add(jr10Var);
        }
        List<sdi> links = uz5Var.getLinks();
        ArrayList arrayList2 = new ArrayList(jz4.q(10, links));
        for (sdi sdiVar : links) {
            switch (i3i.b[sdiVar.getRel().ordinal()]) {
                case 1:
                    gr10Var = gr10.Dismiss;
                    break;
                case 2:
                    gr10Var = gr10.RequestFollow;
                    break;
                case 3:
                    gr10Var = gr10.RequestFollowBack;
                    break;
                case 4:
                    gr10Var = gr10.Block;
                    break;
                case 5:
                    gr10Var = gr10.Unblock;
                    break;
                case 6:
                    gr10Var = gr10.Unfollow;
                    break;
                case 7:
                    gr10Var = gr10.Retract;
                    break;
                case 8:
                    gr10Var = gr10.Accept;
                    break;
                case 9:
                    gr10Var = gr10.Deny;
                    break;
                case 10:
                    gr10Var = gr10.RemoveFollower;
                    break;
                default:
                    k530.a();
                    return null;
            }
            String href = sdiVar.getHref();
            href.getClass();
            arrayList2.add(new hr10(gr10Var, href, sdiVar.getMethod()));
        }
        jpx suggestionContext = uz5Var.getSuggestionContext();
        if (suggestionContext == null) {
            kr10Var = kr10.c;
        } else {
            jpx.a primaryReason = suggestionContext.getPrimaryReason();
            String label = primaryReason.getLabel();
            String shortLabel = primaryReason.getShortLabel();
            ir10 ir10Var = new ir10(label, shortLabel == null ? "" : shortLabel, primaryReason.getType(), primaryReason.getScore());
            List<jpx.a> extraReasons = suggestionContext.getExtraReasons();
            ArrayList arrayList3 = new ArrayList(jz4.q(10, extraReasons));
            for (jpx.a aVar : extraReasons) {
                String label2 = aVar.getLabel();
                String shortLabel2 = aVar.getShortLabel();
                arrayList3.add(new ir10(label2, shortLabel2 == null ? "" : shortLabel2, aVar.getType(), aVar.getScore()));
            }
            kr10Var = new kr10(ir10Var, arrayList3);
        }
        return new lr10(nx10Var, arrayList, arrayList2, kr10Var, false);
    }
}
