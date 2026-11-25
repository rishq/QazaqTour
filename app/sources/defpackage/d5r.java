package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d5r extends fz4 {
    public final c5r b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5r(egh eghVar) {
        super(eghVar);
        eghVar.getClass();
        this.b = new c5r(eghVar.getDescriptor());
    }

    @Override // defpackage.y1
    public final Object a(int i) {
        return i == -1 ? k() : j(i);
    }

    @Override // defpackage.y1
    public final int b(Object obj) {
        b5r b5rVar = (b5r) obj;
        b5rVar.getClass();
        return b5rVar.d();
    }

    @Override // defpackage.y1
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.y1, defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        xh8Var.getClass();
        return e(xh8Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.b;
    }

    @Override // defpackage.y1
    public final Object h(Object obj) {
        b5r b5rVar = (b5r) obj;
        b5rVar.getClass();
        return b5rVar.a();
    }

    @Override // defpackage.fz4
    public final void i(int i, Object obj, Object obj2) {
        ((b5r) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public b5r j(int i) {
        return new cg3(i);
    }

    public b5r k() {
        return new cg3();
    }

    public void l(bl5 bl5Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        bl5Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            bl5Var.j(this.b, i2, zArr[i2]);
        }
    }

    @Override // defpackage.fz4, defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        int iD = d(obj);
        c5r c5rVar = this.b;
        bl5 bl5VarT = taaVar.t(c5rVar, iD);
        l(bl5VarT, obj, iD);
        bl5VarT.a(c5rVar);
    }
}
