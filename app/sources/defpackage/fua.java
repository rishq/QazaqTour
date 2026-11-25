package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class fua implements kuk {
    public final String b;

    public fua(gua guaVar, String... strArr) {
        guaVar.getClass();
        String debugMessage = guaVar.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.b = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // defpackage.kuk
    public Set a() {
        return jaa.b;
    }

    @Override // defpackage.kuk
    public do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return new bta(ckl.g(String.format(pta.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{cklVar}, 1))));
    }

    @Override // defpackage.kuk
    public Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return y9a.b;
    }

    @Override // defpackage.kuk
    public Set f() {
        return jaa.b;
    }

    @Override // defpackage.kuk
    public Set g() {
        return jaa.b;
    }

    @Override // defpackage.kuk
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return luv.b(new qta(oua.c));
    }

    @Override // defpackage.kuk
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        oua ouaVar = oua.a;
        return oua.f;
    }

    public String toString() {
        return u.o(new StringBuilder("ErrorScope{"), this.b, CoreConstants.CURLY_RIGHT);
    }
}
