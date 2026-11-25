package defpackage;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class bci {

    @SerializedName("freeDraw")
    @iuj
    private boolean isFreeDrawSegment;
    private x9i lineGeoStats;
    private transient long localId;

    @iuj
    private vtq polyline;

    @SerializedName("id")
    private long remoteId;

    @SerializedName("sequence_num")
    private long sequenceNum;

    public bci(bci bciVar) {
        this.sequenceNum = bciVar.sequenceNum;
        vtq vtqVar = bciVar.polyline;
        if (vtqVar != null) {
            this.polyline = vtqVar.clone();
        }
        if (bciVar.lineGeoStats != null) {
            this.lineGeoStats = new x9i(bciVar.lineGeoStats);
        }
        this.isFreeDrawSegment = bciVar.isFreeDrawSegment;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof bci)) {
            return false;
        }
        bci bciVar = (bci) obj;
        vtq vtqVar = this.polyline;
        vtq vtqVar2 = bciVar.polyline;
        if (vtqVar == null) {
            if (vtqVar2 != null) {
                return false;
            }
        } else if (!vtqVar.equals(vtqVar2)) {
            return false;
        }
        x9i x9iVar = this.lineGeoStats;
        x9i x9iVar2 = bciVar.lineGeoStats;
        if (x9iVar == null) {
            if (x9iVar2 != null) {
                return false;
            }
        } else if (!x9iVar.equals(x9iVar2)) {
            return false;
        }
        return true;
    }

    public boolean getIsFreeDrawSegment() {
        return this.isFreeDrawSegment;
    }

    public x9i getLineGeoStats() {
        return this.lineGeoStats;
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

    public int hashCode() {
        long j = this.localId;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (this.remoteId ^ (this.remoteId >>> 32)))) * 31;
        vtq vtqVar = this.polyline;
        int iHashCode = (i + (vtqVar == null ? 0 : vtqVar.hashCode())) * 31;
        x9i x9iVar = this.lineGeoStats;
        return iHashCode + (x9iVar != null ? x9iVar.hashCode() : 0);
    }

    public void setIsFreeDrawSegment(boolean z) {
        this.isFreeDrawSegment = z;
    }

    public void setLineGeoStats(x9i x9iVar) {
        this.lineGeoStats = x9iVar;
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

    public String toString() {
        StringBuilder sb = new StringBuilder("LineSegment [localId=");
        sb.append(this.localId);
        sb.append(", remoteId=");
        sb.append(this.remoteId);
        sb.append(", polyline=");
        sb.append(this.polyline);
        sb.append(", lineGeoStats=");
        sb.append(this.lineGeoStats);
        sb.append(", isFreeDrawSegment=");
        return u.m("]", sb, this.isFreeDrawSegment);
    }

    public bci() {
    }

    public bci(long j, long j2, vtq vtqVar, x9i x9iVar, boolean z) {
        this.localId = j;
        this.remoteId = j2;
        this.polyline = vtqVar;
        this.lineGeoStats = x9iVar;
        this.isFreeDrawSegment = z;
    }
}
