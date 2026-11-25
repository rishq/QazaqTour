package defpackage;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fbh implements en4 {
    public static final ckl g;
    public static final jn4 h;
    public final z9l a;
    public final Function1 b;
    public final bcj c;
    public static final /* synthetic */ dgh[] e = {new lkr(fbh.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0)};
    public static final pk5 d = new pk5((byte) 12);
    public static final evd f = k2x.k;

    static {
        fvd fvdVar = j2x.c;
        g = fvdVar.g();
        h = oie.L(fvdVar.i());
    }

    public fbh(fcj fcjVar, aal aalVar) {
        x4h x4hVar = x4h.e;
        aalVar.getClass();
        this.a = aalVar;
        this.b = x4hVar;
        this.c = new bcj(fcjVar, new y5h((Object) this, (Object) fcjVar, (byte) 2));
    }

    @Override // defpackage.en4
    public final x9l a(jn4 jn4Var) {
        jn4Var.getClass();
        if (!jn4Var.equals(h)) {
            return null;
        }
        return (fn4) bb20.V(this.c, e[0]);
    }

    @Override // defpackage.en4
    public final Collection b(evd evdVar) {
        evdVar.getClass();
        if (!evdVar.equals(f)) {
            return jaa.b;
        }
        return luv.b((fn4) bb20.V(this.c, e[0]));
    }

    @Override // defpackage.en4
    public final boolean c(evd evdVar, ckl cklVar) {
        evdVar.getClass();
        cklVar.getClass();
        return Intrinsics.f(cklVar, g) && Intrinsics.f(evdVar, f);
    }
}
