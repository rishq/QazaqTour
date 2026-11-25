package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fwh implements wyh {
    public final Function1 a;
    public final Function2 b;
    public final Function1 c;
    public final gh5 d;

    public fwh(Function1 function1, Function2 function2, Function1 function3, gh5 gh5Var) {
        this.a = function1;
        this.b = function2;
        this.c = function3;
        this.d = gh5Var;
    }

    @Override // defpackage.wyh
    public final Function1 getKey() {
        return this.a;
    }

    @Override // defpackage.wyh
    public final Function1 getType() {
        return this.c;
    }
}
