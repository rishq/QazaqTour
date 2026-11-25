package defpackage;

import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.classic.Level;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gyi extends bl20 {
    public static final DateTimeFormatter y = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
    public final nre c;
    public final dti d;
    public final ofy e;
    public final pui f;
    public final hq10 g;
    public final gvi h;
    public final zt9 i;
    public final s9 j;
    public final yif k;
    public final hz0 l;
    public final NotificationManagerCompat m;
    public final e6x n;
    public final g1s o;
    public final g1s p;
    public final e6x q;
    public final e6x r;
    public final g1s s;
    public final m4w t;
    public final e1s u;
    public final g1s v;
    public final g1s w;
    public y1x x;

    public gyi(nre nreVar, dti dtiVar, s0o s0oVar, ofy ofyVar, pui puiVar, hq10 hq10Var, gvi gviVar, zt9 zt9Var, s9 s9Var, yif yifVar, hz0 hz0Var, NotificationManagerCompat notificationManagerCompat, ene eneVar) {
        nreVar.getClass();
        dtiVar.getClass();
        s0oVar.getClass();
        ofyVar.getClass();
        hq10Var.getClass();
        gviVar.getClass();
        s9Var.getClass();
        yifVar.getClass();
        hz0Var.getClass();
        notificationManagerCompat.getClass();
        eneVar.getClass();
        this.c = nreVar;
        this.d = dtiVar;
        this.e = ofyVar;
        this.f = puiVar;
        this.g = hq10Var;
        this.h = gviVar;
        this.i = zt9Var;
        this.j = s9Var;
        this.k = yifVar;
        this.l = hz0Var;
        this.m = notificationManagerCompat;
        e6x e6xVarO = al6.O(null);
        this.n = e6xVarO;
        this.o = oo3.s(e6xVarO);
        boolean z = true;
        z = true;
        nfd nfdVar = new nfd(s0oVar.b(0L), oo3.s(eneVar.c), new ami(3, null, z ? (byte) 1 : (byte) 0));
        mr4 mr4VarG = a930.G(this);
        if (!s0oVar.isConnected()) {
            lxm lxmVarA = eneVar.a();
            lxmVarA.getClass();
            if (!(lxmVarA instanceof kxm)) {
                z = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c56 c56Var = i5w.a;
        this.p = oo3.U(nfdVar, mr4VarG, c56Var, boolValueOf);
        Boolean bool = Boolean.FALSE;
        this.q = al6.O(bool);
        e6x e6xVarO2 = al6.O(null);
        this.r = e6xVarO2;
        this.s = oo3.s(e6xVarO2);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.t = m4wVarC;
        this.u = oo3.r(m4wVarC);
        this.v = oo3.s(al6.O(bool));
        this.w = oo3.U(nreVar.a(), a930.G(this), c56Var, new sfm(false));
    }

    public final void B6() {
        if (this.x == null) {
            Continuation continuation = null;
            this.x = uq50.O(new ced(ued.c(new k85(this.c.a(), (byte) 2), new k1g(continuation, (Object) this, (byte) 3)), new lki(this, continuation, (byte) 9), (byte) 2), a930.G(this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object C6(jri jriVar, h6c h6cVar, long j, yk6 yk6Var) {
        yxi yxiVar;
        String string;
        Object obj;
        h6c h6cVar2;
        ok0 ok0Var;
        if (yk6Var instanceof yxi) {
            yxiVar = (yxi) yk6Var;
            int i = yxiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                yxiVar.k = i - Level.ALL_INT;
            } else {
                yxiVar = new yxi(this, yk6Var);
            }
        } else {
            yxiVar = new yxi(this, yk6Var);
        }
        Object obj2 = yxiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yxiVar.k;
        if (i2 == 0) {
            hzg.W(obj2);
            String strD = jriVar.d();
            if (strD != null) {
                Instant instant = Instant.parse(strD);
                Instant instantNow = Instant.now();
                string = instant.compareTo(instantNow) > 0 ? instant.plus(j, (TemporalUnit) ChronoUnit.MINUTES).toString() : instantNow.plus(j, (TemporalUnit) ChronoUnit.MINUTES).toString();
                if (string == null) {
                    string = Instant.now().plus(j, (TemporalUnit) ChronoUnit.MINUTES).toString();
                    string.getClass();
                }
            } else {
                string = Instant.now().plus(j, (TemporalUnit) ChronoUnit.MINUTES).toString();
                string.getClass();
            }
            jri jriVarA = jri.a(jriVar, 0L, null, null, string, null, 479);
            yxiVar.h = h6cVar;
            yxiVar.k = 1;
            Object objK = this.h.k(jriVarA, yxiVar);
            if (objK == vo6Var) {
                return vo6Var;
            }
            obj = objK;
            h6cVar2 = h6cVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h6cVar2 = yxiVar.h;
            hzg.W(obj2);
            obj = ((gct) obj2).b;
        }
        Throwable thB = gct.b(obj);
        if (thB != null) {
            tfj.k(this.e.a(), "LiveShareViewModel", "Error updating end time", null, null, null, 28);
            return new fct(thB);
        }
        jri jriVar2 = (jri) obj;
        h6cVar2.getClass();
        int i3 = xri.a[h6cVar2.ordinal()];
        if (i3 == 1) {
            ok0Var = ok0.CheckIn;
        } else {
            if (i3 != 2) {
                k530.a();
                return null;
            }
            ok0Var = ok0.EndTimeReminder;
        }
        rri rriVar = new rri(ok0Var);
        hz0 hz0Var = this.l;
        hz0Var.getClass();
        hz0Var.b(rriVar);
        return jriVar2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        if (K6(r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
    
        if (r10.t.emit(r11, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ab, code lost:
    
        if (L6(r0) == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D6(defpackage.yk6 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.ayi
            if (r0 == 0) goto L13
            r0 = r11
            ayi r0 = (defpackage.ayi) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            ayi r0 = new ayi
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L4b
            if (r2 == r7) goto L47
            if (r2 == r6) goto L43
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L34
            defpackage.hzg.W(r11)
            goto Lae
        L34:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L3b:
            defpackage.hzg.W(r11)
            goto La2
        L3f:
            defpackage.hzg.W(r11)
            goto L89
        L43:
            defpackage.hzg.W(r11)
            goto L77
        L47:
            defpackage.hzg.W(r11)
            goto L66
        L4b:
            defpackage.hzg.W(r11)
            s9 r11 = r10.j
            hm2 r11 = r11.a
            ws10 r11 = r11.k
            r11.getClass()
            long r8 = r11.p()
            r0.j = r7
            pui r11 = r10.f
            java.lang.Object r11 = r11.d(r8, r0)
            if (r11 != r1) goto L66
            goto Lad
        L66:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L7a
            r0.j = r6
            java.lang.Object r10 = r10.K6(r0)
            if (r10 != r1) goto L77
            goto Lad
        L77:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L7a:
            zee r11 = defpackage.zee.b
            r0.j = r5
            yif r2 = r10.k
            zif r2 = (defpackage.zif) r2
            java.lang.Object r11 = r2.b(r11, r0)
            if (r11 != r1) goto L89
            goto Lad
        L89:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto La5
            oxi r11 = new oxi
            r2 = 0
            r11.<init>(r2)
            r0.j = r4
            m4w r10 = r10.t
            java.lang.Object r10 = r10.emit(r11, r0)
            if (r10 != r1) goto La2
            goto Lad
        La2:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        La5:
            r0.j = r3
            java.lang.Object r10 = r10.L6(r0)
            if (r10 != r1) goto Lae
        Lad:
            return r1
        Lae:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gyi.D6(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E6(yk6 yk6Var) {
        byi byiVar;
        sh0 sh0Var;
        if (yk6Var instanceof byi) {
            byiVar = (byi) yk6Var;
            int i = byiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                byiVar.j = i - Level.ALL_INT;
            } else {
                byiVar = new byi(this, yk6Var);
            }
        } else {
            byiVar = new byi(this, yk6Var);
        }
        Object obj = byiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = byiVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            byiVar.j = 1;
            if (this.t.emit(pxi.a, byiVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        kua kuaVar = kua.Offline;
        kuaVar.getClass();
        int i3 = vri.a[kuaVar.ordinal()];
        if (i3 == 1) {
            sh0Var = sh0.LiveShareEndTime;
        } else if (i3 == 2) {
            sh0Var = sh0.LiveShareLinkExpired;
        } else if (i3 == 3) {
            sh0Var = sh0.LiveShareOfflineAlert;
        } else {
            if (i3 != 4) {
                k530.a();
                return null;
            }
            sh0Var = sh0.LiveShareDeactivation;
        }
        ata ataVar = new ata(sh0Var);
        hz0 hz0Var = this.l;
        hz0Var.getClass();
        hz0Var.b(ataVar);
        return Unit.a;
    }

    public final void F6(String str) {
        ql0 ql0Var;
        v1l v1lVar = v1l.InApp;
        boolean zIsBefore = Instant.parse(str).isBefore(Instant.now());
        v1lVar.getClass();
        int i = yri.a[v1lVar.ordinal()];
        if (i == 1) {
            ql0Var = ql0.InAppMessage;
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            ql0Var = ql0.PushNotification;
        }
        sri sriVar = new sri(ql0Var, zIsBefore ? wq0.PastEndTime : wq0.FifteenMinutesBefore);
        hz0 hz0Var = this.l;
        hz0Var.getClass();
        hz0Var.b(sriVar);
    }

    public final void G6() {
        this.n.l(null);
        ln1.f0(a930.G(this), null, null, new vxi(this, null, (byte) 1), 3);
    }

    public final void H6() {
        ln1.f0(a930.G(this), null, null, new x72(this, null), 3);
        ln1.f0(a930.G(this), null, null, new zxi(this, null, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009d, code lost:
    
        if (r14.f.k(r0, r1) == r2) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I6(defpackage.jri r15, defpackage.yk6 r16) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gyi.I6(jri, yk6):java.lang.Object");
    }

    public final void J6() {
        Boolean bool = Boolean.FALSE;
        e6x e6xVar = this.q;
        e6xVar.getClass();
        e6xVar.m(null, bool);
        ln1.f0(a930.G(this), null, null, new zxi(this, null, (byte) 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r6.f.j(r4, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K6(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.eyi
            if (r0 == 0) goto L13
            r0 = r7
            eyi r0 = (defpackage.eyi) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            eyi r0 = new eyi
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r7)
            goto L64
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L31:
            defpackage.hzg.W(r7)
            goto L4c
        L35:
            defpackage.hzg.W(r7)
            hz0 r7 = r6.l
            bsi r2 = defpackage.bsi.b
            defpackage.isi.S(r7, r2)
            r0.j = r4
            m4w r7 = r6.t
            nxi r2 = defpackage.nxi.a
            java.lang.Object r7 = r7.emit(r2, r0)
            if (r7 != r1) goto L4c
            goto L63
        L4c:
            s9 r7 = r6.j
            hm2 r7 = r7.a
            ws10 r7 = r7.k
            r7.getClass()
            long r4 = r7.p()
            r0.j = r3
            pui r6 = r6.f
            java.lang.Object r6 = r6.j(r4, r0)
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gyi.K6(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (I6((defpackage.jri) r13, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L6(defpackage.yk6 r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof defpackage.fyi
            if (r0 == 0) goto L13
            r0 = r13
            fyi r0 = (defpackage.fyi) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            fyi r0 = new fyi
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r13)
            goto L73
        L2b:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r3
        L31:
            defpackage.hzg.W(r13)
            goto L4d
        L35:
            defpackage.hzg.W(r13)
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            e6x r2 = r12.q
            r2.getClass()
            r2.m(r3, r13)
            r0.j = r5
            hq10 r13 = r12.g
            java.lang.Object r13 = r13.a(r0)
            if (r13 != r1) goto L4d
            goto L61
        L4d:
            gct r13 = (defpackage.gct) r13
            java.lang.Object r13 = r13.b
            java.lang.Throwable r8 = defpackage.gct.b(r13)
            if (r8 != 0) goto L62
            jri r13 = (defpackage.jri) r13
            r0.j = r4
            java.lang.Object r12 = r12.I6(r13, r0)
            if (r12 != r1) goto L73
        L61:
            return r1
        L62:
            ofy r12 = r12.e
            tfj r5 = r12.a()
            r10 = 0
            r11 = 24
            java.lang.String r6 = "LiveShareViewModel"
            java.lang.String r7 = "Failed to create Live Share"
            r9 = 0
            defpackage.tfj.k(r5, r6, r7, r8, r9, r10, r11)
        L73:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gyi.L6(yk6):java.lang.Object");
    }
}
