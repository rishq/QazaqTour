package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sgg implements f3s {
    public final x9l b;

    public sgg(x9l x9lVar) {
        this.b = x9lVar;
    }

    public final x9l a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        sgg sggVar = obj instanceof sgg ? (sgg) obj : null;
        return this.b.equals(sggVar != null ? sggVar.b : null);
    }

    @Override // defpackage.f3s
    public final vmh getType() {
        vcw vcwVarH = this.b.H();
        vcwVarH.getClass();
        return vcwVarH;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Class{");
        vcw vcwVarH = this.b.H();
        vcwVarH.getClass();
        sb.append(vcwVarH);
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
