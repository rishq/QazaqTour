package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class rsy {
    private long localId;
    private String name;

    @iuj
    private String uid;
    private String url;

    public rsy(rsy rsyVar) {
        this.uid = rsyVar.uid;
        this.name = rsyVar.name;
        this.url = rsyVar.url;
    }

    public static boolean isLegacyLayer(String str) {
        return !str.endsWith("_vector");
    }

    public static String legacyLayerForLayerUid(String str) {
        return str.endsWith("_vector") ? str.replace("_vector", "") : str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.uid == ((rsy) obj).uid;
    }

    public String getUid() {
        return this.uid;
    }

    public int hashCode() {
        String str = this.uid;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Area [localId=");
        sb.append(this.localId);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", url=");
        return u.p(sb, this.url, "]");
    }

    public rsy() {
    }

    public rsy(long j, String str, String str2, String str3) {
        this.localId = j;
        this.uid = str;
        this.name = str2;
        this.url = str3;
    }
}
