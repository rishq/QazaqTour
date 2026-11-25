package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i77 implements mf7 {
    public final hz0 b;
    public final io6 c;
    public final mj6 d;

    public i77(hz0 hz0Var, io6 io6Var, byte b) {
        hz0Var.getClass();
        io6Var.getClass();
        switch (b) {
            case 1:
                this.b = hz0Var;
                this.c = io6Var;
                this.d = al6.J(ln1.f());
                break;
            case 2:
                this.b = hz0Var;
                this.c = io6Var;
                this.d = al6.J(ln1.f());
                break;
            default:
                this.b = hz0Var;
                this.c = io6Var;
                this.d = al6.J(ln1.f());
                break;
        }
    }

    @Override // defpackage.mf7
    public void V4(h57 h57Var, Long l, boolean z) {
        h57Var.getClass();
        a(new ke7(this, h57Var, l, z));
    }

    public void a(Function0 function0) {
        ln1.f0(this.d, this.c, null, new mc5(function0, null, (byte) 1), 2);
    }

    public void b(sy0 sy0Var) {
        ln1.f0(this.d, this.c, null, new or(new bp5((Object) this, (Object) sy0Var, (byte) 12), null, (byte) 19), 2);
    }

    public void c(sy0 sy0Var) {
        a(new bp5((Object) this, (Object) sy0Var, (byte) 17));
    }

    public void d(n5u n5uVar) {
        eg0 eg0Var;
        n5uVar.getClass();
        if (n5uVar.equals(l5u.a)) {
            eg0Var = eg0.SplitRouteEvenSplit;
        } else if (n5uVar.equals(m5u.a)) {
            eg0Var = eg0.SplitRouteSuggested;
        } else {
            if (!n5uVar.equals(k5u.a)) {
                k530.a();
                return;
            }
            eg0Var = eg0.SplitRoutePrompted;
        }
        c(new yt7(eg0Var, null, null, null, 30));
    }
}
