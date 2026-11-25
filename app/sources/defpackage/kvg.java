package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kvg {
    public final wwr a;
    public final qe8 b;

    public kvg() {
        wwr wwrVar = new wwr();
        qe8 qe8Var = new qe8();
        this.a = wwrVar;
        this.b = qe8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kvg)) {
            return false;
        }
        kvg kvgVar = (kvg) obj;
        return this.a.equals(kvgVar.a) && this.b.equals(kvgVar.b);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (Boolean.hashCode(true) * 31);
    }

    public final String toString() {
        return "InteractionsOptions(rageClick=" + this.a + ", deadClick=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
