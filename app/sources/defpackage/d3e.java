package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class d3e extends zb20 {
    public final List a;
    public final Map b;

    public d3e(ArrayList arrayList) {
        this.a = arrayList;
        this.b = arrayList != null ? sjk.l(arrayList) : null;
    }

    public final String toString() {
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.a, new StringBuilder("FullValueClassRepresentation(underlyingPropertyNamesToTypes="));
    }
}
