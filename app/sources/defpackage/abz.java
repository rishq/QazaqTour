package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class abz {
    public static final String TYPE = "track";

    @iuj
    private ggz activity;

    @iuj
    private String description;
    private kci lineTimedGeoStats;

    @iuj
    private ArrayList<lci> lineTimedSegments;
    private long localId;

    @iuj
    private String name;

    @iuj
    private int rating;

    @SerializedName("id")
    private long remoteId;

    @iuj
    private long trailId;

    public abz(abz abzVar) {
        this.name = abzVar.name;
        this.description = abzVar.description;
        this.rating = abzVar.rating;
        if (abzVar.activity != null) {
            this.activity = new ggz(abzVar.activity);
        }
        this.trailId = abzVar.trailId;
        if (abzVar.lineTimedGeoStats != null) {
            this.lineTimedGeoStats = new kci(abzVar.lineTimedGeoStats);
        }
        this.lineTimedSegments = new ArrayList<>();
        ArrayList<lci> arrayList = abzVar.lineTimedSegments;
        if (arrayList != null) {
            Iterator<lci> it = arrayList.iterator();
            while (it.hasNext()) {
                this.lineTimedSegments.add(new lci(it.next()));
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof abz)) {
            return false;
        }
        abz abzVar = (abz) obj;
        String str = this.name;
        String str2 = abzVar.name;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.description;
        String str4 = abzVar.description;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        ArrayList<lci> arrayList = this.lineTimedSegments;
        ArrayList<lci> arrayList2 = abzVar.lineTimedSegments;
        if (arrayList == null) {
            if (arrayList2 != null) {
                return false;
            }
        } else if (!arrayList.equals(arrayList2)) {
            return false;
        }
        if (this.rating != abzVar.rating) {
            return false;
        }
        ggz ggzVar = this.activity;
        ggz ggzVar2 = abzVar.activity;
        if (ggzVar == null) {
            if (ggzVar2 != null) {
                return false;
            }
        } else if (!ggzVar.equals(ggzVar2)) {
            return false;
        }
        return this.trailId == abzVar.trailId;
    }

    public ggz getActivity() {
        return this.activity;
    }

    public String getDescription() {
        return this.description;
    }

    public kci getLineTimedGeoStats() {
        return this.lineTimedGeoStats;
    }

    public List<lci> getLineTimedSegments() {
        return this.lineTimedSegments;
    }

    public long getLocalId() {
        return this.localId;
    }

    public String getName() {
        return this.name;
    }

    public int getRating() {
        return this.rating;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public long getTrailId() {
        return this.trailId;
    }

    public int hashCode() {
        long j = this.localId;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (this.remoteId ^ (this.remoteId >>> 32)))) * 31;
        String str = this.name;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        int i2 = this.rating;
        int i3 = (iHashCode2 + (i2 ^ (i2 >>> 32))) * 31;
        ggz ggzVar = this.activity;
        int iHashCode3 = (i3 + (ggzVar == null ? 0 : ggzVar.hashCode())) * 31;
        kci kciVar = this.lineTimedGeoStats;
        int iHashCode4 = (iHashCode3 + (kciVar == null ? 0 : kciVar.hashCode())) * 31;
        ArrayList<lci> arrayList = this.lineTimedSegments;
        int iHashCode5 = arrayList != null ? arrayList.hashCode() : 0;
        long j2 = this.trailId;
        return ((iHashCode4 + iHashCode5) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public void setActivity(ggz ggzVar) {
        this.activity = ggzVar;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setLineTimedGeoStats(kci kciVar) {
        this.lineTimedGeoStats = kciVar;
    }

    public void setLineTimedSegments(List<lci> list) {
        this.lineTimedSegments = new ArrayList<>(list);
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRating(int i) {
        this.rating = i;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public void setTrailId(long j) {
        this.trailId = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Track [localId=");
        sb.append(this.localId);
        sb.append(", remoteId=");
        sb.append(this.remoteId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", rating=");
        sb.append(this.rating);
        sb.append(", activity=");
        sb.append(this.activity);
        sb.append(", trailId=");
        sb.append(this.trailId);
        sb.append(", lineTimedGeoStats=");
        sb.append(this.lineTimedGeoStats);
        sb.append(", lineSegments=");
        return jwo.k("]", sb, this.lineTimedSegments);
    }

    public abz() {
        this.lineTimedSegments = new ArrayList<>();
    }

    public abz(long j, long j2, String str, String str2, int i, ggz ggzVar, long j3, kci kciVar, ArrayList<lci> arrayList) {
        this.localId = j;
        this.remoteId = j2;
        this.name = str;
        this.description = str2;
        this.rating = i;
        this.activity = ggzVar;
        this.trailId = j3;
        this.lineTimedGeoStats = kciVar;
        this.lineTimedSegments = arrayList;
    }
}
