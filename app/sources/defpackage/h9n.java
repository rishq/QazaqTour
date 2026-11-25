package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h9n {
    private static final k7n buildAcceptedFollowRequests(f9n.c cVar) {
        String rawContent;
        String rawContent2;
        u7n u7nVar;
        String notificationId = cVar.getNotificationId();
        if (notificationId == null) {
            k530.f("id is a required field");
            return null;
        }
        Boolean read = cVar.getRead();
        if (read == null) {
            k530.f("read is a required field");
            return null;
        }
        boolean zBooleanValue = read.booleanValue();
        Boolean seen = cVar.getSeen();
        if (seen == null) {
            k530.f("seen is a required field");
            return null;
        }
        boolean zBooleanValue2 = seen.booleanValue();
        Object objMo409getMarkAsReadLinkDomaind1pmJ48 = cVar.mo409getMarkAsReadLinkDomaind1pmJ48();
        ect ectVar = gct.c;
        if (objMo409getMarkAsReadLinkDomaind1pmJ48 instanceof fct) {
            objMo409getMarkAsReadLinkDomaind1pmJ48 = null;
        }
        f7n f7nVar = (f7n) objMo409getMarkAsReadLinkDomaind1pmJ48;
        Object objMo411getViewConnectionsLinkDomaind1pmJ48 = cVar.mo411getViewConnectionsLinkDomaind1pmJ48();
        if (objMo411getViewConnectionsLinkDomaind1pmJ48 instanceof fct) {
            objMo411getViewConnectionsLinkDomaind1pmJ48 = null;
        }
        m7n m7nVar = (m7n) objMo411getViewConnectionsLinkDomaind1pmJ48;
        f9n.f title = cVar.getTitle();
        if (title == null || (rawContent = title.getRawContent()) == null) {
            k530.f("title is a required field");
            return null;
        }
        String timestamp = cVar.getTimestamp();
        if (timestamp == null) {
            k530.f("timestamp is a required field");
            return null;
        }
        f9n.f timestampMessage = cVar.getTimestampMessage();
        if (timestampMessage == null || (rawContent2 = timestampMessage.getRawContent()) == null) {
            rawContent2 = "";
        }
        List<u7n> users = cVar.getUsers();
        if (users != null && (u7nVar = (u7n) CollectionsKt.firstOrNull(users)) != null) {
            Object objM647toDomaind1pmJ48 = u7nVar.m647toDomaind1pmJ48();
            hzg.W(objM647toDomaind1pmJ48);
            wq10 wq10Var = (wq10) objM647toDomaind1pmJ48;
            if (wq10Var != null) {
                return new k7n(notificationId, zBooleanValue, zBooleanValue2, f7nVar, rawContent, timestamp, rawContent2, m7nVar, wq10Var);
            }
        }
        k530.f("users -> third party user is a required field");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    private static final g7n buildComment(f9n.c cVar) {
        String rawContent;
        String rawContent2;
        acg none;
        String notificationId = cVar.getNotificationId();
        if (notificationId == null) {
            k530.f("id is a required field");
            return null;
        }
        String postId = cVar.getPostId();
        if (postId == null) {
            k530.f("postId is a required field");
            return null;
        }
        String commentId = cVar.getCommentId();
        if (commentId == null) {
            k530.f("commentId is a required field");
            return null;
        }
        String strM552constructorimpl = jys.m552constructorimpl(commentId);
        String postAuthorUserId = cVar.getPostAuthorUserId();
        if (postAuthorUserId == null) {
            k530.f("postAuthorUserId is a required field");
            return null;
        }
        long j = Long.parseLong(postAuthorUserId);
        f9n.f timestampMessage = cVar.getTimestampMessage();
        if (timestampMessage == null || (rawContent = timestampMessage.getRawContent()) == null) {
            rawContent = "";
        }
        String str = rawContent;
        Boolean read = cVar.getRead();
        if (read == null) {
            k530.f("read is a required field");
            return null;
        }
        boolean zBooleanValue = read.booleanValue();
        Boolean seen = cVar.getSeen();
        if (seen == null) {
            k530.f("seen is a required field");
            return null;
        }
        boolean zBooleanValue2 = seen.booleanValue();
        Object objMo409getMarkAsReadLinkDomaind1pmJ48 = cVar.mo409getMarkAsReadLinkDomaind1pmJ48();
        ect ectVar = gct.c;
        if (objMo409getMarkAsReadLinkDomaind1pmJ48 instanceof fct) {
            objMo409getMarkAsReadLinkDomaind1pmJ48 = null;
        }
        f7n f7nVar = (f7n) objMo409getMarkAsReadLinkDomaind1pmJ48;
        f9n.f title = cVar.getTitle();
        if (title == null || (rawContent2 = title.getRawContent()) == null) {
            k530.f("title is a required field");
            return null;
        }
        String timestamp = cVar.getTimestamp();
        if (timestamp == null) {
            k530.f("timestamp is a required field");
            return null;
        }
        Object objMo414getViewPostWithCommentsLinkDomainV1d1pmJ48 = cVar.mo414getViewPostWithCommentsLinkDomainV1d1pmJ48();
        if (objMo414getViewPostWithCommentsLinkDomainV1d1pmJ48 instanceof fct) {
            objMo414getViewPostWithCommentsLinkDomainV1d1pmJ48 = null;
        }
        i7n i7nVar = (i7n) objMo414getViewPostWithCommentsLinkDomainV1d1pmJ48;
        List<wq10> reactionUsers = cVar.getReactionUsers();
        if (reactionUsers == null) {
            reactionUsers = y9a.b;
        }
        f9n.e image = cVar.getImage();
        if (image != null) {
            Object domain = toDomain(image);
            none = (acg) (domain instanceof fct ? null : domain);
            if (none == null) {
                none = acg.Companion.getNone();
            }
        } else {
            none = acg.Companion.getNone();
        }
        return new g7n(notificationId, strM552constructorimpl, postId, j, reactionUsers, str, zBooleanValue, zBooleanValue2, f7nVar, rawContent2, i7nVar, timestamp, none);
    }

    private static final d7n buildConnectDomainModel(f9n.a aVar) {
        String rawContent;
        String rawContent2;
        f9n.f title = aVar.getTitle();
        if (title == null || (rawContent = title.getRawContent()) == null) {
            k530.f("title is a required field");
            return null;
        }
        f9n.f subtitle = aVar.getSubtitle();
        if (subtitle != null && (rawContent2 = subtitle.getRawContent()) != null) {
            return new d7n(rawContent, rawContent2);
        }
        k530.f("subtitle is a required field");
        return null;
    }

    private static final e7n buildDividerDomainModel() {
        return e7n.a;
    }

    private static final l7n buildFollowRequests(f9n.c cVar) {
        String rawContent;
        String rawContent2;
        String notificationId = cVar.getNotificationId();
        if (notificationId == null) {
            k530.f("id is a required field");
            return null;
        }
        Boolean read = cVar.getRead();
        if (read == null) {
            k530.f("read is a required field");
            return null;
        }
        boolean zBooleanValue = read.booleanValue();
        Boolean seen = cVar.getSeen();
        if (seen == null) {
            k530.f("seen is a required field");
            return null;
        }
        boolean zBooleanValue2 = seen.booleanValue();
        Object objMo409getMarkAsReadLinkDomaind1pmJ48 = cVar.mo409getMarkAsReadLinkDomaind1pmJ48();
        ect ectVar = gct.c;
        if (objMo409getMarkAsReadLinkDomaind1pmJ48 instanceof fct) {
            objMo409getMarkAsReadLinkDomaind1pmJ48 = null;
        }
        f7n f7nVar = (f7n) objMo409getMarkAsReadLinkDomaind1pmJ48;
        Object objMo411getViewConnectionsLinkDomaind1pmJ48 = cVar.mo411getViewConnectionsLinkDomaind1pmJ48();
        if (objMo411getViewConnectionsLinkDomaind1pmJ48 instanceof fct) {
            objMo411getViewConnectionsLinkDomaind1pmJ48 = null;
        }
        m7n m7nVar = (m7n) objMo411getViewConnectionsLinkDomaind1pmJ48;
        f9n.f title = cVar.getTitle();
        if (title == null || (rawContent = title.getRawContent()) == null) {
            k530.f("title is a required field");
            return null;
        }
        String timestamp = cVar.getTimestamp();
        if (timestamp == null) {
            k530.f("timestamp is a required field");
            return null;
        }
        f9n.f timestampMessage = cVar.getTimestampMessage();
        if (timestampMessage == null || (rawContent2 = timestampMessage.getRawContent()) == null) {
            rawContent2 = "";
        }
        String str = rawContent2;
        Object objM410getUserConnectiond1pmJ48 = cVar.m410getUserConnectiond1pmJ48();
        if (objM410getUserConnectiond1pmJ48 instanceof fct) {
            objM410getUserConnectiond1pmJ48 = null;
        }
        mr10 mr10Var = (mr10) objM410getUserConnectiond1pmJ48;
        if (mr10Var != null) {
            return new l7n(f7nVar, m7nVar, mr10Var, notificationId, rawContent, timestamp, str, zBooleanValue, zBooleanValue2);
        }
        k530.f("userConnection is a required field");
        return null;
    }

    private static final t7n buildGroupDomainModel(f9n.c cVar) {
        tan sectionType = cVar.getSectionType();
        switch (sectionType == null ? -1 : g9n.$EnumSwitchMapping$0[sectionType.ordinal()]) {
            case -1:
            case 7:
            case 8:
            case 9:
                bwm.v(cVar.getSectionType(), "unhandled notification section type: ");
                return null;
            case 0:
            default:
                k530.a();
                return null;
            case 1:
                return buildFollowRequests(cVar);
            case 2:
                return buildNewFollowers(cVar);
            case 3:
                return buildLikes(cVar);
            case 4:
                return buildComment(cVar);
            case 5:
                return buildPinnedFollowRequests(cVar);
            case 6:
                return buildAcceptedFollowRequests(cVar);
        }
    }

    private static final s7n buildHeaderDomainModel(f9n.d dVar) {
        String title = dVar.getTitle();
        if (title != null) {
            return new s7n(title);
        }
        k530.f("title is a required field");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.List] */
    private static final h7n buildLikes(f9n.c cVar) {
        String rawContent;
        String rawContent2;
        ?? arrayList;
        acg none;
        String notificationId = cVar.getNotificationId();
        if (notificationId == null) {
            k530.f("id is a required field");
            return null;
        }
        String postId = cVar.getPostId();
        if (postId == null) {
            k530.f("postId is a required field");
            return null;
        }
        String postAuthorUserId = cVar.getPostAuthorUserId();
        if (postAuthorUserId == null) {
            k530.f("remoteAuthorUserId is a required field");
            return null;
        }
        long j = Long.parseLong(postAuthorUserId);
        f9n.f timestampMessage = cVar.getTimestampMessage();
        if (timestampMessage == null || (rawContent = timestampMessage.getRawContent()) == null) {
            rawContent = "";
        }
        String str = rawContent;
        Boolean read = cVar.getRead();
        if (read == null) {
            k530.f("read is a required field");
            return null;
        }
        boolean zBooleanValue = read.booleanValue();
        Boolean seen = cVar.getSeen();
        if (seen == null) {
            k530.f("seen is a required field");
            return null;
        }
        boolean zBooleanValue2 = seen.booleanValue();
        Object objMo409getMarkAsReadLinkDomaind1pmJ48 = cVar.mo409getMarkAsReadLinkDomaind1pmJ48();
        ect ectVar = gct.c;
        if (objMo409getMarkAsReadLinkDomaind1pmJ48 instanceof fct) {
            objMo409getMarkAsReadLinkDomaind1pmJ48 = null;
        }
        f7n f7nVar = (f7n) objMo409getMarkAsReadLinkDomaind1pmJ48;
        f9n.f title = cVar.getTitle();
        if (title == null || (rawContent2 = title.getRawContent()) == null) {
            k530.f("title is a required field");
            return null;
        }
        Object objMo412getViewPostLinkDomaind1pmJ48 = cVar.mo412getViewPostLinkDomaind1pmJ48();
        if (objMo412getViewPostLinkDomaind1pmJ48 instanceof fct) {
            objMo412getViewPostLinkDomaind1pmJ48 = null;
        }
        i7n i7nVar = (i7n) objMo412getViewPostLinkDomaind1pmJ48;
        List<u7n> users = cVar.getUsers();
        if (users != null) {
            List<u7n> list = users;
            arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objM647toDomaind1pmJ48 = ((u7n) it.next()).m647toDomaind1pmJ48();
                hzg.W(objM647toDomaind1pmJ48);
                arrayList.add((wq10) objM647toDomaind1pmJ48);
            }
        } else {
            arrayList = y9a.b;
        }
        ?? r5 = arrayList;
        f9n.e image = cVar.getImage();
        if (image != null) {
            Object domain = toDomain(image);
            if (domain instanceof fct) {
                domain = null;
            }
            none = (acg) domain;
            if (none == null) {
                none = acg.Companion.getNone();
            }
        } else {
            none = acg.Companion.getNone();
        }
        acg acgVar = none;
        String timestamp = cVar.getTimestamp();
        if (timestamp != null) {
            return new h7n(notificationId, postId, j, r5, str, zBooleanValue, zBooleanValue2, f7nVar, rawContent2, i7nVar, timestamp, acgVar);
        }
        k530.f("timestamp is a required field");
        return null;
    }

    private static final n7n buildNewFollowers(f9n.c cVar) {
        String rawContent;
        String rawContent2;
        String notificationId = cVar.getNotificationId();
        if (notificationId == null) {
            k530.f("id is a required field");
            return null;
        }
        Boolean read = cVar.getRead();
        if (read == null) {
            k530.f("read is a required field");
            return null;
        }
        boolean zBooleanValue = read.booleanValue();
        Boolean seen = cVar.getSeen();
        if (seen == null) {
            k530.f("seen is a required field");
            return null;
        }
        boolean zBooleanValue2 = seen.booleanValue();
        Object objMo409getMarkAsReadLinkDomaind1pmJ48 = cVar.mo409getMarkAsReadLinkDomaind1pmJ48();
        ect ectVar = gct.c;
        if (objMo409getMarkAsReadLinkDomaind1pmJ48 instanceof fct) {
            objMo409getMarkAsReadLinkDomaind1pmJ48 = null;
        }
        f7n f7nVar = (f7n) objMo409getMarkAsReadLinkDomaind1pmJ48;
        Object objMo411getViewConnectionsLinkDomaind1pmJ48 = cVar.mo411getViewConnectionsLinkDomaind1pmJ48();
        if (objMo411getViewConnectionsLinkDomaind1pmJ48 instanceof fct) {
            objMo411getViewConnectionsLinkDomaind1pmJ48 = null;
        }
        m7n m7nVar = (m7n) objMo411getViewConnectionsLinkDomaind1pmJ48;
        f9n.f title = cVar.getTitle();
        if (title == null || (rawContent = title.getRawContent()) == null) {
            k530.f("title is a required field");
            return null;
        }
        String timestamp = cVar.getTimestamp();
        if (timestamp == null) {
            k530.f("timestamp is a required field");
            return null;
        }
        f9n.f timestampMessage = cVar.getTimestampMessage();
        if (timestampMessage == null || (rawContent2 = timestampMessage.getRawContent()) == null) {
            rawContent2 = "";
        }
        String str = rawContent2;
        Object objM410getUserConnectiond1pmJ48 = cVar.m410getUserConnectiond1pmJ48();
        if (objM410getUserConnectiond1pmJ48 instanceof fct) {
            objM410getUserConnectiond1pmJ48 = null;
        }
        mr10 mr10Var = (mr10) objM410getUserConnectiond1pmJ48;
        if (mr10Var != null) {
            return new n7n(f7nVar, m7nVar, mr10Var, notificationId, rawContent, timestamp, str, zBooleanValue, zBooleanValue2);
        }
        k530.f("userConnection is a required field");
        return null;
    }

    private static final o7n buildPinnedFollowRequests(f9n.c cVar) {
        String rawContent;
        String rawContent2;
        String rawContent3;
        String notificationId = cVar.getNotificationId();
        if (notificationId == null) {
            k530.f("id is a required field");
            return null;
        }
        Boolean read = cVar.getRead();
        if (read == null) {
            k530.f("read is a required field");
            return null;
        }
        boolean zBooleanValue = read.booleanValue();
        Boolean seen = cVar.getSeen();
        if (seen == null) {
            k530.f("seen is a required field");
            return null;
        }
        boolean zBooleanValue2 = seen.booleanValue();
        Object objMo409getMarkAsReadLinkDomaind1pmJ48 = cVar.mo409getMarkAsReadLinkDomaind1pmJ48();
        ect ectVar = gct.c;
        if (objMo409getMarkAsReadLinkDomaind1pmJ48 instanceof fct) {
            objMo409getMarkAsReadLinkDomaind1pmJ48 = null;
        }
        f7n f7nVar = (f7n) objMo409getMarkAsReadLinkDomaind1pmJ48;
        Object objMo411getViewConnectionsLinkDomaind1pmJ48 = cVar.mo411getViewConnectionsLinkDomaind1pmJ48();
        if (objMo411getViewConnectionsLinkDomaind1pmJ48 instanceof fct) {
            objMo411getViewConnectionsLinkDomaind1pmJ48 = null;
        }
        m7n m7nVar = (m7n) objMo411getViewConnectionsLinkDomaind1pmJ48;
        f9n.f title = cVar.getTitle();
        if (title == null || (rawContent = title.getRawContent()) == null) {
            k530.f("title is a required field");
            return null;
        }
        f9n.f subtitle = cVar.getSubtitle();
        if (subtitle == null || (rawContent2 = subtitle.getRawContent()) == null) {
            k530.f("subtitle is a required field");
            return null;
        }
        String timestamp = cVar.getTimestamp();
        if (timestamp == null) {
            k530.f("timestamp is a required field");
            return null;
        }
        f9n.f timestampMessage = cVar.getTimestampMessage();
        if (timestampMessage == null || (rawContent3 = timestampMessage.getRawContent()) == null) {
            rawContent3 = "";
        }
        List<Long> thirdPartyUserIds = cVar.getThirdPartyUserIds();
        if (thirdPartyUserIds != null) {
            return new o7n(notificationId, zBooleanValue, zBooleanValue2, f7nVar, rawContent, rawContent2, timestamp, rawContent3, m7nVar, thirdPartyUserIds);
        }
        k530.f("third party user id is required");
        return null;
    }

    public static final Object toDomain(f9n f9nVar) {
        byte b;
        f9nVar.getClass();
        try {
            ect ectVar = gct.c;
            if (f9nVar instanceof f9n.c) {
                b = 0;
            } else if (f9nVar instanceof f9n.b) {
                b = 1;
            } else if (f9nVar instanceof f9n.d) {
                b = 2;
            } else if (f9nVar instanceof f9n.a) {
                b = 3;
            } else {
                b = f9nVar instanceof f9n.g ? (byte) 4 : (byte) -2;
            }
            if (b == 0) {
                return buildGroupDomainModel((f9n.c) f9nVar);
            }
            if (b == 1) {
                return buildDividerDomainModel();
            }
            if (b == 2) {
                return buildHeaderDomainModel((f9n.d) f9nVar);
            }
            if (b == 3) {
                return buildConnectDomainModel((f9n.a) f9nVar);
            }
            if (b != 4) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("unknown notification section type: ".concat(f9nVar.getClass().getSimpleName()).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    private static final Object toDomain(f9n.e eVar) {
        ej1 ej1Var;
        try {
            ect ectVar = gct.c;
            ej1[] ej1VarArrValues = ej1.values();
            int length = ej1VarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    ej1Var = null;
                    break;
                }
                ej1Var = ej1VarArrValues[i];
                if (Intrinsics.f(ej1Var.getApiValue(), eVar.getEntityType())) {
                    break;
                }
                i++;
            }
            if (ej1Var != null) {
                String entityId = eVar.getEntityId();
                if (entityId != null) {
                    long j = Long.parseLong(entityId);
                    Object objM401toDomaind1pmJ48 = ej1Var.m401toDomaind1pmJ48();
                    hzg.W(objM401toDomaind1pmJ48);
                    return new acg((p6q) objM401toDomaind1pmJ48, v9q.m658constructorimpl(j), null);
                }
                throw new IllegalStateException("entityId is a required field");
            }
            throw new IllegalStateException(("couldn't get photo entity type from " + eVar.getEntityType()).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
