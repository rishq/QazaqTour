package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class esy extends fua {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esy(gua guaVar, String... strArr) {
        super(guaVar, (String[]) Arrays.copyOf(strArr, strArr.length));
        guaVar.getClass();
    }

    @Override // defpackage.fua, defpackage.kuk
    public final Set a() {
        throw new IllegalStateException();
    }

    @Override // defpackage.fua, defpackage.kuk
    public final /* bridge */ /* synthetic */ Collection b(ckl cklVar, y3n y3nVar) {
        b(cklVar, y3nVar);
        throw null;
    }

    @Override // defpackage.fua, defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        throw new IllegalStateException(this.b + ", required name: " + cklVar);
    }

    @Override // defpackage.fua, defpackage.kuk
    public final /* bridge */ /* synthetic */ Collection d(ckl cklVar, y3n y3nVar) {
        d(cklVar, y3nVar);
        throw null;
    }

    @Override // defpackage.fua, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        throw new IllegalStateException(this.b);
    }

    @Override // defpackage.fua, defpackage.kuk
    public final Set f() {
        throw new IllegalStateException();
    }

    @Override // defpackage.fua, defpackage.kuk
    public final Set g() {
        throw new IllegalStateException();
    }

    @Override // defpackage.fua
    /* JADX INFO: renamed from: h */
    public final Set b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        throw new IllegalStateException(this.b + ", required name: " + cklVar);
    }

    @Override // defpackage.fua
    /* JADX INFO: renamed from: i */
    public final Set d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        throw new IllegalStateException(this.b + ", required name: " + cklVar);
    }

    @Override // defpackage.fua
    public final String toString() {
        return u.o(new StringBuilder("ThrowingScope{"), this.b, CoreConstants.CURLY_RIGHT);
    }
}
