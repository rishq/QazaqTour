package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ffr implements hfr {
    public final bpy a;
    public final e9g b = c9g.b;

    public ffr(bpy bpyVar) {
        this.a = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffr)) {
            return false;
        }
        ffr ffrVar = (ffr) obj;
        return this.a.equals(ffrVar.a) && Float.compare(0.0f, 0.0f) == 0 && this.b.equals(ffrVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() + h18.b(Integer.hashCode(this.a.a) * 31, 0.0f, 961)) * 31;
    }

    public final String toString() {
        return "Default(text=" + this.a + ", downloadProgress=0.0, iconSource=null, iconStyle=" + this.b + ", downloadStateTitles=null)";
    }
}
