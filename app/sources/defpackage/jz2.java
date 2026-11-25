package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jz2 extends n7l implements suh, xr9, zhv, vsq, v7l, v3p, euh, w0f, tld, tmd, xmd, aro, ln3 {
    public m7l p;

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        return ((quh) m7lVar).c(new qzg(ckjVar, ckjVar.getLayoutDirection()), new xn8(znkVar, yok.Min, zok.Height, (byte) 1), e96.b(0, i, 0, 0, 13)).d();
    }

    @Override // defpackage.vsq
    public final void B() {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        ((atq) m7lVar).e.getClass();
    }

    @Override // defpackage.v7l
    public final ofj F() {
        return ofj.m;
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        return ((quh) m7lVar).c(new qzg(ckjVar, ckjVar.getLayoutDirection()), new xn8(znkVar, yok.Max, zok.Height, (byte) 1), e96.b(0, i, 0, 0, 13)).d();
    }

    @Override // defpackage.w0f
    public final void J(w4n w4nVar) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        ((v7w) ((f5o) m7lVar)).g(w4nVar);
    }

    @Override // defpackage.vsq
    public final boolean K0() {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        ((atq) m7lVar).e.getClass();
        return true;
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        return ((quh) m7lVar).c(new qzg(ckjVar, ckjVar.getLayoutDirection()), new xn8(znkVar, yok.Min, zok.Width, (byte) 1), e96.b(0, 0, 0, i, 7)).getWidth();
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        whv whvVarJ = ((xhv) m7lVar).j();
        mivVar.getClass();
        whv whvVar = (whv) mivVar;
        nhl nhlVar = whvVar.b;
        if (whvVarJ.d) {
            whvVar.d = true;
        }
        if (whvVarJ.e) {
            whvVar.e = true;
        }
        nhl nhlVar2 = whvVarJ.b;
        Object[] objArr = nhlVar2.b;
        Object[] objArr2 = nhlVar2.c;
        long[] jArr = nhlVar2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        liv livVar = (liv) obj;
                        if (!nhlVar.b(livVar)) {
                            nhlVar.l(livVar, obj2);
                        } else if (obj2 instanceof j7) {
                            Object objG = nhlVar.g(livVar);
                            objG.getClass();
                            j7 j7Var = (j7) objG;
                            String str = j7Var.a;
                            if (str == null) {
                                str = ((j7) obj2).a;
                            }
                            b4e b4eVar = j7Var.b;
                            if (b4eVar == null) {
                                b4eVar = ((j7) obj2).b;
                            }
                            nhlVar.l(livVar, new j7(str, b4eVar));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.n7l
    public final void U0() {
        c1(true);
    }

    @Override // defpackage.n7l
    public final void V0() {
        if (!this.o) {
            gmg.b("unInitializeModifier called on unattached node");
        }
        if ((this.d & 8) != 0) {
            ((a41) ln1.z0(this)).A();
        }
    }

    @Override // defpackage.ln3
    public final j39 b() {
        return ln1.y0(this).z;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        return ((quh) m7lVar).c(ookVar, znkVar, j);
    }

    public final void c1(boolean z) {
        if (!this.o) {
            gmg.b("initializeModifier called on unattached node");
        }
        m7l m7lVar = this.p;
        if ((this.d & 4) != 0 && !z) {
            ln1.w0(this, 2).p1();
        }
        if ((this.d & 2) != 0) {
            h9y h9yVar = (h9y) ln1.y0(this).G.f;
            h9yVar.getClass();
            if (h9yVar.p) {
                w4n w4nVar = this.i;
                w4nVar.getClass();
                ((uuh) w4nVar).L1(this);
                zqo zqoVar = w4nVar.M;
                if (zqoVar != null) {
                    ((p4f) zqoVar).f();
                }
            }
            if (!z) {
                ln1.w0(this, 2).p1();
                ln1.y0(this).F();
            }
        }
        if (m7lVar instanceof fxs) {
            ((fxs) m7lVar).e(ln1.y0(this));
        }
        if ((this.d & 256) != 0 && (m7lVar instanceof f5o)) {
            h9y h9yVar2 = (h9y) ln1.y0(this).G.f;
            h9yVar2.getClass();
            if (h9yVar2.p) {
                ln1.y0(this).F();
            }
        }
        int i = this.d;
        if ((i & 16) != 0 && (m7lVar instanceof atq)) {
            ((atq) m7lVar).e.b = this.i;
        }
        if ((i & 8) != 0) {
            ((a41) ln1.z0(this)).A();
        }
    }

    @Override // defpackage.wt8
    public final void d() {
        if (this.p instanceof atq) {
            m0();
        }
    }

    @Override // defpackage.ln3
    public final long e() {
        return bb20.K0(ln1.w0(this, 128).d);
    }

    @Override // defpackage.aro
    public final boolean e0() {
        return this.o;
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        ((wr9) m7lVar).f(dvhVar);
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        return ((quh) m7lVar).c(new qzg(ckjVar, ckjVar.getLayoutDirection()), new xn8(znkVar, yok.Max, zok.Width, (byte) 1), e96.b(0, 0, 0, i, 7)).getWidth();
    }

    @Override // defpackage.ln3
    public final huh getLayoutDirection() {
        return ln1.y0(this).A;
    }

    @Override // defpackage.vsq
    public final void m0() {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        q3y q3yVar = ((atq) m7lVar).e;
        ysq ysqVar = (ysq) q3yVar.c;
        atq atqVar = (atq) q3yVar.e;
        if (ysqVar == ysq.Dispatching) {
            t2j.O(SystemClock.uptimeMillis(), new zsq(atqVar, (byte) 0));
            q3yVar.c = ysq.Unknown;
            atqVar.d = false;
            q3yVar.d = null;
        }
    }

    @Override // defpackage.xr9
    public final void n0() {
        hzg.y(this);
    }

    @Override // defpackage.v3p
    public final Object r(j39 j39Var, Object obj) {
        m7l m7lVar = this.p;
        m7lVar.getClass();
        return ((u3p) m7lVar).h();
    }

    @Override // defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        m7l m7lVar = this.p;
        m7lVar.getClass();
        q3y q3yVar = ((atq) m7lVar).e;
        atq atqVar = (atq) q3yVar.e;
        List list = msqVar.a;
        List list2 = list;
        int size = list2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            ssq ssqVar = (ssq) list.get(i);
            if (a930.s(ssqVar) || a930.u(ssqVar)) {
                z = false;
                break;
            }
            i++;
        }
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                z2 = true;
                break;
            } else {
                if (((ssq) list.get(i2)).b()) {
                    z2 = false;
                    break;
                }
                i2++;
            }
        }
        if (atqVar.d) {
            z3 = true;
            break;
        }
        int size3 = list2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                if (!z2) {
                    z3 = false;
                    break;
                }
                break;
            } else {
                ssq ssqVar2 = (ssq) list.get(i3);
                if (!a930.s(ssqVar2) && !a930.u(ssqVar2)) {
                    i3++;
                }
            }
            z3 = true;
            break;
        }
        if (((ysq) q3yVar.c) != ysq.NotDispatching) {
            if (nsqVar == nsq.Initial && z3) {
                q3yVar.d = msqVar;
                q3yVar.A(msqVar, !z || atqVar.d);
            }
            if (nsqVar == nsq.Main && z && msqVar == ((msq) q3yVar.d) && atqVar.d) {
                int size4 = list2.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((ssq) list.get(i4)).a();
                }
            }
            if (nsqVar == nsq.Final && !z3 && msqVar != ((msq) q3yVar.d)) {
                q3yVar.A(msqVar, true);
            }
        }
        if (nsqVar == nsq.Final) {
            int size5 = list2.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    q3yVar.c = ysq.Unknown;
                    ((atq) q3yVar.e).d = false;
                    q3yVar.d = null;
                    break;
                } else if (!a930.u((ssq) list.get(i5))) {
                    break;
                } else {
                    i5++;
                }
            }
            if (msqVar == ((msq) q3yVar.d) && z) {
                int size6 = list2.size();
                for (int i6 = 0; i6 < size6; i6++) {
                    if (((ssq) list.get(i6)).b()) {
                        if (atqVar.d) {
                            break;
                        }
                        q3yVar.H(msqVar);
                        return;
                    }
                }
                int size7 = list2.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    ((ssq) list.get(i7)).a();
                }
            }
        }
    }

    public final String toString() {
        return this.p.toString();
    }

    @Override // defpackage.tmd
    public final void w(pmd pmdVar) {
        m7l m7lVar = this.p;
        gmg.b("applyFocusProperties called on wrong node");
        fbu.u(m7lVar);
        throw null;
    }

    @Override // defpackage.tld
    public final void x(and andVar) {
        m7l m7lVar = this.p;
        gmg.b("onFocusEvent called on wrong node");
        fbu.u(m7lVar);
        throw null;
    }

    @Override // defpackage.euh, defpackage.sok
    public final void a(long j) {
    }

    @Override // defpackage.euh
    public final void a0(guh guhVar) {
    }
}
