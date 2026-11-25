package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jp9 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jp9) && fp9.b(10.0f, 10.0f) && fp9.b(40.0f, 40.0f) && fp9.b(10.0f, 10.0f) && fp9.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + h18.b(h18.b(h18.b(Float.hashCode(10.0f) * 31, 40.0f, 31), 10.0f, 31), 40.0f, 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) fp9.c(10.0f)) + ", top=" + ((Object) fp9.c(40.0f)) + ", end=" + ((Object) fp9.c(10.0f)) + ", bottom=" + ((Object) fp9.c(40.0f)) + ", isLayoutDirectionAware=true)";
    }
}
