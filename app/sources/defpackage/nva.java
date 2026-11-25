package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nva implements ydv {
    public final jva b;
    public final LinkedHashMap c;

    public nva(jva jvaVar, LinkedHashMap linkedHashMap) {
        this.b = jvaVar;
        this.c = linkedHashMap;
    }

    @Override // defpackage.ydv
    public final Object a(String str) {
        if (str.equals(CoreConstants.CONTEXT_SCOPE_VALUE)) {
            return this.b;
        }
        if (str.equals("result")) {
            return this.c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nva) {
            nva nvaVar = (nva) obj;
            if (this.b == nvaVar.b && this.c.equals(nvaVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "EvaluationTarget(context=" + this.b + ", result=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
