package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface tre {
    private default <T> T findLinkForType(k9n k9nVar, Function1<? super j9n, ? extends T> function1) {
        List<j9n> links = getLinks();
        if (links != null) {
            for (j9n j9nVar : links) {
                if (j9nVar.getRel() == k9nVar) {
                    if (j9nVar != null) {
                        return (T) function1.invoke(j9nVar);
                    }
                }
            }
            wg3.r("Collection contains no element matching the predicate.");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static f7n getMarkAsReadLinkDomain_d1pmJ48$lambda$0$0(j9n j9nVar) {
        j9nVar.getClass();
        String strM390constructorimpl = cq10.m390constructorimpl(j9nVar.getHref());
        String payload = j9nVar.getPayload();
        if (payload == null) {
            payload = "";
        }
        return new f7n(strM390constructorimpl, payload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static m7n getViewConnectionsLinkDomain_d1pmJ48$lambda$0$0(j9n j9nVar) {
        j9nVar.getClass();
        return new m7n(cq10.m390constructorimpl(j9nVar.getHref()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static i7n getViewPostLinkDomain_d1pmJ48$lambda$0$0(j9n j9nVar) {
        j9nVar.getClass();
        return new i7n(cq10.m390constructorimpl(j9nVar.getHref()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static i7n getViewPostWithCommentsLinkDomainV1_d1pmJ48$lambda$0$0(j9n j9nVar) {
        j9nVar.getClass();
        return new i7n(cq10.m390constructorimpl(j9nVar.getHref()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static i7n getViewPostWithCommentsLinkDomain_d1pmJ48$lambda$0$0(j9n j9nVar) {
        j9nVar.getClass();
        return new i7n(cq10.m390constructorimpl(j9nVar.getHref()));
    }

    List<j9n> getLinks();

    /* JADX INFO: renamed from: getMarkAsReadLinkDomain-d1pmJ48 */
    default Object mo409getMarkAsReadLinkDomaind1pmJ48() {
        try {
            ect ectVar = gct.c;
            k9n k9nVar = k9n.MARK_READ;
            f7n f7nVar = (f7n) findLinkForType(k9nVar, new m1e((byte) 23));
            if (f7nVar != null) {
                return f7nVar;
            }
            throw new IllegalStateException(("couldn't find a link with type " + k9nVar).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX INFO: renamed from: getViewConnectionsLinkDomain-d1pmJ48 */
    default Object mo411getViewConnectionsLinkDomaind1pmJ48() {
        try {
            ect ectVar = gct.c;
            k9n k9nVar = k9n.CONNECTIONS;
            m7n m7nVar = (m7n) findLinkForType(k9nVar, new m1e((byte) 24));
            if (m7nVar != null) {
                return m7nVar;
            }
            throw new IllegalStateException(("couldn't find a link with type " + k9nVar).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX INFO: renamed from: getViewPostLinkDomain-d1pmJ48 */
    default Object mo412getViewPostLinkDomaind1pmJ48() {
        try {
            ect ectVar = gct.c;
            i7n i7nVar = (i7n) findLinkForType(k9n.POST_GET_ITEM, new m1e((byte) 25));
            if (i7nVar != null) {
                return i7nVar;
            }
            throw new IllegalStateException(("couldn't find a link with type " + k9n.MARK_READ).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX INFO: renamed from: getViewPostWithCommentsLinkDomain-d1pmJ48 */
    default Object mo413getViewPostWithCommentsLinkDomaind1pmJ48() {
        try {
            ect ectVar = gct.c;
            i7n i7nVar = (i7n) findLinkForType(k9n.POST_WITH_COMMENTS, new m1e((byte) 22));
            if (i7nVar != null) {
                return i7nVar;
            }
            throw new IllegalStateException(("couldn't find a link with type " + k9n.MARK_READ).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX INFO: renamed from: getViewPostWithCommentsLinkDomainV1-d1pmJ48 */
    default Object mo414getViewPostWithCommentsLinkDomainV1d1pmJ48() {
        try {
            ect ectVar = gct.c;
            i7n i7nVar = (i7n) findLinkForType(k9n.POST_WITH_COMMENTS_V1, new m1e((byte) 26));
            if (i7nVar != null) {
                return i7nVar;
            }
            throw new IllegalStateException(("couldn't find a link with type " + k9n.MARK_READ).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
