package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zp implements o24 {
    public final o24 b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zp(o24 o24Var, s3x s3xVar) {
        this(o24Var, (byte) 0);
        this.c = (byte) 1;
        this.d = s3xVar;
    }

    @Override // defpackage.o24
    public final void a(lq5 lq5Var) {
        this.b.a(lq5Var);
    }

    @Override // defpackage.o24
    public final void b(int i) {
        this.b.b(i);
    }

    @Override // defpackage.o24
    public final void c(cbg cbgVar) {
        this.b.c(cbgVar);
    }

    @Override // defpackage.o24
    public final void d(aqv aqvVar) {
        this.b.d(aqvVar);
    }

    @Override // defpackage.o24
    public final lq5 e() {
        return this.b.e();
    }

    @Override // defpackage.o24
    public final void f() {
        this.b.f();
    }

    @Override // defpackage.o24
    public lpi g(ArrayList arrayList, int i, int i2) {
        byte b = this.c;
        o24 o24Var = this.b;
        switch (b) {
            case 1:
                oo3.w("Only support one capture config.", arrayList.size() == 1);
                lpi lpiVarJ = o24Var.j(i);
                return new wgi(new ArrayList(Collections.singletonList(k4q.c0(k4q.c0(k4q.c0(u5e.a(lpiVarJ), new v5e(lpiVarJ, (byte) 2), pg9.b()), new kty((Object) this, (Object) arrayList, (byte) 11), pg9.b()), new v5e(lpiVarJ, (byte) 3), pg9.b()))), true, pg9.b());
            default:
                return o24Var.g(arrayList, i, i2);
        }
    }

    @Override // defpackage.o24
    public final void h() {
        this.b.h();
    }

    @Override // defpackage.o24
    public lpi i(emd emdVar) {
        switch (this.c) {
            case 0:
                return ((o24) this.d).i(emdVar);
            default:
                return this.b.i(emdVar);
        }
    }

    @Override // defpackage.o24
    public final lpi j(int i) {
        return this.b.j(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zp(o24 o24Var) {
        this(o24Var, (byte) 0);
        this.c = (byte) 0;
        this.d = o24Var;
    }

    public zp(o24 o24Var, byte b) {
        this.b = o24Var;
    }
}
