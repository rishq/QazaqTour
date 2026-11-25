package defpackage;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class nz1 {

    @iuj
    ej3 bounds;

    @iuj
    String description;
    long localId;

    @iuj
    k8j location;

    @iuj
    String name;

    @iuj
    rtq polygonGeoStats;

    @iuj
    stq polygonPolyline;

    @SerializedName("id")
    long remoteId;

    public nz1(nz1 nz1Var) {
        this.name = nz1Var.name;
        this.description = nz1Var.description;
        k8j k8jVar = nz1Var.location;
        if (k8jVar != null) {
            this.location = new k8j(k8jVar);
        }
        ej3 ej3Var = nz1Var.bounds;
        if (ej3Var != null) {
            this.bounds = new ej3(ej3Var);
        }
        stq stqVar = nz1Var.polygonPolyline;
        if (stqVar != null) {
            this.polygonPolyline = new stq(stqVar);
        }
        rtq rtqVar = nz1Var.polygonGeoStats;
        if (rtqVar != null) {
            this.polygonGeoStats = new rtq(rtqVar);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.remoteId == ((nz1) obj).remoteId;
    }

    public ej3 getBounds() {
        return this.bounds;
    }

    public rtq getGeoStats() {
        return this.polygonGeoStats;
    }

    public long getLocalId() {
        return this.localId;
    }

    public k8j getLocation() {
        return this.location;
    }

    public String getName() {
        return this.name;
    }

    public stq getPolyline() {
        return this.polygonPolyline;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public int hashCode() {
        return 31 + ((int) (this.remoteId ^ (this.remoteId >>> 32)));
    }

    public void setBounds(ej3 ej3Var) {
        this.bounds = ej3Var;
    }

    public void setGeoStats(rtq rtqVar) {
        this.polygonGeoStats = rtqVar;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setLocation(k8j k8jVar) {
        this.location = k8jVar;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPolyline(stq stqVar) {
        this.polygonPolyline = stqVar;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public String toString() {
        return "Area [localId=" + this.localId + ", remoteId=" + this.remoteId + ", name=" + this.name + ", description=" + this.description + ", location=" + this.location + ", bounds=" + this.bounds + ", polygonPolyline=" + this.polygonPolyline + ", polygonGeoStats=" + this.polygonGeoStats + "]";
    }

    public nz1() {
    }

    public nz1(long j, long j2, String str, String str2, k8j k8jVar, ej3 ej3Var, stq stqVar, rtq rtqVar) {
        this.localId = j;
        this.remoteId = j2;
        this.name = str;
        this.description = str2;
        this.location = k8jVar;
        this.bounds = ej3Var;
        this.polygonPolyline = stqVar;
        this.polygonGeoStats = rtqVar;
    }
}
