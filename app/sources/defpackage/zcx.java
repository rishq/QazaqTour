package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zcx implements rf1 {
    public final String a;

    public /* synthetic */ zcx(String str) {
        this.a = str;
    }

    public static final /* synthetic */ zcx a(String str) {
        return new zcx(str);
    }

    public final /* synthetic */ String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zcx) {
            return this.a.equals(((zcx) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return fbu.d(CoreConstants.RIGHT_PARENTHESIS_CHAR, "StringAnnotation(value=", this.a);
    }
}
