package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f9y {
    public static final f9y b;
    public final Map a;

    static {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        b = new f9y(aaaVar);
    }

    public f9y(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f9y) {
            return Intrinsics.f(this.a, ((f9y) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return fbu.m(new StringBuilder("Tags(tags="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
