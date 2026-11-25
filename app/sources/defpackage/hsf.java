package defpackage;

import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hsf extends bl20 {
    public final auf c;
    public final s9 d;
    public final dl e;
    public final xme f;
    public final e6x g;
    public final g1s h;
    public final m4w i;
    public final e1s j;
    public hrf k;
    public String l;

    public hsf(auf aufVar, s9 s9Var, dl dlVar, xme xmeVar) {
        aufVar.getClass();
        s9Var.getClass();
        this.c = aufVar;
        this.d = s9Var;
        this.e = dlVar;
        this.f = xmeVar;
        e6x e6xVarO = al6.O(jsf.a);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.i = m4wVarC;
        this.j = oo3.r(m4wVarC);
    }

    public final ksf B6() {
        Object value = this.g.getValue();
        if (value instanceof ksf) {
            return (ksf) value;
        }
        return null;
    }

    public final void C6(String str, ae0 ae0Var, boolean z, boolean z2) {
        String str2 = this.l;
        if (str2 == null ? false : str.equals(str2)) {
            return;
        }
        this.l = str;
        ln1.f0(a930.G(this), null, null, new gsf(this, str, z2, z, ae0Var, null), 3);
    }

    public final void D6(esf esfVar) {
        wu9 wu9VarA;
        boolean z;
        boolean zEquals = esfVar.equals(vrf.a);
        m4w m4wVar = this.i;
        if (zEquals) {
            m4wVar.a(nrf.a);
            return;
        }
        if (esfVar.equals(zrf.a)) {
            m4wVar.a(prf.a);
            return;
        }
        boolean zEquals2 = esfVar.equals(csf.a);
        e6x e6xVar = this.g;
        Continuation continuation = null;
        if (zEquals2) {
            ksf ksfVarB6 = B6();
            if (ksfVarB6 == null) {
                return;
            }
            e6xVar.m(null, ksf.a(ksfVarB6, false, cuf.a, 511));
            return;
        }
        if (esfVar.equals(wrf.a)) {
            ksf ksfVarB7 = B6();
            if (ksfVarB7 == null || ksfVarB7.g) {
                return;
            }
            e6xVar.m(null, ksf.a(ksfVarB7, true, null, 959));
            ln1.f0(a930.G(this), null, null, new c2f((Object) this, continuation, (byte) 12), 3);
            return;
        }
        boolean zEquals3 = esfVar.equals(dsf.a);
        s9 s9Var = this.d;
        if (zEquals3) {
            ksf ksfVarB8 = B6();
            if (ksfVarB8 != null) {
                if (ksfVarB8.g) {
                    ksfVarB8 = null;
                }
                if (ksfVarB8 == null) {
                    return;
                }
                e6xVar.m(null, ksf.a(ksfVarB8, true, null, 959));
                hrf hrfVar = this.k;
                if (hrfVar == null) {
                    Intrinsics.l("currentEvent");
                    throw null;
                }
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                w30 w30Var = ws10Var.t() ? new w30(ws10Var.p()) : null;
                List list = hrfVar.i;
                if ((list instanceof Collection) && list.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (w30.a(((euf) it.next()).a, w30Var)) {
                            z = true;
                        }
                    }
                    z = false;
                }
                ln1.f0(a930.G(this), null, null, new a47(z, this, hrfVar, ksfVarB8, null, (byte) 4), 3);
                return;
            }
            return;
        }
        boolean zEquals4 = esfVar.equals(asf.a);
        xme xmeVar = this.f;
        if (zEquals4) {
            if (B6() != null) {
                hrf hrfVar2 = this.k;
                if (hrfVar2 == null) {
                    Intrinsics.l("currentEvent");
                    throw null;
                }
                String str = hrfVar2.a;
                String strValueOf = String.valueOf(hrfVar2.d.a);
                ctf ctfVar = hrfVar2.c;
                xmeVar.A(new tqf(xme.i(ctfVar), str, Boolean.TRUE, strValueOf, xme.E(ctfVar)));
            }
            m4wVar.a(srf.a);
            return;
        }
        if (esfVar.equals(xrf.a)) {
            hrf hrfVar3 = this.k;
            if (hrfVar3 != null) {
                m4wVar.a(new orf(hrfVar3));
                return;
            } else {
                Intrinsics.l("currentEvent");
                throw null;
            }
        }
        boolean zEquals5 = esfVar.equals(urf.a);
        gtf gtfVar = gtf.a;
        if (zEquals5) {
            ksf ksfVarB9 = B6();
            if (ksfVarB9 == null) {
                return;
            }
            htf htfVar = ksfVarB9.b;
            if (htfVar instanceof dtf) {
                wu9VarA = ((dtf) htfVar).a();
            } else {
                if (!Intrinsics.f(htfVar, gtfVar)) {
                    k530.a();
                    return;
                }
                wu9VarA = null;
            }
            hrf hrfVar4 = this.k;
            if (hrfVar4 == null) {
                Intrinsics.l("currentEvent");
                throw null;
            }
            euf eufVar = hrfVar4.d;
            ws10 ws10Var2 = s9Var.a.k;
            ws10Var2.getClass();
            w30 w30Var2 = ws10Var2.t() ? new w30(ws10Var2.p()) : null;
            boolean zB = w30Var2 != null ? w30.b(w30Var2.a, eufVar.a) : false;
            String str2 = hrfVar4.a;
            String strValueOf2 = String.valueOf(eufVar.a);
            ctf ctfVar2 = hrfVar4.c;
            xmeVar.A(new uqf(xme.i(ctfVar2), str2, Boolean.valueOf(zB), strValueOf2, xme.E(ctfVar2)));
            hrf hrfVar5 = this.k;
            if (hrfVar5 != null) {
                m4wVar.a(new mrf(hrfVar5, wu9VarA));
                return;
            } else {
                Intrinsics.l("currentEvent");
                throw null;
            }
        }
        if (!esfVar.equals(bsf.a)) {
            if (!esfVar.equals(yrf.a)) {
                k530.a();
                return;
            }
            ksf ksfVarB10 = B6();
            if (ksfVarB10 == null || ksfVarB10.g) {
                return;
            }
            e6xVar.m(null, ksf.a(ksfVarB10, true, null, 959));
            ln1.f0(a930.G(this), null, null, new c2f(this, ksfVarB10, continuation, HttpConstants.CR), 3);
            return;
        }
        ksf ksfVarB11 = B6();
        if (ksfVarB11 == null) {
            return;
        }
        htf htfVar2 = ksfVarB11.b;
        if (htfVar2 instanceof ftf) {
            hrf hrfVar6 = this.k;
            if (hrfVar6 == null) {
                Intrinsics.l("currentEvent");
                throw null;
            }
            long j = ((ftf) htfVar2).a.a;
            xmeVar.A(new chz(ov0.HikeEvent, null, null, hrfVar6.a, null, null, null, null, null, null, String.valueOf(j), 1834973));
            m4wVar.a(new rrf(j));
            return;
        }
        if (htfVar2 instanceof etf) {
            etf etfVar = (etf) htfVar2;
            m4wVar.a(new qrf(etfVar.a, etfVar.b));
        } else {
            if (Intrinsics.f(htfVar2, gtfVar)) {
                return;
            }
            k530.a();
        }
    }

    public final void E6(hrf hrfVar, htf htfVar, duf dufVar) {
        boolean z;
        erf erfVar;
        erf erfVar2;
        this.k = hrfVar;
        ws10 ws10Var = this.d.a.k;
        ws10Var.getClass();
        w30 w30Var = ws10Var.t() ? new w30(ws10Var.p()) : null;
        List list = hrfVar.i;
        long j = hrfVar.d.a;
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (w30.a(((euf) it.next()).a, w30Var)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        String str = hrfVar.b;
        LocalDate localDate = hrfVar.e;
        LocalTime localTime = hrfVar.f;
        ZoneId zoneId = hrfVar.g;
        String str2 = hrfVar.h;
        String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
        List list3 = hrfVar.i;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            euf eufVar = (euf) it2.next();
            String strA = eufVar.a();
            long j2 = eufVar.a;
            Iterator it3 = it2;
            arrayList.add(new drf(strA, this.e.a(j2), w30.b(j2, j), w30.a(j2, w30Var) && !w30.b(j2, j)));
            it2 = it3;
        }
        tfg tfgVarC0 = isg.c0(arrayList);
        if (!(w30Var == null ? false : w30.b(w30Var.a, j))) {
            if (z) {
                erfVar = null;
            } else {
                erfVar2 = erf.Join;
            }
            this.g.m(null, new ksf(str, htfVar, localDate, localTime, zoneId, str3, false, tfgVarC0, erfVar, dufVar));
        }
        erfVar2 = erf.Share;
        erfVar = erfVar2;
        this.g.m(null, new ksf(str, htfVar, localDate, localTime, zoneId, str3, false, tfgVarC0, erfVar, dufVar));
    }

    public final void F6() {
        ksf ksfVarB6 = B6();
        if (ksfVarB6 == null) {
            return;
        }
        this.g.m(null, ksf.a(ksfVarB6, false, new buf(R.string.error_occurred_retry_later), 447));
    }
}
