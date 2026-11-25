package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class lci {
    private kci lineTimedGeoStats;
    private transient long localId;

    @iuj
    private vtq polyline;

    @SerializedName("id")
    private long remoteId;

    @SerializedName("sequence_num")
    private long sequenceNum;
    private transient CopyOnWriteArrayList<lbz> trackPointLocationList;

    public lci(lci lciVar) {
        vtq vtqVar = lciVar.polyline;
        if (vtqVar != null) {
            this.polyline = vtqVar.clone();
        }
        if (lciVar.lineTimedGeoStats != null) {
            this.lineTimedGeoStats = new kci(lciVar.lineTimedGeoStats);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lci)) {
            return false;
        }
        lci lciVar = (lci) obj;
        vtq vtqVar = this.polyline;
        vtq vtqVar2 = lciVar.polyline;
        if (vtqVar == null) {
            if (vtqVar2 != null) {
                return false;
            }
        } else if (!vtqVar.equals(vtqVar2)) {
            return false;
        }
        kci kciVar = this.lineTimedGeoStats;
        kci kciVar2 = lciVar.lineTimedGeoStats;
        if (kciVar == null) {
            if (kciVar2 != null) {
                return false;
            }
        } else if (!kciVar.equals(kciVar2)) {
            return false;
        }
        return true;
    }

    public kci getLineTimedGeoStats() {
        return this.lineTimedGeoStats;
    }

    public long getLocalId() {
        return this.localId;
    }

    public vtq getPolyline() {
        return this.polyline;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public long getSequenceNum() {
        return this.sequenceNum;
    }

    public List<lbz> getTrackPointLocationList() {
        if (this.trackPointLocationList == null) {
            resetTrackPointLocationList();
        }
        return this.trackPointLocationList;
    }

    public int hashCode() {
        long j = this.localId;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (this.remoteId ^ (this.remoteId >>> 32)))) * 31;
        vtq vtqVar = this.polyline;
        int iHashCode = (i + (vtqVar == null ? 0 : vtqVar.hashCode())) * 31;
        kci kciVar = this.lineTimedGeoStats;
        return iHashCode + (kciVar != null ? kciVar.hashCode() : 0);
    }

    public void resetTrackPointLocationList() {
        this.trackPointLocationList = new CopyOnWriteArrayList<>();
    }

    public void setLineTimedGeoStats(kci kciVar) {
        this.lineTimedGeoStats = kciVar;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setPolyline(vtq vtqVar) {
        this.polyline = vtqVar;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public void setSequenceNum(long j) {
        this.sequenceNum = j;
    }

    public void setTrackPointLocationList(ArrayList<lbz> arrayList) {
        this.trackPointLocationList = new CopyOnWriteArrayList<>(arrayList);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LineSegment [localId=");
        sb.append(this.localId);
        sb.append(", remoteId=");
        sb.append(this.remoteId);
        sb.append(", polyline=");
        sb.append(this.polyline);
        if (this.trackPointLocationList != null) {
            sb.append(", trackPointLocationList size=");
            sb.append(this.trackPointLocationList.size());
        }
        sb.append(", lineTimedGeoStats=");
        sb.append(this.lineTimedGeoStats);
        sb.append("]");
        return sb.toString();
    }

    public lci() {
    }

    public lci(long j, long j2, vtq vtqVar, kci kciVar) {
        this.localId = j;
        this.remoteId = j2;
        this.polyline = vtqVar;
        this.lineTimedGeoStats = kciVar;
    }
}
