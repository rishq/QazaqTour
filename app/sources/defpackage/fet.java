package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class fet implements Serializable {
    private static final long serialVersionUID = 1;
    private ggz activity;
    private b associatedRecording;
    private String associatedRecordingContentPrivacy;
    private String associatedRecordingName;
    private long associatedRecordingRemoteId;
    private lft badges;
    private String comment;

    @SerializedName("comment_lang")
    private String commentLocale;

    @SerializedName("comment_original")
    private String commentOriginal;

    @SerializedName("comment_source")
    private String commentSource;
    private String date;
    private int difficulty;
    private List<l30> infoAttributes;
    private boolean isMarkedForDeletion;
    private boolean isMarkedForSync;
    private long localId;
    private i2l metadata;
    private List<ggz> obstacles;
    private int rating;
    private List<l30> ratingAttributes;

    @SerializedName("id")
    private long remoteId;

    @SerializedName("replies")
    private List<bmt.d> repliesResponse;
    private long trailId;
    private String trailName;
    private wq10 user;
    public static final fet NONE = new fet();
    public static final Comparator<? super fet> ATSortComparator = new a();
    private transient List<dot> replies = new ArrayList();
    private List<String> obstacle_uids = new ArrayList();

    @SerializedName("difficultyChipUids")
    private List<String> difficultyReasonUids = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Comparator {
        @Override // java.util.Comparator
        public int compare(fet fetVar, fet fetVar2) {
            boolean zHasContent = fetVar.hasContent();
            boolean zHasContent2 = fetVar2.hasContent();
            if (zHasContent && !zHasContent2) {
                return -1;
            }
            if (!zHasContent && zHasContent2) {
                return 1;
            }
            long jC = hyg.c(fetVar.getMetadata().getCreatedAt());
            long jC2 = hyg.c(fetVar2.getMetadata().getCreatedAt());
            if (jC == jC2) {
                return 0;
            }
            return jC > jC2 ? -1 : 1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class b {

        @SerializedName("contentPrivacy")
        public String contentPrivacy;

        @SerializedName("id")
        public long id;
        public String name;
        public String slug;

        public b(fet fetVar) {
        }
    }

    public fet(long j, long j2, long j3, String str, String str2, String str3, int i, ggz ggzVar, wq10 wq10Var, i2l i2lVar, List<ggz> list, long j4, String str4, List<iyr> list2, List<rnp> list3, int i2) {
        this.localId = j;
        this.remoteId = j2;
        this.trailId = j3;
        this.comment = str;
        this.commentOriginal = str2;
        this.date = str3;
        this.rating = i;
        this.activity = ggzVar;
        this.user = wq10Var;
        this.metadata = i2lVar;
        setObstacles(list);
        this.associatedRecordingRemoteId = j4;
        this.associatedRecordingContentPrivacy = str4;
        setRatingAttributes(list2);
        setInfoAttributes(list3);
        this.difficulty = i2;
    }

    public String contentPrivacy() {
        return this.associatedRecordingContentPrivacy;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof fet) && this.remoteId == ((fet) obj).remoteId;
    }

    public ggz getActivity() {
        ggz ggzVar = this.activity;
        if (ggzVar != null && ggzVar.getAttributeType() == null) {
            this.activity.setAttributeType(ggz.b.Activity);
        }
        return this.activity;
    }

    public b getAssociatedRecording() {
        return this.associatedRecording;
    }

    public String getAssociatedRecordingName() {
        String str = this.associatedRecordingName;
        return str != null ? str : "";
    }

    public long getAssociatedRecordingRemoteId() {
        return this.associatedRecordingRemoteId;
    }

    public String getComment() {
        return this.comment;
    }

    public String getCommentLocale() {
        return this.commentLocale;
    }

    public String getCommentOriginal() {
        return this.commentOriginal;
    }

    public String getDate() {
        return this.date;
    }

    public int getDifficulty() {
        return this.difficulty;
    }

    public List<String> getDifficultyReasonUids() {
        return this.difficultyReasonUids;
    }

    public List<rnp> getInfoAttributes() {
        ArrayList arrayList = new ArrayList();
        List<l30> list = this.infoAttributes;
        if (list != null) {
            for (l30 l30Var : list) {
                if (l30Var.getUid() == null) {
                    k530.l("Attribute UID is a required field.");
                    return null;
                }
                arrayList.add(new rnp(l30Var.getUid()));
            }
        }
        return arrayList;
    }

    public long getLocalId() {
        return this.localId;
    }

    public i2l getMetadata() {
        return this.metadata;
    }

    public List<ggz> getObstacles() {
        List<ggz> list = this.obstacles;
        return list == null ? new ArrayList() : list;
    }

    public int getRating() {
        return this.rating;
    }

    public List<iyr> getRatingAttributes() {
        ArrayList arrayList = new ArrayList();
        List<l30> list = this.ratingAttributes;
        if (list != null) {
            for (l30 l30Var : list) {
                if (l30Var.getUid() == null) {
                    k530.l("Attribute UID is a required field.");
                    return null;
                }
                arrayList.add(new iyr(l30Var.getUid()));
            }
        }
        return arrayList;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public List<dot> getReplies() {
        List<dot> list = this.replies;
        if ((list == null || list.isEmpty()) && this.repliesResponse != null) {
            setReplies(got.toReviewReply(this.repliesResponse));
        }
        return this.replies;
    }

    public List<bmt.d> getRepliesResponse() {
        return this.repliesResponse;
    }

    public long getTrailId() {
        return this.trailId;
    }

    public String getTrailName() {
        String str = this.trailName;
        return str != null ? str : "";
    }

    public wq10 getUser() {
        return this.user;
    }

    public boolean hasContent() {
        String str = this.comment;
        if (str != null && !str.isEmpty()) {
            return true;
        }
        List<ggz> list = this.obstacles;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public int hashCode() {
        return 31 + ((int) (this.remoteId ^ (this.remoteId >>> 32)));
    }

    public boolean isFirstReview() {
        lft lftVar = this.badges;
        if (lftVar == null) {
            return false;
        }
        return lftVar.getFirst();
    }

    public boolean isMarkedForDeletion() {
        return this.isMarkedForDeletion;
    }

    public boolean isMarkedForSync() {
        return this.isMarkedForSync;
    }

    public void setActivity(ggz ggzVar) {
        this.activity = ggzVar;
    }

    public void setAssociatedRecordingData(long j, String str, String str2) {
        this.associatedRecordingRemoteId = j;
        this.associatedRecordingContentPrivacy = str;
        this.associatedRecordingName = str2;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setCommentLocale(String str) {
        this.commentLocale = str;
    }

    public void setCommentOriginal(String str) {
        this.commentOriginal = str;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDifficulty(int i) {
        this.difficulty = i;
    }

    public void setDifficultyReasonUids(List<String> list) {
        this.difficultyReasonUids = list;
    }

    public void setFirstReview(boolean z) {
        lft lftVar = this.badges;
        if (lftVar == null) {
            lftVar = new lft();
            this.badges = lftVar;
        }
        lftVar.setFirst(z);
    }

    public void setInfoAttributes(List<rnp> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<rnp> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new l30(null, null, it.next().a, null, null, null));
            }
        }
        this.infoAttributes = arrayList;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setMarkedForDeletion(boolean z) {
        this.isMarkedForDeletion = z;
    }

    public void setMarkedForSync(boolean z) {
        this.isMarkedForSync = z;
    }

    public void setMetadata(i2l i2lVar) {
        this.metadata = i2lVar;
    }

    public void setObstacles(List<ggz> list) {
        this.obstacles = list;
        this.obstacle_uids.clear();
        if (list != null) {
            for (ggz ggzVar : list) {
                if (ggzVar != null) {
                    this.obstacle_uids.add(ggzVar.getUid());
                }
            }
        }
    }

    public void setRating(int i) {
        this.rating = i;
    }

    public void setRatingAttributes(List<iyr> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<iyr> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new l30(null, null, it.next().a, null, null, null));
            }
        }
        this.ratingAttributes = arrayList;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public void setReplies(List<dot> list) {
        this.replies = list;
    }

    public void setRepliesResponse(List<bmt.d> list) {
        this.repliesResponse = list;
        this.replies = got.toReviewReply(list);
    }

    public void setTrailId(long j) {
        this.trailId = j;
    }

    public void setTrailName(String str) {
        this.trailName = str;
    }

    public void setUser(wq10 wq10Var) {
        this.user = wq10Var;
    }

    public String toString() {
        return "Review [localId=" + this.localId + ", remoteId=" + this.remoteId + ", trailId=" + this.trailId + ", comment=" + this.comment + ", commentOriginal=" + this.commentOriginal + ", commentLocale=" + this.commentLocale + ", date=" + this.date + ", rating=" + this.rating + ", activity=" + this.activity + ", user=" + this.user + ", badges=" + this.badges + ", metadata=" + this.metadata + "]";
    }

    public fet() {
        List list = Collections.EMPTY_LIST;
        this.obstacles = list;
        this.ratingAttributes = list;
    }
}
