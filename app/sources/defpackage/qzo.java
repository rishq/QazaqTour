package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qzo extends a {
    public final Function1 a;
    public final pl1 b;

    public qzo(a4e a4eVar, Function1 function1, int i) {
        this.a = function1;
        pl1 pl1Var = new pl1((byte) 4);
        pl1Var.a(i, new mzo(function1, a4eVar));
        this.b = pl1Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.a
    public final pl1 b() {
        return this.b;
    }
}
