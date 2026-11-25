package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class odt implements ej4 {
    public final Function1 a;
    public final String b;

    public odt(String str, Function1 function1) {
        this.a = function1;
        this.b = "must return ".concat(str);
    }

    @Override // defpackage.ej4
    public final /* bridge */ String a(n6h n6hVar) {
        return zi3.J(this, n6hVar);
    }

    @Override // defpackage.ej4
    public final boolean b(n6h n6hVar) {
        vmh vmhVar = n6hVar.i;
        int i = y69.a;
        z9l z9lVarC = w69.c(n6hVar);
        z9lVarC.getClass();
        return Intrinsics.f(vmhVar, this.a.invoke(z9lVarC.d()));
    }

    @Override // defpackage.ej4
    public final String getDescription() {
        return this.b;
    }
}
