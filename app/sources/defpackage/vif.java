package defpackage;

import android.view.KeyEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vif extends n7l implements ohh, vsq {
    public rf30 p;
    public wif q;
    public final ca6 r;
    public final a2 s;
    public final gp t;

    public vif(rf30 rf30Var, wif wifVar) {
        wifVar.getClass();
        this.p = rf30Var;
        this.q = wifVar;
        this.r = new ca6(this, (byte) 24);
        this.s = new a2(this, (byte) 6);
        this.t = new gp(this, (byte) 29);
    }

    @Override // defpackage.ohh
    public final boolean X(KeyEvent keyEvent) {
        keyEvent.getClass();
        return false;
    }

    public final void c1(rif rifVar) {
        long jH;
        vif vifVar = (vif) this.s.i;
        Continuation continuation = null;
        if (rifVar instanceof pif) {
            pif pifVar = (pif) rifVar;
            long j = pifVar.c;
            float f = pifVar.b;
            int i = tif.a[pifVar.a.ordinal()];
            if (i == 1) {
                ln1.f0(vifVar.Q0(), null, null, new uif(vifVar, f, j, null), 3);
                Unit unit = Unit.a;
                return;
            } else {
                if (i != 2) {
                    return;
                }
                ln1.f0(vifVar.Q0(), null, null, new uif(vifVar, 1.0f / f, j, null), 3);
                Unit unit2 = Unit.a;
                return;
            }
        }
        if ((rifVar instanceof nif) && ((Boolean) this.r.invoke()).booleanValue()) {
            nif nifVar = (nif) rifVar;
            float f2 = nifVar.b;
            int i2 = tif.b[nifVar.a.ordinal()];
            if (i2 == 1) {
                jH = isg.h(0.0f, f2);
            } else if (i2 == 2) {
                jH = isg.h(0.0f, -f2);
            } else if (i2 == 3) {
                jH = isg.h(f2, 0.0f);
            } else {
                if (i2 != 4) {
                    k530.a();
                    return;
                }
                jH = isg.h(-f2, 0.0f);
            }
            long j2 = jH;
            vif vifVar2 = (vif) this.t.i;
            ln1.f0(vifVar2.Q0(), null, null, new pa1(vifVar2, j2, continuation, (byte) 16), 3);
            Unit unit3 = Unit.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f9  */
    @Override // defpackage.ohh
    public final boolean i0(KeyEvent keyEvent) {
        rif pifVar;
        oif oifVar;
        boolean zIsCtrlPressed;
        boolean zIsCtrlPressed2;
        keyEvent.getClass();
        if (ta20.L(keyEvent) == 2) {
            elv elvVar = this.q.b;
            if (xgh.a(cd2.p(keyEvent.getKeyCode()), xgh.H)) {
                pifVar = new pif(qif.In);
            } else {
                if (xgh.a(cd2.p(keyEvent.getKeyCode()), xgh.j)) {
                    b1g.Companion.getClass();
                    int i = fn8.b[b1g.Android.ordinal()];
                    if (i == 1) {
                        zIsCtrlPressed2 = keyEvent.isCtrlPressed();
                    } else {
                        if (i != 2) {
                            k530.a();
                            return false;
                        }
                        zIsCtrlPressed2 = keyEvent.isMetaPressed();
                    }
                    if (zIsCtrlPressed2) {
                        pifVar = new pif(qif.In);
                    }
                }
                if (xgh.a(cd2.p(keyEvent.getKeyCode()), xgh.I)) {
                    pifVar = new pif(qif.Out);
                } else {
                    if (xgh.a(cd2.p(keyEvent.getKeyCode()), xgh.i)) {
                        b1g.Companion.getClass();
                        int i2 = fn8.b[b1g.Android.ordinal()];
                        if (i2 == 1) {
                            zIsCtrlPressed = keyEvent.isCtrlPressed();
                        } else {
                            if (i2 != 2) {
                                k530.a();
                                return false;
                            }
                            zIsCtrlPressed = keyEvent.isMetaPressed();
                        }
                        if (zIsCtrlPressed) {
                            pifVar = new pif(qif.Out);
                        }
                    }
                    long jP = cd2.p(keyEvent.getKeyCode());
                    pifVar = null;
                    if (xgh.a(jP, xgh.d)) {
                        oifVar = oif.Up;
                    } else if (xgh.a(jP, xgh.e)) {
                        oifVar = oif.Down;
                    } else if (xgh.a(jP, xgh.f)) {
                        oifVar = oif.Left;
                    } else {
                        oifVar = xgh.a(jP, xgh.g) ? oif.Right : null;
                    }
                    if ((oifVar == null ? -1 : fn8.a[oifVar.ordinal()]) != -1) {
                        pifVar = new nif(oifVar, 50.0f * (keyEvent.isAltPressed() ? 10.0f : 1.0f));
                    }
                }
            }
            if (pifVar != null) {
                c1(pifVar);
            }
            if (pifVar != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        long j2;
        msqVar.getClass();
        nsqVar.getClass();
        int i = msqVar.f;
        List list = msqVar.a;
        if (i == 6 && nsqVar == nsq.Main) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((ssq) list.get(i2)).b()) {
                    elv elvVar = this.q.b;
                    pif pifVar = null;
                    if ((msqVar.e & 2) != 0) {
                        long jI = 0;
                        z1o z1oVar = new z1o(0L);
                        int size2 = list.size();
                        int i3 = 0;
                        while (true) {
                            j2 = z1oVar.a;
                            if (i3 >= size2) {
                                break;
                            }
                            z1oVar = new z1o(z1o.i(j2, ((ssq) list.get(i3)).j));
                            i3++;
                        }
                        float fG = z1o.g(j2);
                        if (fG != 0.0f) {
                            qif qifVar = fG < 0.0f ? qif.In : qif.Out;
                            if (msqVar.f != 6) {
                                k530.f("Check failed.");
                                return;
                            }
                            int size3 = list.size();
                            float f = 0.0f;
                            for (int i4 = 0; i4 < size3; i4++) {
                                jI = z1o.i(jI, ((ssq) list.get(i4)).c);
                                f += 1.0f;
                            }
                            pifVar = new pif(qifVar, Math.abs(fG) * 1.2f, f == 0.0f ? 9205357640488583168L : z1o.c(jI, f));
                        }
                    }
                    if (pifVar != null) {
                        int size4 = list.size();
                        for (int i5 = 0; i5 < size4; i5++) {
                            ((ssq) list.get(i5)).a();
                        }
                        c1(pifVar);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // defpackage.vsq
    public final void m0() {
    }
}
