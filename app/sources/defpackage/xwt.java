package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class xwt {
    public static final String TYPE = "route";

    @iuj
    private String description;

    @SerializedName("descriptionIsAiGenerated")
    @iuj
    private boolean descriptionIsAiGenerated;

    @SerializedName("isLinkedToNextSegment")
    @iuj
    private boolean isLinkedToNextSegment;

    @iuj
    private v9i lineDisplayProperty;
    private x9i lineGeoStats;

    @iuj
    private List<bci> lineSegments;
    private long localId;

    @iuj
    private String name;

    @iuj
    private int rating;

    @SerializedName("id")
    private long remoteId;

    @SerializedName("sequence_num")
    private int sequenceNum;

    @SerializedName("trailId")
    private long trailRemoteId;

    public xwt(xwt xwtVar) {
        this.name = xwtVar.name;
        this.description = xwtVar.description;
        this.rating = xwtVar.rating;
        this.localId = xwtVar.localId;
        this.trailRemoteId = xwtVar.trailRemoteId;
        if (xwtVar.lineGeoStats != null) {
            this.lineGeoStats = new x9i(xwtVar.lineGeoStats);
        }
        this.lineSegments = new ArrayList();
        List<bci> list = xwtVar.lineSegments;
        if (list != null) {
            Iterator<bci> it = list.iterator();
            while (it.hasNext()) {
                this.lineSegments.add(new bci(it.next()));
            }
        }
        if (xwtVar.getLineDisplayProperty() != null) {
            this.lineDisplayProperty = new v9i(xwtVar.getLineDisplayProperty());
        }
        this.isLinkedToNextSegment = xwtVar.isLinkedToNextSegment;
        this.descriptionIsAiGenerated = xwtVar.descriptionIsAiGenerated;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            xwt xwtVar = (xwt) obj;
            if (this.localId == xwtVar.localId && this.remoteId == xwtVar.remoteId && this.rating == xwtVar.rating && this.sequenceNum == xwtVar.sequenceNum && this.isLinkedToNextSegment == xwtVar.isLinkedToNextSegment && this.descriptionIsAiGenerated == xwtVar.descriptionIsAiGenerated && this.trailRemoteId == xwtVar.trailRemoteId && Objects.equals(this.name, xwtVar.name) && Objects.equals(this.description, xwtVar.description) && Objects.equals(this.lineGeoStats, xwtVar.lineGeoStats) && Objects.equals(this.lineDisplayProperty, xwtVar.lineDisplayProperty) && Objects.equals(this.lineSegments, xwtVar.lineSegments)) {
                return true;
            }
        }
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public v9i getLineDisplayProperty() {
        return this.lineDisplayProperty;
    }

    public x9i getLineGeoStats() {
        return this.lineGeoStats;
    }

    public List<bci> getLineSegments() {
        return this.lineSegments;
    }

    public long getLocalId() {
        return this.localId;
    }

    public String getName() {
        return this.name;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public int getSequenceNum() {
        return this.sequenceNum;
    }

    public long getTrailRemoteId() {
        return this.trailRemoteId;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.localId), Long.valueOf(this.remoteId), this.name, this.description, Integer.valueOf(this.rating), this.lineGeoStats, Integer.valueOf(this.sequenceNum), this.lineDisplayProperty, this.lineSegments, Boolean.valueOf(this.isLinkedToNextSegment), Boolean.valueOf(this.descriptionIsAiGenerated), Long.valueOf(this.trailRemoteId));
    }

    public boolean isDescriptionAiGenerated() {
        return this.descriptionIsAiGenerated;
    }

    public boolean isLinkedToNextSegment() {
        return this.isLinkedToNextSegment;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDescriptionAiGenerated(boolean z) {
        this.descriptionIsAiGenerated = z;
    }

    public void setLineDisplayProperty(v9i v9iVar) {
        this.lineDisplayProperty = v9iVar;
    }

    public void setLineGeoStats(x9i x9iVar) {
        this.lineGeoStats = x9iVar;
    }

    public void setLineSegments(List<bci> list) {
        this.lineSegments = new ArrayList(list);
    }

    public void setLinkedToNextSegment(boolean z) {
        this.isLinkedToNextSegment = z;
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

    public void setSequenceNum(int i) {
        this.sequenceNum = i;
    }

    public void setTrailRemoteId(long j) {
        this.trailRemoteId = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Route [localId=");
        sb.append(this.localId);
        sb.append(", remoteId=");
        sb.append(this.remoteId);
        sb.append(", trailRemoteId=");
        sb.append(this.trailRemoteId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", rating=");
        sb.append(this.rating);
        sb.append(", lineGeoStats=");
        sb.append(this.lineGeoStats);
        sb.append(", lineSegments=");
        return u.l("]", sb, this.lineSegments);
    }

    public xwt() {
    }

    public xwt(long j, long j2, String str, String str2, int i, x9i x9iVar, List<bci> list) {
        this.localId = j;
        this.remoteId = j2;
        this.name = str;
        this.description = str2;
        this.rating = i;
        this.lineGeoStats = x9iVar;
        this.lineSegments = new ArrayList(list);
    }
}
