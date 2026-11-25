package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zjh extends zi3 {
    public final String l;

    public zjh(String str) {
        str.getClass();
        this.l = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zjh) && Intrinsics.f(this.l, ((zjh) obj).l);
    }

    public final int hashCode() {
        return this.l.hashCode();
    }

    public final String toString() {
        return u.o(new StringBuilder("TypeAlias(name="), this.l, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
