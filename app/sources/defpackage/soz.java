package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class soz implements i2v {
    public final /* synthetic */ Function1 b;

    public soz(Function1 function1) {
        this.b = function1;
    }

    @Override // defpackage.i2v
    public final void C5() {
        this.b.invoke(wrz.a);
    }

    @Override // defpackage.i2v
    public final void M1() {
        this.b.invoke(xrz.a);
    }

    @Override // defpackage.i2v
    public final void T(boolean z) {
        this.b.invoke(new yrz(z));
    }

    @Override // defpackage.i2v
    public final void z0() {
        zrz zrzVar = new zrz("");
        Function1 function1 = this.b;
        function1.invoke(zrzVar);
        function1.invoke(wrz.a);
    }

    @Override // defpackage.i2v
    public final void z2(String str) {
        this.b.invoke(new zrz(str));
    }
}
