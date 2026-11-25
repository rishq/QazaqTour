package defpackage;

import kotlin.coroutines.f;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zo1 implements ho8 {
    public final yn10 b;
    public final mj6 c;

    public zo1(yn10 yn10Var) {
        yn10Var.getClass();
        this.b = yn10Var;
        yrx yrxVarF = ln1.f();
        pi9 pi9Var = pi9.a;
        this.c = al6.J(f.d(yrxVarF, yn8.b));
    }

    @Override // defpackage.ho8
    public final void h6(l8i l8iVar) {
        l8iVar.getClass();
        ln1.f0(this.c, null, null, new yo1(this, null, (byte) 1), 3);
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        l8iVar.getClass();
        ln1.f0(this.c, null, null, new yo1(this, null, (byte) 0), 3);
    }
}
