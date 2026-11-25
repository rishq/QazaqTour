package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tcz {
    public final hz0 a;
    public final s9 b;
    public final ofy c;
    public final mpd d;
    public final wvh e;
    public boolean f;

    public tcz(hz0 hz0Var, s9 s9Var, ofy ofyVar, mpd mpdVar, wvh wvhVar) {
        hz0Var.getClass();
        s9Var.getClass();
        ofyVar.getClass();
        wvhVar.getClass();
        this.a = hz0Var;
        this.b = s9Var;
        this.c = ofyVar;
        this.d = mpdVar;
        this.e = wvhVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:61:0x016d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0170  */
    /* JADX WARN: Code duplicated, block: B:64:0x0173  */
    /* JADX WARN: Code duplicated, block: B:65:0x0176  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(b40.c cVar, v30 v30Var, xcm xcmVar, yk6 yk6Var) {
        rcz rczVar;
        Long l;
        Double d;
        Long l2;
        pqe pqeVar;
        Object objK0;
        Long l3;
        cv9 cv9Var;
        wu9 wu9Var;
        Long l4;
        wu9 wu9Var2;
        Long l5;
        Double d2;
        Double dValueOf;
        boolean z;
        Long l6;
        sl0 sl0Var;
        xcm xcmVar2 = xcmVar;
        if (yk6Var instanceof rcz) {
            rczVar = (rcz) yk6Var;
            int i = rczVar.m;
            if ((i & Level.ALL_INT) != 0) {
                rczVar.m = i - Level.ALL_INT;
            } else {
                rczVar = new rcz(this, yk6Var);
            }
        } else {
            rczVar = new rcz(this, yk6Var);
        }
        Object obj = rczVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rczVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            ws10 ws10Var = this.b.a.k;
            ws10Var.getClass();
            Long l7 = xcmVar2.i;
            boolean zR = ws10Var.r(l7 != null ? l7.longValue() : 0L);
            v6u v6uVar = xcmVar2.n;
            if (v6uVar != null) {
                l = new Long(v6uVar.a);
                if (!xcmVar2.n.c || !zR) {
                    l = null;
                }
            } else {
                l = null;
            }
            Double d3 = new Double(xcmVar2.f.a);
            n3l n3lVar = xcmVar2.g;
            Double d4 = n3lVar != null ? new Double(n3lVar.a) : null;
            if (d4 != null) {
                double dDoubleValue = d4.doubleValue();
                double dDoubleValue2 = d3.doubleValue();
                if (dDoubleValue <= 0.0d || !xcmVar2.o) {
                    d = null;
                } else {
                    d = new Double(dDoubleValue2 / dDoubleValue);
                }
            } else {
                d = null;
            }
            if (cVar != null) {
                cVar.m35unboximpl();
                sqe sqeVar = (sqe) this.e.get();
                long jM35unboximpl = cVar.m35unboximpl();
                rczVar.h = xcmVar2;
                rczVar.i = l;
                rczVar.j = d;
                rczVar.m = 1;
                objK0 = ln1.K0(sqeVar.b, new qqe(sqeVar, jM35unboximpl, v30Var, null), rczVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                l3 = l;
            } else {
                l2 = l;
                pqeVar = null;
            }
            Double d5 = d;
            wu9 wu9Var3 = xcmVar2.c;
            onw onwVar = xcmVar2.k;
            long j = wu9Var3.b;
            cv9Var = cv9.SECONDS;
            Long l8 = new Long(wu9.q(j, cv9Var));
            Long l9 = new Long(wu9.q(xcmVar2.b.b, cv9Var));
            wu9Var = xcmVar2.d;
            if (wu9Var != null) {
                l4 = new Long(wu9.q(wu9Var.b, cv9Var));
            } else {
                l4 = null;
            }
            wu9Var2 = xcmVar2.e;
            if (wu9Var2 != null) {
                l5 = new Long(wu9.q(wu9Var2.b, cv9Var));
            } else {
                l5 = null;
            }
            Long l10 = xcmVar2.a;
            cm0 cm0VarR = s7j.R(xcmVar2.m);
            ed0 ed0Var = xcmVar2.l;
            Double d6 = new Double(n3l.j(xcmVar2.f.a));
            Double d7 = new Double(n3l.h(xcmVar2.h.a));
            String str = onwVar.a;
            Double d8 = onwVar.e;
            d2 = onwVar.b;
            Integer num = onwVar.c;
            if (d2 != null || num == null) {
                dValueOf = null;
            } else {
                int iIntValue = num.intValue();
                double dDoubleValue3 = d2.doubleValue();
                if (iIntValue != 0) {
                    dValueOf = Double.valueOf(dDoubleValue3 / ((double) iIntValue));
                } else {
                    dValueOf = null;
                }
            }
            long j2 = onwVar.d;
            String str2 = xcmVar2.j;
            if (pqeVar != null) {
                z = pqeVar.a;
            } else {
                z = false;
            }
            if (pqeVar != null) {
                l6 = pqeVar.b;
            } else {
                l6 = null;
            }
            if (pqeVar != null) {
                sl0Var = pqeVar.c;
            } else {
                sl0Var = null;
            }
            this.a.b(new wcm(ed0Var, dValueOf, l2, d6, l6, l8, l9, Boolean.valueOf(z), sl0Var, l4, cm0VarR, str2, new Long(j2), d5, d8, str, l5, d7, l10));
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Double d9 = rczVar.j;
        l3 = rczVar.i;
        xcm xcmVar3 = rczVar.h;
        hzg.W(obj);
        d = d9;
        xcmVar2 = xcmVar3;
        objK0 = obj;
        pqeVar = (pqe) objK0;
        l2 = l3;
        Double d10 = d;
        wu9 wu9Var4 = xcmVar2.c;
        onw onwVar2 = xcmVar2.k;
        long j3 = wu9Var4.b;
        cv9Var = cv9.SECONDS;
        Long l11 = new Long(wu9.q(j3, cv9Var));
        Long l12 = new Long(wu9.q(xcmVar2.b.b, cv9Var));
        wu9Var = xcmVar2.d;
        if (wu9Var != null) {
            l4 = new Long(wu9.q(wu9Var.b, cv9Var));
        } else {
            l4 = null;
        }
        wu9Var2 = xcmVar2.e;
        if (wu9Var2 != null) {
            l5 = new Long(wu9.q(wu9Var2.b, cv9Var));
        } else {
            l5 = null;
        }
        Long l13 = xcmVar2.a;
        cm0 cm0VarR2 = s7j.R(xcmVar2.m);
        ed0 ed0Var2 = xcmVar2.l;
        Double d11 = new Double(n3l.j(xcmVar2.f.a));
        Double d12 = new Double(n3l.h(xcmVar2.h.a));
        String str3 = onwVar2.a;
        Double d13 = onwVar2.e;
        d2 = onwVar2.b;
        Integer num2 = onwVar2.c;
        if (d2 != null) {
            dValueOf = null;
        } else {
            dValueOf = null;
        }
        long j4 = onwVar2.d;
        String str4 = xcmVar2.j;
        if (pqeVar != null) {
            z = pqeVar.a;
        } else {
            z = false;
        }
        if (pqeVar != null) {
            l6 = pqeVar.b;
        } else {
            l6 = null;
        }
        if (pqeVar != null) {
            sl0Var = pqeVar.c;
        } else {
            sl0Var = null;
        }
        this.a.b(new wcm(ed0Var2, dValueOf, l2, d11, l6, l11, l12, Boolean.valueOf(z), sl0Var, l4, cm0VarR2, str4, new Long(j4), d10, d13, str3, l5, d12, l13));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0092  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(long j, Long l, b40.c cVar, v30 v30Var, ol0 ol0Var, boolean z, b9m b9mVar, yk6 yk6Var) {
        scz sczVar;
        long j2;
        Long l2;
        boolean z2;
        ol0 ol0Var2;
        pqe pqeVar;
        b9m b9mVar2;
        Object objK0;
        ol0 ol0Var3;
        long jLongValue;
        boolean z3;
        Long l3;
        if (yk6Var instanceof scz) {
            sczVar = (scz) yk6Var;
            int i = sczVar.o;
            if ((i & Level.ALL_INT) != 0) {
                sczVar.o = i - Level.ALL_INT;
            } else {
                sczVar = new scz(this, yk6Var);
            }
        } else {
            sczVar = new scz(this, yk6Var);
        }
        Object obj = sczVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sczVar.o;
        if (i2 == 0) {
            hzg.W(obj);
            if (cVar != null) {
                long jM35unboximpl = cVar.m35unboximpl();
                sqe sqeVar = (sqe) this.e.get();
                l2 = l;
                sczVar.i = l2;
                sczVar.j = ol0Var;
                sczVar.k = b9mVar;
                j2 = j;
                sczVar.h = j2;
                sczVar.l = z;
                sczVar.o = 1;
                objK0 = ln1.K0(sqeVar.b, new qqe(sqeVar, jM35unboximpl, v30Var, null), sczVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                z2 = z;
                ol0Var3 = ol0Var;
                b9mVar2 = b9mVar;
            } else {
                j2 = j;
                l2 = l;
                z2 = z;
                ol0Var2 = ol0Var;
                pqeVar = null;
                b9mVar2 = b9mVar;
            }
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            cm0 cm0VarR = s7j.R(b9mVar2);
            if (pqeVar != null) {
                z3 = pqeVar.a;
            } else {
                z3 = false;
            }
            if (pqeVar != null) {
                l3 = pqeVar.b;
            } else {
                l3 = null;
            }
            this.a.b(new tpm(null, l3, new Long(j2), Boolean.valueOf(z3), new Long(jLongValue), ol0Var2, pqeVar != null ? pqeVar.c : null, cm0VarR, null, null, Boolean.valueOf(z2), 94301));
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z2 = sczVar.l;
        long j3 = sczVar.h;
        b9mVar2 = sczVar.k;
        ol0Var3 = sczVar.j;
        Long l4 = sczVar.i;
        hzg.W(obj);
        objK0 = obj;
        l2 = l4;
        j2 = j3;
        pqeVar = (pqe) objK0;
        ol0Var2 = ol0Var3;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        cm0 cm0VarR2 = s7j.R(b9mVar2);
        if (pqeVar != null) {
            z3 = pqeVar.a;
        } else {
            z3 = false;
        }
        if (pqeVar != null) {
            l3 = pqeVar.b;
        } else {
            l3 = null;
        }
        if (pqeVar != null) {
        }
        this.a.b(new tpm(null, l3, new Long(j2), Boolean.valueOf(z3), new Long(jLongValue), ol0Var2, pqeVar != null ? pqeVar.c : null, cm0VarR2, null, null, Boolean.valueOf(z2), 94301));
        return Unit.a;
    }
}
