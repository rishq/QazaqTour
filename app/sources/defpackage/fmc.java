package defpackage;

import com.alltrails.invalid.localmunity.service.feed.models.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fmc {
    private static final vlc.a.C0099a getSearchLocationProperties(dmc.a.b bVar, dmc.a.C0045a c0045a) {
        String objectId;
        String feedSearchLocation = bVar.getFeedSearchLocation();
        String str = "";
        if (feedSearchLocation == null) {
            feedSearchLocation = "";
        }
        String feedSearchLocationId = bVar.getFeedSearchLocationId();
        if (feedSearchLocationId == null) {
            feedSearchLocationId = "";
        }
        String feedSearchLocationType = bVar.getFeedSearchLocationType();
        if (feedSearchLocationType == null) {
            feedSearchLocationType = "";
        }
        if (c0045a != null && (objectId = c0045a.getObjectId()) != null) {
            str = objectId;
        }
        return new vlc.a.C0099a(feedSearchLocation, feedSearchLocationId, feedSearchLocationType, str);
    }

    public static final Object toDomain(dmc dmcVar) {
        List arrayList;
        vlc vlcVar;
        Boolean hasNextPage;
        qoc feedType;
        dmcVar.getClass();
        try {
            ect ectVar = gct.c;
            List<a> sections = dmcVar.getSections();
            if (sections == null) {
                throw new IllegalStateException("sections is a required field");
            }
            List<gjc> links = dmcVar.getLinks();
            if (links != null) {
                List<gjc> list = links;
                arrayList = new ArrayList(jz4.q(10, list));
                for (gjc gjcVar : list) {
                    arrayList.add(new cmc.b(cq10.m390constructorimpl(gjcVar.getHref()), toDomainCursorLinkType(gjcVar.getRel()), null));
                }
            } else {
                arrayList = y9a.b;
            }
            dmc.a metadata = dmcVar.getMetadata();
            if (metadata == null) {
                vlcVar = vlc.c.INSTANCE;
            } else {
                String feedId = metadata.getFeedId();
                if (feedId == null || (feedType = toFeedType(feedId)) == null) {
                    throw new IllegalStateException("feedId is a required field");
                }
                Object domain = toDomain(metadata, feedType);
                hzg.W(domain);
                vlcVar = (vlc) domain;
                if (vlcVar == null) {
                    vlcVar = vlc.c.INSTANCE;
                }
            }
            dmc.b pageInfo = dmcVar.getPageInfo();
            return new cmc(sections, arrayList, vlcVar, (pageInfo == null || (hasNextPage = pageInfo.getHasNextPage()) == null) ? false : hasNextPage.booleanValue());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    private static final cmc.a toDomainCursorLinkType(o47 o47Var) {
        int i = emc.$EnumSwitchMapping$1[o47Var.ordinal()];
        if (i == 1) {
            return cmc.a.START;
        }
        if (i == 2) {
            return cmc.a.NEXT;
        }
        if (i == 3) {
            return cmc.a.PREVIOUS;
        }
        k530.a();
        return null;
    }

    private static final qoc toFeedType(String str) {
        qoc qocVar = qoc.MY_FEED;
        if (Intrinsics.f(str, qocVar.getRemoteId())) {
            return qocVar;
        }
        qoc qocVar2 = qoc.COMMUNITY_FEED;
        if (Intrinsics.f(str, qocVar2.getRemoteId())) {
            return qocVar2;
        }
        qoc qocVar3 = qoc.THIRD_PARTY_PROFILE_FEED_FOLLOWERS;
        if (Intrinsics.f(str, qocVar3.getRemoteId())) {
            return qocVar3;
        }
        qoc qocVar4 = qoc.THIRD_PARTY_PROFILE_FEED_PUBLIC;
        return Intrinsics.f(str, qocVar4.getRemoteId()) ? qocVar4 : qoc.LOCAL_FEED;
    }

    public static final Object toDomain(dmc.a aVar, qoc qocVar) {
        aVar.getClass();
        qocVar.getClass();
        try {
            ect ectVar = gct.c;
            int i = emc.$EnumSwitchMapping$0[qocVar.ordinal()];
            if (i == 1) {
                return vlc.b.INSTANCE;
            }
            if (i == 2) {
                String prefixText = aVar.getPrefixText();
                if (prefixText != null) {
                    String displayName = aVar.getDisplayName();
                    if (displayName != null) {
                        return new vlc.d(prefixText, displayName);
                    }
                    throw new IllegalStateException("displayName is a required field");
                }
                throw new IllegalStateException("prefixText is a required field");
            }
            if (i != 3) {
                if (i == 4 || i == 5) {
                    return vlc.c.INSTANCE;
                }
                throw new NoWhenBranchMatchedException();
            }
            String prefixText2 = aVar.getPrefixText();
            if (prefixText2 != null) {
                String displayName2 = aVar.getDisplayName();
                if (displayName2 != null) {
                    String errorMessage = aVar.getErrorMessage();
                    if (errorMessage == null) {
                        errorMessage = "";
                    }
                    dmc.a.b viewProperties = aVar.getViewProperties();
                    if (viewProperties != null) {
                        return new vlc.a(prefixText2, displayName2, errorMessage, getSearchLocationProperties(viewProperties, aVar.getPlaceResult()));
                    }
                    throw new IllegalStateException("viewProperties is a required field");
                }
                throw new IllegalStateException("displayName is a required field");
            }
            throw new IllegalStateException("prefixText is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
