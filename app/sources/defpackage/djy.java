package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class djy {
    public static final djy b = new djy(y9a.b);
    public final List a;

    public djy(List list) {
        this.a = list;
    }

    public final String toString() {
        return fbu.d(CoreConstants.RIGHT_PARENTHESIS_CHAR, "TextContextMenuData(components=", ioi.b(56, "\n\t", this.a, null));
    }
}
