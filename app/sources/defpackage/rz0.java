package defpackage;

import com.alltrails.alltrails.community.service.feed.models.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rz0 {
    public jnc a;

    /* JADX WARN: Multi-variable type inference failed */
    public final pz0 a(pc0 pc0Var) {
        Long remoteId;
        of0 analyticsPostContentType;
        Object obj = null;
        if (this.a == null) {
            Intrinsics.l("feedPostFactory");
            throw null;
        }
        try {
            a aVar = pc0Var.c;
            boolean z = pc0Var.f;
            aVar.getClass();
            a.b bVar = (a.b) aVar;
            int i = pc0Var.b;
            Long l = pc0Var.a;
            af0 af0Var = pc0Var.d;
            blc feedItemData = bVar.getFeedItemData();
            if (feedItemData instanceof xkc) {
                blc feedItemData2 = bVar.getFeedItemData();
                return new pz0(((xkc) feedItemData2).getItemID(), i, jnc.e(feedItemData2), jnc.d(feedItemData2), ((xkc) feedItemData2).getUser().isPro(), jnc.b(bVar), ((xkc) feedItemData2).getTrail().getId(), jnc.c(bVar), jnc.a(bVar), af0Var, ((xkc) bVar.getFeedItemData()).getUser().getRemoteId(), (Long) null, (Integer) null, 6144);
            }
            if (feedItemData instanceof zkc) {
                blc feedItemData3 = bVar.getFeedItemData();
                String itemID = ((zkc) feedItemData3).getItemID();
                long j = i;
                long jE = jnc.e(feedItemData3);
                long jD = jnc.d(feedItemData3);
                boolean zIsPro = ((zkc) feedItemData3).getUser().isPro();
                of0 of0VarB = jnc.b(bVar);
                long id = ((zkc) feedItemData3).getTrail().getId();
                qf0 qf0VarC = jnc.c(bVar);
                long remoteId2 = ((zkc) bVar.getFeedItemData()).getUser().getRemoteId();
                omc omcVar = (omc) CollectionsKt.firstOrNull(((zkc) bVar.getFeedItemData()).getPhotos());
                return new pz0(itemID, j, jE, jD, zIsPro, of0VarB, id, qf0VarC, (ol0) null, af0Var, remoteId2, (Long) (omcVar != null ? Long.valueOf(omcVar.getId()) : null), Integer.valueOf(((zkc) bVar.getFeedItemData()).getPhotos().size()), 256);
            }
            if (feedItemData instanceof vkc) {
                blc feedItemData4 = bVar.getFeedItemData();
                String itemID2 = ((vkc) feedItemData4).getItemID();
                long j2 = i;
                long jE2 = jnc.e(feedItemData4);
                long jD2 = jnc.d(feedItemData4);
                boolean zIsPro2 = ((vkc) feedItemData4).getUser().isPro();
                of0 of0VarB2 = jnc.b(bVar);
                long remoteId3 = ((vkc) feedItemData4).getActivity().getRemoteId();
                qf0 qf0VarC2 = jnc.c(bVar);
                long remoteId4 = ((vkc) bVar.getFeedItemData()).getUser().getRemoteId();
                omc omcVar2 = (omc) CollectionsKt.firstOrNull(((vkc) bVar.getFeedItemData()).getPhotos());
                return new pz0(itemID2, j2, jE2, jD2, zIsPro2, of0VarB2, remoteId3, qf0VarC2, (ol0) null, af0Var, remoteId4, (Long) (omcVar2 != null ? Long.valueOf(omcVar2.getId()) : null), Integer.valueOf(((vkc) bVar.getFeedItemData()).getPhotos().size()), 256);
            }
            if (feedItemData instanceof ykc) {
                blc feedItemData5 = bVar.getFeedItemData();
                return new pz0(((ykc) feedItemData5).getItemID(), i, jnc.e(feedItemData5), jnc.d(feedItemData5), ((ykc) feedItemData5).getUser().isPro(), jnc.b(bVar), ((ykc) feedItemData5).getTrail().getId(), jnc.c(bVar), jnc.a(bVar), af0Var, ((ykc) bVar.getFeedItemData()).getUser().getRemoteId(), (Long) null, (Integer) null, 6144);
            }
            if (feedItemData instanceof ukc) {
                blc feedItemData6 = bVar.getFeedItemData();
                return new pz0(((ukc) feedItemData6).getItemID(), i, jnc.e(feedItemData6), jnc.d(feedItemData6), ((ukc) feedItemData6).getUser().isPro(), jnc.b(bVar), ((ukc) feedItemData6).getActivity().getRemoteId(), jnc.c(bVar), jnc.a(bVar), af0Var, ((ukc) bVar.getFeedItemData()).getUser().getRemoteId(), (Long) null, Integer.valueOf(((ukc) bVar.getFeedItemData()).getActivity().getPhotoCount()), 2048);
            }
            if (!(feedItemData instanceof wkc)) {
                if (Intrinsics.f(feedItemData, alc.INSTANCE)) {
                    return zi3.r();
                }
                throw new NoWhenBranchMatchedException();
            }
            blc feedItemData7 = bVar.getFeedItemData();
            for (Object obj2 : ((wkc) feedItemData7).getAdditions()) {
                if (Intrinsics.f(((pu) obj2).getRemoteId(), l)) {
                    obj = obj2;
                    break;
                }
            }
            pu puVar = (pu) obj;
            long jA = z ? ((wkc) feedItemData7).getList().a() : (puVar == null || (remoteId = puVar.getRemoteId()) == null) ? 0L : remoteId.longValue();
            if (z) {
                analyticsPostContentType = of0.List;
            } else if (puVar == null || (analyticsPostContentType = puVar.getAnalyticsPostContentType()) == null) {
                analyticsPostContentType = of0.Unknown;
            }
            return new pz0(((wkc) feedItemData7).getItemID(), i, jnc.e(feedItemData7), jnc.d(feedItemData7), ((wkc) feedItemData7).getUser().isPro(), analyticsPostContentType, jA, qf0.List, (ol0) null, af0Var, ((wkc) bVar.getFeedItemData()).getUser().getRemoteId(), (Long) null, (Integer) null, 6400);
        } catch (Throwable th) {
            y.b("FeedAnalyticsLogger", "There was a problem extracting context for analytics from a feed section.", th);
            return zi3.r();
        }
    }
}
