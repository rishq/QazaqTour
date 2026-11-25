package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cn8 implements nbd {
    public ch8 b;
    public final ezu c;

    public cn8(ch8 ch8Var) {
        ezu ezuVar = hzu.c;
        this.b = ch8Var;
        this.c = ezuVar;
    }

    @Override // defpackage.nbd
    public final Object b(xyu xyuVar, float f, Continuation continuation) {
        return ln1.K0(this.c, new bn8(f, this, xyuVar, null), continuation);
    }
}
