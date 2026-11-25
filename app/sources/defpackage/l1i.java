package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l1i extends fh8 implements eh8 {
    public static final /* synthetic */ dgh[] j = {new lkr(l1i.class, "fragments", "getFragments()Ljava/util/List;", 0), new lkr(l1i.class, "empty", "getEmpty()Z", 0)};
    public final aal e;
    public final evd f;
    public final bcj g;
    public final bcj h;
    public final s1i i;

    /* JADX WARN: Illegal instructions before constructor call */
    public l1i(aal aalVar, evd evdVar, fcj fcjVar) {
        fcjVar.getClass();
        yg1 yg1Var = ofj.d;
        fvd fvdVar = evdVar.a;
        super(yg1Var, fvdVar.c() ? fvd.e : fvdVar.g());
        this.e = aalVar;
        this.f = evdVar;
        this.g = new bcj(fcjVar, new k1i(this, (byte) 0));
        this.h = new bcj(fcjVar, new k1i(this, (byte) 1));
        this.i = new s1i(fcjVar, new k1i(this, (byte) 2));
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.u(this, obj);
    }

    public final boolean equals(Object obj) {
        l1i l1iVar = obj instanceof l1i ? (l1i) obj : null;
        if (l1iVar == null) {
            return false;
        }
        return Intrinsics.f(this.f, l1iVar.f) && Intrinsics.f(this.e, l1iVar.e);
    }

    @Override // defpackage.eh8
    public final eh8 h() {
        evd evdVar = this.f;
        if (evdVar.a.c()) {
            return null;
        }
        return this.e.I(evdVar.b());
    }

    public final int hashCode() {
        return this.f.hashCode() + (this.e.hashCode() * 31);
    }
}
