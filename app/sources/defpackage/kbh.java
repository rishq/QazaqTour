package defpackage;

import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kbh extends zkh {
    public static final /* synthetic */ dgh[] h = {new lkr(kbh.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0)};
    public gbh f;
    public final bcj g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbh(fcj fcjVar, hbh hbhVar) {
        super(fcjVar);
        hbhVar.getClass();
        this.g = new bcj(fcjVar, new y5h((Object) this, (Object) fcjVar, (byte) 3));
        int i = jbh.a[hbhVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                c(false);
            } else if (i == 3) {
                c(true);
            } else {
                k530.a();
                throw null;
            }
        }
    }

    public final qbh L() {
        return (qbh) bb20.V(this.g, h[0]);
    }

    @Override // defpackage.zkh
    public final su d() {
        return L();
    }

    @Override // defpackage.zkh
    public final Iterable m() {
        Iterable iterableM = super.m();
        aal aalVarL = l();
        aalVarL.getClass();
        return CollectionsKt.r0(new fbh(this.d, aalVarL), iterableM);
    }

    @Override // defpackage.zkh
    public final bfq q() {
        return L();
    }
}
