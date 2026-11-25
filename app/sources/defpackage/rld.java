package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rld extends n7l implements tld {
    public Function1 p;
    public and q;

    @Override // defpackage.tld
    public final void x(and andVar) {
        if (Intrinsics.f(this.q, andVar)) {
            return;
        }
        this.q = andVar;
        this.p.invoke(andVar);
    }
}
