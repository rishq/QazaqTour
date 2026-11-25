package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t7l {
    public final o7l a;
    public final w4n b;
    public final Object c;

    public t7l(o7l o7lVar, w4n w4nVar, zqo zqoVar) {
        this.a = o7lVar;
        this.b = w4nVar;
        this.c = zqoVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ModifierInfo(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        return coi.k(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
