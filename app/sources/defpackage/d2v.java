package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d2v implements i2v {
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ uhl c;

    public d2v(Function1 function1, uhl uhlVar) {
        this.b = function1;
        this.c = uhlVar;
    }

    @Override // defpackage.i2v
    public final void M1() {
        this.b.invoke("");
    }

    @Override // defpackage.i2v
    public final void T(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    @Override // defpackage.i2v
    public final void z0() {
        this.b.invoke("");
    }

    @Override // defpackage.i2v
    public final void z2(String str) {
        this.b.invoke(str);
    }

    @Override // defpackage.i2v
    public final void C5() {
    }
}
