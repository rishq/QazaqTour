package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g44 extends e14 {
    public final g14 o;

    public g44(f14 f14Var, Function1 function1) {
        super(mwa.b, f14Var);
        if (function1 != null) {
            function1.invoke(this);
        }
        this.o = g14.PADDING;
    }

    @Override // defpackage.e14
    public final g14 k() {
        return this.o;
    }
}
