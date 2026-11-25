package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class stq {

    @iuj
    private String pointsDataPerimeter;

    public stq(stq stqVar) {
        this.pointsDataPerimeter = stqVar.pointsDataPerimeter;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof stq)) {
            return false;
        }
        String str = this.pointsDataPerimeter;
        String str2 = ((stq) obj).pointsDataPerimeter;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public String getPointsData() {
        return this.pointsDataPerimeter;
    }

    public int hashCode() {
        String str = this.pointsDataPerimeter;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return u.p(new StringBuilder("Polyline [pointsData="), this.pointsDataPerimeter, "]");
    }

    public stq(String str) {
        this.pointsDataPerimeter = str;
    }
}
