package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class knj implements gvq {
    public final lnj a;
    public int b;
    public Class c;

    public knj(lnj lnjVar) {
        this.a = lnjVar;
    }

    @Override // defpackage.gvq
    public final void a() {
        this.a.w1(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof knj) {
            knj knjVar = (knj) obj;
            if (this.b == knjVar.b && this.c == knjVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 31;
        Class cls = this.c;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.b + "array=" + this.c + CoreConstants.CURLY_RIGHT;
    }
}
