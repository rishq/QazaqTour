package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gf6 extends kg6 {
    public final wg b;

    public gf6(wg wgVar) {
        super(wgVar.c());
        this.b = wgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gf6) && this.b.equals(((gf6) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Activity(activityCardUiModel=" + this.b + ")";
    }
}
