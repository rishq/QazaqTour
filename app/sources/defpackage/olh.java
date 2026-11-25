package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class olh implements p79 {
    public final jos b;

    public olh(jos josVar, ixq ixqVar, o79 o79Var) {
        o79Var.getClass();
        this.b = josVar;
    }

    @Override // defpackage.p79
    public final String j() {
        return u.o(new StringBuilder("Class '"), zms.a(this.b.a).a().a.a, CoreConstants.SINGLE_QUOTE_CHAR);
    }

    public final String toString() {
        return olh.class.getSimpleName() + ": " + this.b;
    }
}
