package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fj8 implements mj8, vrp {
    public static final fj8 a = new fj8();

    @Override // defpackage.mj8
    public final String a() {
        return "<guide_slug>";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof fj8);
    }

    @Override // defpackage.vrp
    public final String getKey() {
        return "<guide_slug>";
    }

    public final int hashCode() {
        return 1066530197;
    }

    public final String toString() {
        return "GuideSlug";
    }
}
