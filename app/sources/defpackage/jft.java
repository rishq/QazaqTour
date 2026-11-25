package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jft {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public static yzs a(dst dstVar) {
        ?? arrayList;
        List<bmt> listE = dstVar.getReviews();
        qa5 qa5Var = null;
        if (listE != null) {
            arrayList = new ArrayList();
            for (bmt bmtVar : listE) {
                wzs wzsVarB = bmtVar != null ? b(bmtVar) : null;
                if (wzsVarB != null) {
                    arrayList.add(wzsVarB);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        List listA = kft.a(dstVar);
        int iF = dstVar.getTotalReviewsCount();
        if (dstVar.getCommunityRating() != null) {
            ra5 ra5VarB = dstVar.getCommunityRating();
            String strC = ra5VarB.getDisplayDifficulty();
            double dA = ra5VarB.getAverageDifficultyPercentage();
            ve9 easyDifficulty = ra5VarB.getDifficultyBreakdown().getEasyDifficulty();
            ve9 moderateDifficulty = ra5VarB.getDifficultyBreakdown().getModerateDifficulty();
            ve9 hardDifficulty = ra5VarB.getDifficultyBreakdown().getHardDifficulty();
            ve9 strenuousDifficulty = ra5VarB.getDifficultyBreakdown().getStrenuousDifficulty();
            qa5Var = new qa5(strC, dA, new af9(new we9(easyDifficulty.getPercentage(), easyDifficulty.getCount()), new we9(moderateDifficulty.getPercentage(), moderateDifficulty.getCount()), new we9(hardDifficulty.getPercentage(), hardDifficulty.getCount()), new we9(strenuousDifficulty.getPercentage(), strenuousDifficulty.getCount())));
        }
        return new yzs(arrayList, listA, iF, qa5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r17v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [y9a] */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.ArrayList] */
    public static wzs b(bmt bmtVar) {
        ?? arrayList;
        ?? arrayList2;
        z62 z62Var;
        ?? arrayList3;
        ?? arrayList4;
        ?? arrayList5;
        String created;
        bmtVar.getClass();
        Long canonicalId = bmtVar.getCanonicalId();
        if (canonicalId == null) {
            k530.f("id is a required field");
            return null;
        }
        long jLongValue = canonicalId.longValue();
        Long canonicalTrailId = bmtVar.getCanonicalTrailId();
        if (canonicalTrailId == null) {
            k530.f("trailId is a required field");
            return null;
        }
        long jLongValue2 = canonicalTrailId.longValue();
        t620 user = bmtVar.getUser();
        if (user == null) {
            k530.f("user is a required field");
            return null;
        }
        Integer rating = bmtVar.getRating();
        int iIntValue = rating != null ? rating.intValue() : 0;
        bmt.c metadata = bmtVar.getMetadata();
        if (metadata == null) {
            k530.f("metadata is a required field");
            return null;
        }
        String created2 = metadata.getCreated();
        if (created2 == null) {
            k530.f("created is a required field");
            return null;
        }
        j2l j2lVar = new j2l(created2, metadata.getUpdated());
        String comment = bmtVar.getComment();
        if (comment == null) {
            comment = "";
        }
        String commentLang = bmtVar.getCommentLang();
        if (commentLang == null) {
            commentLang = "";
        }
        String commentOriginal = bmtVar.getCommentOriginal();
        if (commentOriginal == null) {
            commentOriginal = "";
        }
        String str = commentLang;
        String commentHtml = bmtVar.getCommentHtml();
        String str2 = commentOriginal;
        String commentOriginalHtml = bmtVar.getCommentOriginalHtml();
        String createdTimestamp = bmtVar.getCreatedTimestamp();
        if (createdTimestamp == null) {
            createdTimestamp = "";
        }
        h30 activity = bmtVar.getActivity();
        jet jetVarB = activity != null ? kft.b(activity) : null;
        List<k30> obstacles = bmtVar.getObstacles();
        if (obstacles != null) {
            ArrayList arrayListS = CollectionsKt.S(obstacles);
            arrayList = new ArrayList(jz4.q(10, arrayListS));
            Iterator it = arrayListS.iterator();
            while (it.hasNext()) {
                k30 k30Var = (k30) it.next();
                String uid = k30Var.getUid();
                if (uid == null) {
                    k530.f("uid is a required field");
                    return null;
                }
                Iterator it2 = it;
                String name = k30Var.getName();
                if (name == null) {
                    name = "";
                }
                arrayList.add(new rzn(name, uid));
                it = it2;
            }
        } else {
            arrayList = y9a.b;
        }
        List<bmt.d> replies = bmtVar.getReplies();
        if (replies != null) {
            ArrayList<bmt.d> arrayListS2 = CollectionsKt.S(replies);
            arrayList2 = new ArrayList(jz4.q(10, arrayListS2));
            for (bmt.d dVar : arrayListS2) {
                String canonicalReplyId = dVar.getCanonicalReplyId();
                if (canonicalReplyId == null) {
                    k530.f("id is required");
                    return null;
                }
                long j = Long.parseLong(canonicalReplyId);
                String comment2 = dVar.getComment();
                String str3 = comment2 == null ? "" : comment2;
                String commentLang2 = dVar.getCommentLang();
                String str4 = commentLang2 == null ? "" : commentLang2;
                String commentOriginal2 = dVar.getCommentOriginal();
                String str5 = commentOriginal2 == null ? "" : commentOriginal2;
                bmt.d.a metadata2 = dVar.getMetadata();
                arrayList2.add(new dot(str3, str4, str5, (metadata2 == null || (created = metadata2.getCreated()) == null) ? "" : created, j));
            }
        } else {
            arrayList2 = y9a.b;
        }
        bmt.a associatedRecording = bmtVar.getAssociatedRecording();
        if (associatedRecording != null) {
            Long mapId = associatedRecording.getMapId();
            if (mapId == null) {
                k530.f("id is a required field");
                return null;
            }
            long jLongValue3 = mapId.longValue();
            String slug = associatedRecording.getSlug();
            String str6 = slug == null ? "" : slug;
            String name2 = associatedRecording.getName();
            String str7 = name2 == null ? "" : name2;
            th6 th6Var = vh6.Companion;
            String contentPrivacy = associatedRecording.getContentPrivacy();
            th6Var.getClass();
            z62Var = new z62(jLongValue3, str6, str7, th6.a(contentPrivacy));
        } else {
            z62Var = null;
        }
        Long id = user.getId();
        if (id == null) {
            k530.f(r1);
            return null;
        }
        long jLongValue4 = id.longValue();
        String username = user.getUsername();
        String str8 = username == null ? "" : username;
        String firstName = user.getFirstName();
        String str9 = firstName == null ? "" : firstName;
        String lastName = user.getLastName();
        String str10 = lastName == null ? "" : lastName;
        y30 y30Var = z30.Companion;
        String uuid = user.getUuid();
        y30Var.getClass();
        vq10 vq10Var = new vq10(jLongValue4, str8, str9, str10, y30.a(uuid));
        List<l30> ratingAttributes = bmtVar.getRatingAttributes();
        if (ratingAttributes != null) {
            ArrayList arrayListS3 = CollectionsKt.S(ratingAttributes);
            arrayList3 = new ArrayList(jz4.q(10, arrayListS3));
            Iterator it3 = arrayListS3.iterator();
            while (it3.hasNext()) {
                String uid2 = ((l30) it3.next()).getUid();
                if (uid2 == null) {
                    k530.f("uid is a required field");
                    return null;
                }
                arrayList3.add(new iyr(uid2));
            }
        } else {
            arrayList3 = y9a.b;
        }
        List<l30> infoAttributes = bmtVar.getInfoAttributes();
        if (infoAttributes != null) {
            ArrayList arrayListS4 = CollectionsKt.S(infoAttributes);
            arrayList4 = new ArrayList(jz4.q(10, arrayListS4));
            Iterator it4 = arrayListS4.iterator();
            while (it4.hasNext()) {
                String uid3 = ((l30) it4.next()).getUid();
                if (uid3 == null) {
                    k530.f("uid is a required field");
                    return null;
                }
                arrayList4.add(new rnp(uid3));
            }
        } else {
            arrayList4 = y9a.b;
        }
        ?? r22 = arrayList4;
        String str11 = createdTimestamp;
        jet jetVar = jetVarB;
        ?? r16 = arrayList;
        Integer difficulty = bmtVar.getDifficulty();
        List<String> difficultyReasons = bmtVar.getDifficultyReasons();
        if (difficultyReasons != null) {
            arrayList5 = new ArrayList(jz4.q(10, difficultyReasons));
            for (Iterator it5 = r0.iterator(); it5.hasNext(); it5 = it5) {
                arrayList5.add(new uf9((String) it5.next()));
            }
        } else {
            arrayList5 = y9a.b;
        }
        ?? r23 = arrayList5;
        bmt.b badges = bmtVar.getBadges();
        boolean zF = badges != null ? Intrinsics.f(badges.getFirst(), Boolean.TRUE) : false;
        String trailName = bmtVar.getTrailName();
        bmt.e votes = bmtVar.getVotes();
        return new wzs(jLongValue, new vgt(jLongValue2, comment, str, str2, commentHtml, commentOriginalHtml, str11, iIntValue, jetVar, r16, arrayList2, z62Var, vq10Var, j2lVar, arrayList3, r22, r23, difficulty, zF, trailName, votes != null ? kft.c(votes) : null));
    }
}
