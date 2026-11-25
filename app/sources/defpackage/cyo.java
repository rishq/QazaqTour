package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cyo extends a5 {
    public final m7i g;
    public final iyo h;
    public final skd i;
    public final y72 j;
    public final mtk k;

    public cyo(m7i m7iVar, zvz zvzVar, iyo iyoVar, skd skdVar) {
        m7iVar.getClass();
        this.g = m7iVar;
        this.h = iyoVar;
        this.i = skdVar;
        y72 y72Var = new y72(zvzVar, new yuf(this, (byte) 11));
        this.j = y72Var;
        this.k = l3j.J(p9q.r(y72Var.j, vbh.B(m7iVar).c, 2), new ixn(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0014, code lost:
    
        if ((r2 instanceof defpackage.z0j) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean D(defpackage.c1j r2) {
        /*
            r0 = 0
            if (r2 == 0) goto L17
            boolean r1 = r2 instanceof defpackage.a1j
            if (r1 == 0) goto Ld
            boolean r2 = r2.a
            if (r2 != 0) goto L16
            r2 = 1
            return r2
        Ld:
            boolean r1 = r2 instanceof defpackage.b1j
            if (r1 == 0) goto L12
            goto L16
        L12:
            boolean r2 = r2 instanceof defpackage.z0j
            if (r2 == 0) goto L17
        L16:
            return r0
        L17:
            defpackage.k530.a()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cyo.D(c1j):boolean");
    }

    @Override // defpackage.a5
    public final void A(p0p p0pVar) {
        p0pVar.getClass();
        y72 y72Var = this.j;
        y72Var.getClass();
        m7i m7iVar = this.g;
        m7iVar.getClass();
        ln1.f0(vbh.B(m7iVar), null, null, new x72((Object) y72Var, y72Var.i.incrementAndGet(), (Object) p0pVar, (Continuation) null, (byte) 0), 3);
    }

    @Override // defpackage.a5
    public final void B() {
        this.j.h.e();
    }

    @Override // defpackage.a5
    public final void C() {
        this.j.h.f();
    }

    @Override // defpackage.d8v, defpackage.t7f
    public final ub3 getItem(int i) {
        Object value;
        Object value2;
        Object value3;
        int iN = n();
        int i2 = 0;
        int i3 = 0;
        while (i2 < iN) {
            t7f t7fVarM = m(i2);
            t7fVarM.getClass();
            int iA = t7fVarM.a() + i3;
            if (iA > i) {
                y72 y72Var = this.j;
                e6x e6xVar = y72Var.e;
                do {
                    try {
                        value2 = e6xVar.getValue();
                        ((Boolean) value2).getClass();
                    } catch (Throwable th) {
                        do {
                            value = e6xVar.getValue();
                            ((Boolean) value).getClass();
                        } while (!e6xVar.k(value, Boolean.FALSE));
                        throw th;
                    }
                } while (!e6xVar.k(value2, Boolean.TRUE));
                y72Var.f = i2;
                lwo lwoVar = (lwo) y72Var.g.get();
                if (lwoVar != null) {
                    uwm.p(lwoVar, i2);
                } else {
                    y72Var.h.b(i2);
                }
                do {
                    value3 = e6xVar.getValue();
                    ((Boolean) value3).getClass();
                } while (!e6xVar.k(value3, Boolean.FALSE));
                ub3 item = t7fVarM.getItem(i - i3);
                item.getClass();
                return item;
            }
            i2++;
            i3 = iA;
        }
        wg3.m(fbu.e(i, a(), "Wanted item at ", " but there are only ", " items"));
        return null;
    }

    @Override // defpackage.a5
    public final mtk y() {
        return this.k;
    }

    @Override // defpackage.a5
    public final void z(p0p p0pVar) {
        p0pVar.getClass();
        ln1.f0(vbh.B(this.g), null, null, new ibd(this, p0pVar, null, (byte) 22), 3);
    }
}
