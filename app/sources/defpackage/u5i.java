package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u5i {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [z62] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [vq10] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8, types: [y9a] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static het a(fet fetVar) {
        het hetVar;
        jet jetVar;
        ?? arrayList;
        ?? z62Var;
        ?? vq10Var;
        ?? arrayList2;
        fetVar.getClass();
        long localId = fetVar.getLocalId();
        bot botVar = new bot(fetVar.getRemoteId());
        long trailId = fetVar.getTrailId();
        String comment = fetVar.getComment();
        String str = comment == null ? "" : comment;
        String commentLocale = fetVar.getCommentLocale();
        String str2 = commentLocale == null ? "" : commentLocale;
        String commentOriginal = fetVar.getCommentOriginal();
        String str3 = commentOriginal == null ? "" : commentOriginal;
        String date = fetVar.getDate();
        String str4 = date == null ? "" : date;
        int rating = fetVar.getRating();
        ggz activity = fetVar.getActivity();
        if (activity != null) {
            String uid = activity.getUid();
            hetVar = null;
            if (uid == null) {
                k530.f("uid is a required field");
                return null;
            }
            String name = activity.getName();
            if (name == null) {
                name = "";
            }
            jetVar = new jet(name, uid);
        } else {
            hetVar = null;
            jetVar = null;
        }
        List<ggz> obstacles = fetVar.getObstacles();
        if (obstacles != null) {
            List<ggz> list = obstacles;
            arrayList = new ArrayList(jz4.q(10, list));
            for (ggz ggzVar : list) {
                String uid2 = ggzVar.getUid();
                if (uid2 == null) {
                    k530.f("uid is a required field");
                    return hetVar;
                }
                String name2 = ggzVar.getName();
                if (name2 == null) {
                    name2 = "";
                }
                arrayList.add(new rzn(name2, uid2));
            }
        } else {
            arrayList = y9a.b;
        }
        List<dot> replies = fetVar.getReplies();
        if (replies == null) {
            replies = y9a.b;
        }
        List<dot> list2 = replies;
        fet.b associatedRecording = fetVar.getAssociatedRecording();
        if (associatedRecording != null) {
            long j = associatedRecording.id;
            String str5 = associatedRecording.slug;
            String str6 = str5 == null ? "" : str5;
            String str7 = associatedRecording.name;
            String str8 = str7 == null ? "" : str7;
            th6 th6Var = vh6.Companion;
            String str9 = associatedRecording.contentPrivacy;
            th6Var.getClass();
            z62Var = new z62(j, str6, str8, th6.a(str9));
        } else {
            z62Var = hetVar;
        }
        wq10 user = fetVar.getUser();
        if (user != null) {
            long remoteId = user.getRemoteId();
            String username = user.getUsername();
            String str10 = username == null ? "" : username;
            String firstName = user.getFirstName();
            String str11 = firstName == null ? "" : firstName;
            String lastName = user.getLastName();
            String str12 = lastName == null ? "" : lastName;
            y30 y30Var = z30.Companion;
            String uuid = user.getUuid();
            y30Var.getClass();
            vq10Var = new vq10(remoteId, str10, str11, str12, y30.a(uuid));
        } else {
            vq10Var = hetVar;
        }
        i2l metadata = fetVar.getMetadata();
        if (metadata == null) {
            k530.f("metadata is a required field");
            return hetVar;
        }
        String createdAt = metadata.getCreatedAt();
        if (createdAt == null) {
            k530.f("created is a required field");
            return hetVar;
        }
        j2l j2lVar = new j2l(createdAt, metadata.getUpdatedAt());
        List<iyr> ratingAttributes = fetVar.getRatingAttributes();
        if (ratingAttributes == null) {
            ratingAttributes = y9a.b;
        }
        List<iyr> list3 = ratingAttributes;
        List<rnp> infoAttributes = fetVar.getInfoAttributes();
        if (infoAttributes == null) {
            infoAttributes = y9a.b;
        }
        List<rnp> list4 = infoAttributes;
        List<String> difficultyReasonUids = fetVar.getDifficultyReasonUids();
        if (difficultyReasonUids != null) {
            List<String> list5 = difficultyReasonUids;
            arrayList2 = new ArrayList(jz4.q(10, list5));
            for (String str13 : list5) {
                str13.getClass();
                arrayList2.add(new uf9(str13));
            }
        } else {
            arrayList2 = y9a.b;
        }
        ?? r24 = arrayList2;
        Integer numValueOf = Integer.valueOf(fetVar.getDifficulty());
        boolean zIsFirstReview = fetVar.isFirstReview();
        String trailName = fetVar.getTrailName();
        trailName.getClass();
        return new het(localId, botVar, new vgt(trailId, str, str2, str3, null, null, str4, rating, jetVar, arrayList, list2, z62Var, vq10Var, j2lVar, list3, list4, r24, numValueOf, zIsFirstReview, trailName, null), new dqt(fetVar.isMarkedForDeletion(), fetVar.isMarkedForSync()));
    }
}
