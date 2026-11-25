package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class crh implements drh {
    public final boolean a;
    public final bcg b;

    public crh(boolean z, bcg bcgVar) {
        bcgVar.getClass();
        this.a = z;
        this.b = bcgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof crh)) {
            return false;
        }
        crh crhVar = (crh) obj;
        return this.a == crhVar.a && this.b == crhVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LaunchPhotoPickerRequest(allowMultiple=" + this.a + ", imageMimeType=" + this.b + ")";
    }

    public /* synthetic */ crh(boolean z) {
        this(z, bcg.ANY);
    }
}
