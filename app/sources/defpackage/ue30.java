package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ue30 extends n7l implements suh {
    public float p;

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(j);
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new ba1(jdqVarS, this, (byte) 6));
    }

    public final String toString() {
        return cy3.m(new StringBuilder("ZIndexModifier(zIndex="), this.p, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
