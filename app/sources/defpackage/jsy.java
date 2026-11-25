package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class jsy extends nz1 {

    @iuj
    private rsy tileLayer;

    public jsy(jsy jsyVar) {
        super(jsyVar);
        rsy rsyVar = jsyVar.tileLayer;
        if (rsyVar != null) {
            this.tileLayer = new rsy(rsyVar);
        }
    }

    @Override // defpackage.nz1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.remoteId == ((jsy) obj).remoteId;
    }

    public rsy getTileLayer() {
        return this.tileLayer;
    }

    @Override // defpackage.nz1
    public int hashCode() {
        return 31 + ((int) (this.remoteId ^ (this.remoteId >>> 32)));
    }

    public void setTileLayer(rsy rsyVar) {
        this.tileLayer = rsyVar;
    }

    @Override // defpackage.nz1
    public String toString() {
        return "Area [localId=" + this.localId + ", remoteId=" + this.remoteId + ", name=" + this.name + ", description=" + this.description + ", location=" + this.location + ", bounds=" + this.bounds + ", polygonPolyline=" + this.polygonPolyline + ", polygonGeoStats=" + this.polygonGeoStats + "]";
    }

    public jsy() {
    }

    public jsy(long j, long j2, String str, String str2, k8j k8jVar, ej3 ej3Var, stq stqVar, rtq rtqVar, rsy rsyVar) {
        super(j, j2, str, str2, k8jVar, ej3Var, stqVar, rtqVar);
        this.tileLayer = rsyVar;
    }
}
