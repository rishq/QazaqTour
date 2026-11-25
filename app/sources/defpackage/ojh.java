package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ojh extends wjh {
    public abstract Object a();

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append(CoreConstants.LEFT_PARENTHESIS_CHAR);
        if (this instanceof rjh) {
            string = "\"" + ((Object) ((rjh) this).a) + '\"';
        } else {
            string = a().toString();
        }
        return u.o(sb, string, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
