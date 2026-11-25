package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mzo implements wyh {
    public final Function1 a;
    public final a4e b;

    public mzo(Function1 function1, a4e a4eVar) {
        this.a = function1;
        this.b = a4eVar;
    }

    @Override // defpackage.wyh
    public final Function1 getKey() {
        return this.a;
    }
}
