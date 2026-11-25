package defpackage;

import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class br4 extends wa30 {
    public final ArrayList l;
    public final tuy m;
    public final aqk n;
    public ar4 o;
    public ClippingMediaSource$IllegalClippingException p;
    public long q;
    public long r;

    public br4(wgw wgwVar) {
        super((d53) wgwVar.d);
        this.n = new aqk((s5d) wgwVar.e);
        this.l = new ArrayList();
        this.m = new tuy();
    }

    public final void A(avy avyVar) {
        long j;
        long j2;
        tuy tuyVar = this.m;
        avyVar.n(0, tuyVar);
        long j3 = tuyVar.o;
        ArrayList arrayList = this.l;
        boolean zIsEmpty = arrayList.isEmpty();
        aqk aqkVar = this.n;
        if (zIsEmpty || this.o == null) {
            aqkVar.getClass();
            long j4 = aqkVar.a;
            this.q = j3;
            this.r = j4 != Long.MIN_VALUE ? j3 + j4 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zq4 zq4Var = (zq4) arrayList.get(i);
                long j5 = this.q;
                long j6 = this.r;
                zq4Var.i = j5;
                zq4Var.j = j6;
            }
            j = 0;
            j2 = j4;
        } else {
            aqkVar.getClass();
            long j7 = this.q - j3;
            long j8 = this.r;
            j2 = j8 != Long.MIN_VALUE ? j8 - j3 : Long.MIN_VALUE;
            j = j7;
        }
        try {
            aqkVar.getClass();
            ar4 ar4Var = new ar4(avyVar, j, j2);
            this.o = ar4Var;
            l(ar4Var);
        } catch (ClippingMediaSource$IllegalClippingException e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((zq4) arrayList.get(i2)).k = this.p;
            }
        }
    }

    @Override // defpackage.d53
    public final uqk a(ark arkVar, mq50 mq50Var, long j) {
        uqk uqkVarA = this.k.a(arkVar, mq50Var, j);
        this.n.getClass();
        zq4 zq4Var = new zq4(uqkVarA, true, this.q, this.r, 0);
        this.l.add(zq4Var);
        return zq4Var;
    }

    @Override // defpackage.jl5, defpackage.d53
    public final void i() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.p;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        super.i();
    }

    @Override // defpackage.d53
    public final void m(uqk uqkVar) {
        ArrayList arrayList = this.l;
        ln1.F(arrayList.remove(uqkVar));
        this.k.m(((zq4) uqkVar).b);
        if (arrayList.isEmpty()) {
            this.n.getClass();
            ar4 ar4Var = this.o;
            ar4Var.getClass();
            A(ar4Var.b);
        }
    }

    @Override // defpackage.jl5, defpackage.d53
    public final void o() {
        super.o();
        this.p = null;
        this.o = null;
    }

    @Override // defpackage.d53
    public final void r(hqk hqkVar) {
        this.k.r(hqkVar);
    }

    @Override // defpackage.wa30
    public final void y(avy avyVar) {
        if (this.p != null) {
            return;
        }
        A(avyVar);
    }
}
