package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dc8 {
    public final ya5 A;
    public final ya5 B;
    public final ya5 C;
    public final ya5 D;
    public final ya5 E;
    public final ya5 F;
    public final zb8 G;
    public final zb8 H;
    public final zb8 I;
    public final zb8 J;
    public final zb8 K;
    public final zb8 L;
    public final tb60 M;
    public final tb60 N;
    public final tb60 O;
    public final tb60 P;
    public final tb60 Q;
    public final tb60 R;
    public final tb60 S;
    public final tb60 T;
    public final tb60 U;
    public final tb60 V;
    public final tb60 W;
    public final bvt a;
    public final ya5 b = new ya5(14);
    public final ya5 c = new ya5(25);
    public final zb8 d;
    public final zb8 e;
    public final zb8 f;
    public final zb8 g;
    public final zb8 h;
    public final ya5 i;
    public final ya5 j;
    public final ya5 k;
    public final ya5 l;
    public final ya5 m;
    public final ya5 n;
    public final ya5 o;
    public final ya5 p;
    public final ya5 q;
    public final ya5 r;
    public final ya5 s;
    public final ya5 t;
    public final ya5 u;
    public final ya5 v;
    public final ya5 w;
    public final ya5 x;
    public final ya5 y;
    public final ya5 z;

    /* JADX WARN: Multi-variable type inference failed */
    public dc8(bvt bvtVar) {
        this.a = bvtVar;
        byte b = 4;
        this.d = new zb8(b);
        byte b2 = 12;
        this.e = new zb8(this, b2);
        byte b3 = 18;
        this.f = new zb8(b3);
        byte b4 = 20;
        this.g = new zb8(b4);
        byte b5 = 21;
        this.h = new zb8(b5);
        this.i = new ya5(b);
        byte b6 = 5;
        this.j = new ya5(this, b6);
        byte b7 = 6;
        this.k = new ya5(b7);
        byte b8 = 7;
        this.l = new ya5(b8);
        byte b9 = 8;
        this.m = new ya5(this, b9);
        byte b10 = 9;
        this.n = new ya5(b10);
        byte b11 = 10;
        this.o = new ya5(b11);
        byte b12 = 11;
        this.p = new ya5(b12);
        this.q = new ya5(b2);
        byte b13 = HttpConstants.CR;
        this.r = new ya5(b13);
        this.s = new ya5((byte) 15);
        this.t = new ya5((byte) 16);
        this.u = new ya5((byte) 17);
        this.v = new ya5(b3);
        this.w = new ya5((byte) 19);
        this.x = new ya5(b4);
        this.y = new ya5(b5);
        this.z = new ya5((byte) 22);
        this.A = new ya5((byte) 23);
        this.B = new ya5((byte) 24);
        this.C = new ya5((byte) 26);
        this.D = new ya5((byte) 27);
        this.E = new ya5((byte) 28);
        byte b14 = 29;
        this.F = new ya5(b14);
        this.G = new zb8((byte) 0);
        this.H = new zb8((byte) 1);
        byte b15 = 2;
        this.I = new zb8(b15);
        byte b16 = 3;
        this.J = new zb8(b16);
        this.K = new zb8(b6);
        this.L = new zb8(b7);
        this.M = new tb60(new zb8(b8), new za5(b15), 0 == true ? 1 : 0, b14);
        this.N = new tb60(new zb8(b9), new za5(b16), 0 == true ? 1 : 0, b14);
        this.O = new tb60(new zb8(this, b10), new za5(this), 0 == true ? 1 : 0, b14);
        this.P = new tb60(new zb8(b11), new za5(b6), 0 == true ? 1 : 0, b14);
        this.Q = new tb60(new zb8(b12), new za5(b7), 0 == true ? 1 : 0, b14);
        this.R = new tb60(new zb8(b13), new za5(b8), 0 == true ? 1 : 0, b14);
        this.S = new tb60(new zb8((byte) 14), new za5(b9), 0 == true ? 1 : 0, b14);
        this.T = new tb60(new zb8((byte) 15), new za5(b10), 0 == true ? 1 : 0, b14);
        this.U = new tb60(new zb8((byte) 16), new za5(b11), 0 == true ? 1 : 0, b14);
        this.V = new tb60(new zb8((byte) 17), new za5(b12), 0 == true ? 1 : 0, b14);
        this.W = new tb60(new zb8((byte) 19), new za5((byte) 12), 0 == true ? 1 : 0, b14);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        if (r8 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object D(defpackage.dc8 r8, java.util.List r9, defpackage.yk6 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.f58
            if (r0 == 0) goto L13
            r0 = r10
            f58 r0 = (defpackage.f58) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            f58 r0 = new f58
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L41
            if (r2 == r6) goto L36
            if (r2 != r5) goto L30
            java.util.List r8 = r0.i
            java.util.List r8 = (java.util.List) r8
            defpackage.hzg.W(r10)
            goto L7a
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L36:
            java.util.List r8 = r0.i
            r9 = r8
            java.util.List r9 = (java.util.List) r9
            dc8 r8 = r0.h
            defpackage.hzg.W(r10)
            goto L61
        L41:
            defpackage.hzg.W(r10)
            r0.h = r8
            r10 = r9
            java.util.List r10 = (java.util.List) r10
            r0.i = r10
            r0.l = r6
            bvt r10 = r8.a
            xb8 r2 = new xb8
            r7 = 5
            r2.<init>(r7)
            java.lang.Object r10 = defpackage.khg.z0(r10, r4, r6, r2, r0)
            if (r10 != r1) goto L5c
            goto L5e
        L5c:
            kotlin.Unit r10 = kotlin.Unit.a
        L5e:
            if (r10 != r1) goto L61
            goto L79
        L61:
            r0.h = r3
            r0.i = r3
            r0.l = r5
            bvt r10 = r8.a
            pb8 r2 = new pb8
            r2.<init>(r8, r9, r4)
            java.lang.Object r8 = defpackage.khg.z0(r10, r4, r6, r2, r0)
            if (r8 != r1) goto L75
            goto L77
        L75:
            kotlin.Unit r8 = kotlin.Unit.a
        L77:
            if (r8 != r1) goto L7a
        L79:
            return r1
        L7a:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc8.D(dc8, java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009e A[LOOP:0: B:32:0x0098->B:34:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object E(defpackage.dc8 r12, java.util.ArrayList r13, defpackage.yk6 r14) {
        /*
            boolean r0 = r14 instanceof defpackage.g58
            if (r0 == 0) goto L13
            r0 = r14
            g58 r0 = (defpackage.g58) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            g58 r0 = new g58
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L40
            if (r2 == r6) goto L38
            if (r2 != r4) goto L32
            f8h r12 = r0.k
            java.util.Iterator r13 = r0.j
            dc8 r2 = r0.h
            defpackage.hzg.W(r14)
            goto L90
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r5
        L38:
            java.util.ArrayList r13 = r0.i
            dc8 r12 = r0.h
            defpackage.hzg.W(r14)
            goto L5c
        L40:
            defpackage.hzg.W(r14)
            r0.h = r12
            r0.i = r13
            r0.n = r6
            bvt r14 = r12.a
            xb8 r2 = new xb8
            r2.<init>(r4)
            java.lang.Object r14 = defpackage.khg.z0(r14, r3, r6, r2, r0)
            if (r14 != r1) goto L57
            goto L59
        L57:
            kotlin.Unit r14 = kotlin.Unit.a
        L59:
            if (r14 != r1) goto L5c
            goto L8f
        L5c:
            java.util.Iterator r13 = r13.iterator()
            r2 = r12
        L61:
            boolean r12 = r13.hasNext()
            if (r12 == 0) goto Lbd
            java.lang.Object r12 = r13.next()
            f8h r12 = (defpackage.f8h) r12
            yqa r14 = r12.a
            r0.h = r2
            r0.i = r5
            r0.j = r13
            r0.k = r12
            r0.n = r4
            bvt r7 = r2.a
            ob8 r8 = new ob8
            r9 = 18
            r8.<init>(r2, r14, r9)
            java.lang.Object r14 = defpackage.khg.z0(r7, r3, r6, r8, r0)
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r14 != r7) goto L8b
            goto L8d
        L8b:
            kotlin.Unit r14 = kotlin.Unit.a
        L8d:
            if (r14 != r1) goto L90
        L8f:
            return r1
        L90:
            java.util.List r12 = r12.b
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L98:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L61
            java.lang.Object r14 = r12.next()
            zqa r14 = (defpackage.zqa) r14
            zqa r7 = new zqa
            long r8 = r14.b
            long r10 = r14.c
            r7.<init>(r8, r10)
            r2.getClass()
            bvt r14 = r2.a
            ob8 r8 = new ob8
            r9 = 19
            r8.<init>(r2, r7, r9)
            defpackage.khg.x0(r14, r3, r6, r8)
            goto L98
        Lbd:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc8.E(dc8, java.util.ArrayList, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
    
        if (r10 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object S(defpackage.dc8 r10, java.util.ArrayList r11, defpackage.yk6 r12) {
        /*
            boolean r0 = r12 instanceof defpackage.h58
            if (r0 == 0) goto L13
            r0 = r12
            h58 r0 = (defpackage.h58) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            h58 r0 = new h58
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L3c
            if (r2 == r6) goto L33
            if (r2 != r4) goto L2d
            defpackage.hzg.W(r12)
            goto Lb3
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r5
        L33:
            java.util.ArrayList r11 = r0.i
            dc8 r10 = r0.h
            defpackage.hzg.W(r12)
            r2 = r1
            goto L9a
        L3c:
            defpackage.hzg.W(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r2 = 10
            int r2 = defpackage.jz4.q(r2, r11)
            r12.<init>(r2)
            java.util.Iterator r2 = r11.iterator()
        L4e:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L60
            java.lang.Object r7 = r2.next()
            ira r7 = (defpackage.ira) r7
            long r7 = r7.b
            defpackage.phd.g(r7, r12)
            goto L4e
        L60:
            java.util.LinkedHashSet r12 = kotlin.collections.CollectionsKt.P0(r12)
            java.util.List r12 = kotlin.collections.CollectionsKt.M0(r12)
            r0.h = r10
            r0.i = r11
            r0.l = r6
            java.lang.String r2 = "DELETE FROM table_route_directions WHERE canonical_map_id IN ("
            java.lang.StringBuilder r2 = defpackage.coi.n(r2)
            int r7 = r12.size()
            defpackage.p45.l(r7, r2)
            java.lang.String r7 = ")"
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            bvt r7 = r10.a
            u58 r8 = new u58
            r9 = 3
            r8.<init>(r2, r12, r9)
            java.lang.Object r12 = defpackage.khg.z0(r7, r3, r6, r8, r0)
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r12 != r2) goto L95
            goto L97
        L95:
            kotlin.Unit r12 = kotlin.Unit.a
        L97:
            if (r12 != r1) goto L9a
            goto Lb2
        L9a:
            r0.h = r5
            r0.i = r5
            r0.l = r4
            bvt r12 = r10.a
            pb8 r4 = new pb8
            r4.<init>(r10, r11, r6)
            java.lang.Object r10 = defpackage.khg.z0(r12, r3, r6, r4, r0)
            if (r10 != r2) goto Lae
            goto Lb0
        Lae:
            kotlin.Unit r10 = kotlin.Unit.a
        Lb0:
            if (r10 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc8.S(dc8, java.util.ArrayList, yk6):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static eqa a(String str) {
        switch (str.hashCode()) {
            case -2054672771:
                if (str.equals("RoundaboutRight")) {
                    return eqa.RoundaboutRight;
                }
                break;
            case -1951349046:
                if (str.equals("UTurnRight")) {
                    return eqa.UTurnRight;
                }
                break;
            case -502558521:
                if (str.equals("Continue")) {
                    return eqa.Continue;
                }
                break;
            case 69819:
                if (str.equals("End")) {
                    return eqa.End;
                }
                break;
            case 2364455:
                if (str.equals("Left")) {
                    return eqa.Left;
                }
                break;
            case 7690572:
                if (str.equals("KeepLeft")) {
                    return eqa.KeepLeft;
                }
                break;
            case 46061305:
                if (str.equals("RoundaboutStraight")) {
                    return eqa.RoundaboutStraight;
                }
                break;
            case 78959100:
                if (str.equals("Right")) {
                    return eqa.Right;
                }
                break;
            case 80204866:
                if (str.equals("Start")) {
                    return eqa.Start;
                }
                break;
            case 244068727:
                if (str.equals("KeepRight")) {
                    return eqa.KeepRight;
                }
                break;
            case 431849201:
                if (str.equals("SharpLeft")) {
                    return eqa.SharpLeft;
                }
                break;
            case 508084338:
                if (str.equals("SharpRight")) {
                    return eqa.SharpRight;
                }
                break;
            case 955993913:
                if (str.equals("SlightRight")) {
                    return eqa.SlightRight;
                }
                break;
            case 1183796633:
                if (str.equals("UTurnLeft")) {
                    return eqa.UTurnLeft;
                }
                break;
            case 1554676554:
                if (str.equals("SlightLeft")) {
                    return eqa.SlightLeft;
                }
                break;
            case 1596105606:
                if (str.equals("RoundaboutLeft")) {
                    return eqa.RoundaboutLeft;
                }
                break;
        }
        k530.l("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String b(bra braVar) {
        int i = ac8.c[braVar.ordinal()];
        if (i == 1) {
            return "Accessibility";
        }
        if (i == 2) {
            return "HoursContact";
        }
        if (i == 3) {
            return "PassesFees";
        }
        if (i == 4) {
            return "Unknown";
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static bra c(String str) {
        switch (str.hashCode()) {
            case -1522233620:
                if (str.equals("PassesFees")) {
                    return bra.PassesFees;
                }
                break;
            case -1421800911:
                if (str.equals("HoursContact")) {
                    return bra.HoursContact;
                }
                break;
            case 585822510:
                if (str.equals("Accessibility")) {
                    return bra.Accessibility;
                }
                break;
            case 1379812394:
                if (str.equals("Unknown")) {
                    return bra.Unknown;
                }
                break;
        }
        k530.l("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static lqa d(String str) {
        if (Intrinsics.f(str, "ACTIVE")) {
            return lqa.ACTIVE;
        }
        if (Intrinsics.f(str, "PENDING")) {
            return lqa.PENDING;
        }
        k530.l(rr4.l("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public final void A(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 23));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `table_trail_visitations_busy_labels_token`.`_tokenId` AS `_tokenId`,`table_trail_visitations_busy_labels_token`.`token` AS `token`,_junction.`canonicalTrailId` FROM `table_join_trail_visitations_to_busy_labels_token` AS _junction INNER JOIN `table_trail_visitations_busy_labels_token` ON (_junction.`tokenId` = `table_trail_visitations_busy_labels_token`.`_tokenId`) WHERE _junction.`canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        while (ufuVarC.g1()) {
            try {
                List list = (List) qjjVar.c(ufuVarC.getLong(2));
                if (list != null) {
                    list.add(new db8(ufuVarC.getLong(0), ufuVarC.Q0(1)));
                }
            } catch (Throwable th) {
                ufuVarC.close();
                throw th;
            }
        }
        ufuVarC.close();
    }

    public final void B(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        int i = 1;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 21));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `canonicalTrailId`,`dayOfWeek`,`hourOfDay`,`normalizedValue`,`busyLabelIndex` FROM `table_trail_visitations_daily_entries` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i2 = qjjVar.i();
        int iB = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            iB = yjx.b(qjjVar, i3, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new eb8(ufuVarC.getLong(0), (int) ufuVarC.getLong(i), (int) ufuVarC.getLong(2), ufuVarC.getDouble(3), (int) ufuVarC.getLong(4)));
                    i = 1;
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void C(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 5));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `canonicalTrailId`,`month`,`normalizedValue`,`busyLabelIndex` FROM `table_trail_visitations_monthly_entries` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new fb8(ufuVarC.getLong(0), (int) ufuVarC.getLong(1), ufuVarC.getDouble(2), (int) ufuVarC.getLong(3)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void F(long j) {
        khg.x0(this.a, false, true, new n9(j, (byte) 26));
    }

    public final List G(long... jArr) {
        StringBuilder sbN = coi.n("SELECT * FROM table_coordinate WHERE _coordinateId IN (");
        p45.l(jArr.length, sbN);
        sbN.append(")");
        return (List) khg.x0(this.a, true, false, new sb8(sbN.toString(), jArr, (byte) 2));
    }

    public final na8 H(long j) {
        return (na8) khg.x0(this.a, true, false, new ub8(j, (byte) 23));
    }

    public final Object I(long j, yk6 yk6Var) {
        return khg.z0(this.a, true, true, new nb8(j, this, (byte) 1), yk6Var);
    }

    public final uqa J(long j) {
        return (uqa) khg.x0(this.a, true, false, new n9(j, (byte) 21));
    }

    public final List K(long... jArr) {
        StringBuilder sbN = coi.n("SELECT * FROM table_trail WHERE _canonicalTrailId IN (");
        p45.l(jArr.length, sbN);
        sbN.append(")");
        return (List) khg.x0(this.a, true, false, new sb8(sbN.toString(), jArr, (byte) 0));
    }

    public final List L(long... jArr) {
        StringBuilder sbN = coi.n("SELECT * FROM table_trail WHERE _canonicalTrailId IN (");
        p45.l(jArr.length, sbN);
        sbN.append(")");
        return (List) khg.x0(this.a, true, true, new qb8(sbN.toString(), jArr, this, (byte) 2));
    }

    public final List M(la8... la8VarArr) {
        return (List) khg.x0(this.a, false, true, new ob8(this, la8VarArr, (byte) 23));
    }

    public final List N(ma8... ma8VarArr) {
        return (List) khg.x0(this.a, false, true, new ob8(this, ma8VarArr, (byte) 27));
    }

    public final long O(na8 na8Var) {
        return ((Number) khg.x0(this.a, false, true, new ob8(this, na8Var, (byte) 22))).longValue();
    }

    public final void P(ArrayList arrayList) {
        khg.x0(this.a, false, true, new rb8(this, arrayList, (byte) 2));
    }

    public final List Q(za8... za8VarArr) {
        return (List) khg.x0(this.a, false, true, new ob8(this, za8VarArr, (byte) 5));
    }

    public final boolean R(long j) {
        return ((Boolean) khg.x0(this.a, true, false, new ub8(j, (byte) 5))).booleanValue();
    }

    public final Object T(nqa nqaVar, yk6 yk6Var) {
        return khg.z0(this.a, false, true, new ob8(this, nqaVar, (byte) 0), yk6Var);
    }

    public final void e(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 14));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_addressId`,`coordinateId`,`cityId`,`cityName`,`countryId`,`countryName`,`regionId`,`regionName`,`postalCode`,`addr1`,`addr2` FROM `table_address` WHERE `coordinateId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "coordinateId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new la8(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.isNull(2) ? null : Long.valueOf(ufuVarC.getLong(2)), ufuVarC.isNull(3) ? null : ufuVarC.Q0(3), ufuVarC.isNull(4) ? null : ufuVarC.Q0(4), ufuVarC.isNull(5) ? null : ufuVarC.Q0(5), ufuVarC.isNull(6) ? null : ufuVarC.Q0(6), ufuVarC.isNull(7) ? null : ufuVarC.Q0(7), ufuVarC.isNull(8) ? null : ufuVarC.Q0(8), ufuVarC.isNull(9) ? null : ufuVarC.Q0(9), ufuVarC.isNull(10) ? null : ufuVarC.Q0(10)));
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void f(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 3));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_addressId`,`coordinateId`,`cityId`,`cityName`,`countryId`,`countryName`,`regionId`,`regionName`,`postalCode`,`addr1`,`addr2` FROM `table_address` WHERE `coordinateId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "coordinateId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new la8(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.isNull(2) ? null : Long.valueOf(ufuVarC.getLong(2)), ufuVarC.isNull(3) ? null : ufuVarC.Q0(3), ufuVarC.isNull(4) ? null : ufuVarC.Q0(4), ufuVarC.isNull(5) ? null : ufuVarC.Q0(5), ufuVarC.isNull(6) ? null : ufuVarC.Q0(6), ufuVarC.isNull(7) ? null : ufuVarC.Q0(7), ufuVarC.isNull(8) ? null : ufuVarC.Q0(8), ufuVarC.isNull(9) ? null : ufuVarC.Q0(9), ufuVarC.isNull(10) ? null : ufuVarC.Q0(10)));
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void g(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 6));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_coordinateId`,`latitude`,`longitude` FROM `table_coordinate` WHERE `_coordinateId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "_coordinateId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new ma8(ufuVarC.getLong(0), ufuVarC.getDouble(1), ufuVarC.getDouble(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void h(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 4));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_expirationId`,`timeCreatedMsFromUnixEpoch`,`timeUpdatedMsFromUnixEpoch`,`expiryInSeconds` FROM `table_expiration` WHERE `_expirationId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "_expirationId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new na8(ufuVarC.getLong(0), ufuVarC.isNull(1) ? null : Long.valueOf(ufuVarC.getLong(1)), ufuVarC.isNull(2) ? null : Long.valueOf(ufuVarC.getLong(2)), ufuVarC.isNull(3) ? null : Long.valueOf(ufuVarC.getLong(3))));
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void i(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 11));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `canonical_poi_id`,`canonical_review_id` FROM `table_join_poi_to_review` WHERE `canonical_poi_id` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonical_poi_id");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new m8h(ufuVarC.getLong(0), ufuVarC.getLong(1)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void j(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 20));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_canonicalTrailId`,`_reviewId`,`expirationId` FROM `table_join_reviews_to_trails` WHERE `_canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "_canonicalTrailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new gb8(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.getLong(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(ofu ofuVar, qjj qjjVar) {
        qqa qqaVar;
        if (qjjVar.e()) {
            return;
        }
        int i = 1;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 15));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `local_id`,`canonical_suggestion_id`,`observation_local_id`,`probability`,`display_name`,`sub_title`,`text`,`citation`,`citation_source`,`family`,`genus`,`title`,`description`,`descriptionInRequestedLanguage` FROM `table_observation_suggestion` WHERE `observation_local_id` IN ("), ")", ofuVar);
        int i2 = qjjVar.i();
        int iB = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            iB = yjx.b(qjjVar, i3, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "observation_local_id");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            String str = null;
            qjj qjjVar2 = new qjj((Object) null);
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(0);
                if (!qjjVar2.b(j)) {
                    qjjVar2.g(j, new ArrayList());
                }
            }
            ufuVarC.reset();
            l(ofuVar, qjjVar2);
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    long j2 = ufuVarC.getLong(0);
                    Long lValueOf = ufuVarC.isNull(i) ? str : Long.valueOf(ufuVarC.getLong(i));
                    long j3 = ufuVarC.getLong(2);
                    double d = ufuVarC.getDouble(3);
                    String strQ0 = ufuVarC.Q0(4);
                    String strQ1 = ufuVarC.isNull(5) ? str : ufuVarC.Q0(5);
                    pqa pqaVar = (ufuVarC.isNull(6) && ufuVarC.isNull(7) && ufuVarC.isNull(8)) ? null : new pqa(ufuVarC.Q0(6), ufuVarC.isNull(7) ? null : ufuVarC.Q0(7), ufuVarC.isNull(8) ? null : ufuVarC.Q0(8));
                    rqa rqaVar = (ufuVarC.isNull(9) && ufuVarC.isNull(10)) ? null : new rqa(ufuVarC.isNull(9) ? null : ufuVarC.Q0(9), ufuVarC.isNull(10) ? null : ufuVarC.Q0(10));
                    if (ufuVarC.isNull(11) && ufuVarC.isNull(12) && ufuVarC.isNull(13)) {
                        qqaVar = null;
                    } else {
                        String strQ2 = ufuVarC.isNull(11) ? null : ufuVarC.Q0(11);
                        String strQ3 = ufuVarC.isNull(12) ? null : ufuVarC.Q0(12);
                        Integer numValueOf = ufuVarC.isNull(13) ? null : Integer.valueOf((int) ufuVarC.getLong(13));
                        qqaVar = new qqa(strQ2, strQ3, numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null);
                    }
                    sqa sqaVar = new sqa(j2, lValueOf, j3, d, strQ0, strQ1, pqaVar, rqaVar, qqaVar);
                    Object objC = qjjVar2.c(ufuVarC.getLong(0));
                    if (objC == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list.add(new c8h(sqaVar, (List) objC));
                    str = null;
                    i = 1;
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void l(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 16));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `local_id`,`observation_suggestion_local_id`,`url`,`citation`,`citation_source` FROM `table_observation_suggestion_image` WHERE `observation_suggestion_local_id` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "observation_suggestion_local_id");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new tqa(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.Q0(2), ufuVarC.isNull(3) ? null : ufuVarC.Q0(3), ufuVarC.isNull(4) ? null : ufuVarC.Q0(4)));
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void m(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 17));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `local_id`,`park_canonical_id`,`activity_map_id` FROM `table_park_stamp_activity` WHERE `park_canonical_id` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "park_canonical_id");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new zqa(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.getLong(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void n(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 2));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_photoId`,`canonicalPhotoId`,`title`,`description`,`photoHash` FROM `table_photo` WHERE `_photoId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "_photoId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new oa8(ufuVarC.getLong(0), ufuVarC.isNull(1) ? null : Long.valueOf(ufuVarC.getLong(1)), ufuVarC.Q0(2), ufuVarC.Q0(3), ufuVarC.Q0(4)));
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void o(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 18));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `table_photo`.`_photoId` AS `_photoId`,`table_photo`.`canonicalPhotoId` AS `canonicalPhotoId`,`table_photo`.`title` AS `title`,`table_photo`.`description` AS `description`,`table_photo`.`photoHash` AS `photoHash`,_junction.`_canonicalTrailId` FROM `table_join_trail_to_photo` AS _junction INNER JOIN `table_photo` ON (_junction.`_photoId` = `table_photo`.`_photoId`) WHERE _junction.`_canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        while (ufuVarC.g1()) {
            try {
                List list = (List) qjjVar.c(ufuVarC.getLong(5));
                if (list != null) {
                    list.add(new oa8(ufuVarC.getLong(0), ufuVarC.isNull(1) ? null : Long.valueOf(ufuVarC.getLong(1)), ufuVarC.Q0(2), ufuVarC.Q0(3), ufuVarC.Q0(4)));
                }
            } catch (Throwable th) {
                ufuVarC.close();
                throw th;
            }
        }
        ufuVarC.close();
    }

    public final void p(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 10));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `table_poi_trail_nearby`.`_rowId` AS `_rowId`,`table_poi_trail_nearby`.`canonical_trail_id` AS `canonical_trail_id`,`table_poi_trail_nearby`.`map_id` AS `map_id`,`table_poi_trail_nearby`.`name` AS `name`,`table_poi_trail_nearby`.`rating` AS `rating`,`table_poi_trail_nearby`.`length` AS `length`,`table_poi_trail_nearby`.`difficulty` AS `difficulty`,_junction.`canonical_poi_id` FROM `table_join_poi_to_poi_trail_nearby` AS _junction INNER JOIN `table_poi_trail_nearby` ON (_junction.`canonical_trail_id` = `table_poi_trail_nearby`.`canonical_trail_id`) WHERE _junction.`canonical_poi_id` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        while (ufuVarC.g1()) {
            try {
                List list = (List) qjjVar.c(ufuVarC.getLong(7));
                if (list != null) {
                    list.add(new era(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.getLong(2), ufuVarC.Q0(3), ufuVarC.getDouble(4), ufuVarC.getDouble(5), ufuVarC.getDouble(6)));
                }
            } catch (Throwable th) {
                ufuVarC.close();
                throw th;
            }
        }
        ufuVarC.close();
    }

    public final void q(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        int i = 8;
        int i2 = 1;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 8));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `canonicalTrailId`,`alertId`,`type`,`objectId`,`creatorId`,`status`,`title`,`shortName`,`content`,`alertType`,`applyToNewTrails`,`applyToAreaPage`,`startDate`,`endDate`,`recursAnnually`,`updatedAt`,`lastUpdatedBy`,`source` FROM `table_trail_alerts` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i3 = qjjVar.i();
        int iB = 1;
        for (int i4 = 0; i4 < i3; i4++) {
            iB = yjx.b(qjjVar, i4, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    long j = ufuVarC.getLong(0);
                    int i5 = (int) ufuVarC.getLong(i2);
                    String strQ0 = ufuVarC.Q0(2);
                    Long lValueOf = ufuVarC.isNull(3) ? null : Long.valueOf(ufuVarC.getLong(3));
                    Long lValueOf2 = ufuVarC.isNull(4) ? null : Long.valueOf(ufuVarC.getLong(4));
                    String strQ1 = ufuVarC.Q0(5);
                    String strQ2 = ufuVarC.Q0(6);
                    String strQ3 = ufuVarC.Q0(7);
                    String strQ4 = ufuVarC.Q0(i);
                    String strQ5 = ufuVarC.Q0(9);
                    Integer numValueOf = ufuVarC.isNull(10) ? null : Integer.valueOf((int) ufuVarC.getLong(10));
                    Boolean boolValueOf = numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null;
                    Integer numValueOf2 = ufuVarC.isNull(11) ? null : Integer.valueOf((int) ufuVarC.getLong(11));
                    Boolean boolValueOf2 = numValueOf2 != null ? Boolean.valueOf(numValueOf2.intValue() != 0) : null;
                    String strQ6 = ufuVarC.isNull(12) ? null : ufuVarC.Q0(12);
                    String strQ7 = ufuVarC.isNull(13) ? null : ufuVarC.Q0(13);
                    Integer numValueOf3 = ufuVarC.isNull(14) ? null : Integer.valueOf((int) ufuVarC.getLong(14));
                    list.add(new ra8(j, i5, strQ0, lValueOf, lValueOf2, strQ1, strQ2, strQ3, strQ4, strQ5, boolValueOf, boolValueOf2, strQ6, strQ7, numValueOf3 != null ? Boolean.valueOf(numValueOf3.intValue() != 0) : null, ufuVarC.isNull(15) ? null : ufuVarC.Q0(15), ufuVarC.isNull(16) ? null : Long.valueOf(ufuVarC.getLong(16)), ufuVarC.isNull(17) ? null : Long.valueOf(ufuVarC.getLong(17))));
                    i2 = 1;
                    i = 8;
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void r(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 24));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_rowId`,`canonicalTrailId`,`type`,`coordinateId`,`addressId`,`areaName`,`slug`,`mapUrl`,`popularity`,`trailCount`,`reviewCount`,`photoCount`,`trackCount`,`canonicalId`,`areaDisplayName` FROM `table_trail_area` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            qjj qjjVar2 = new qjj((Object) null);
            qjj qjjVar3 = new qjj((Object) null);
            while (ufuVarC.g1()) {
                qjjVar2.g(ufuVarC.getLong(3), null);
                qjjVar3.g(ufuVarC.getLong(3), null);
            }
            ufuVarC.reset();
            g(ofuVar, qjjVar2);
            e(ofuVar, qjjVar3);
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    sa8 sa8Var = new sa8(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.isNull(2) ? null : ufuVarC.Q0(2), ufuVarC.getLong(3), ufuVarC.isNull(4) ? null : Long.valueOf(ufuVarC.getLong(4)), ufuVarC.isNull(5) ? null : ufuVarC.Q0(5), ufuVarC.isNull(6) ? null : ufuVarC.Q0(6), ufuVarC.isNull(7) ? null : ufuVarC.Q0(7), ufuVarC.isNull(8) ? null : Double.valueOf(ufuVarC.getDouble(8)), ufuVarC.isNull(9) ? null : Long.valueOf(ufuVarC.getLong(9)), ufuVarC.isNull(10) ? null : Long.valueOf(ufuVarC.getLong(10)), ufuVarC.isNull(11) ? null : Long.valueOf(ufuVarC.getLong(11)), ufuVarC.isNull(12) ? null : Long.valueOf(ufuVarC.getLong(12)), ufuVarC.getLong(13), ufuVarC.isNull(14) ? null : ufuVarC.Q0(14));
                    ma8 ma8Var = (ma8) qjjVar2.c(ufuVarC.getLong(3));
                    if (ma8Var == null) {
                        throw new IllegalStateException("Relationship item 'coordinates' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'coordinateId' and entityColumn named '_coordinateId'.");
                    }
                    la8 la8Var = (la8) qjjVar3.c(ufuVarC.getLong(3));
                    if (la8Var == null) {
                        throw new IllegalStateException("Relationship item 'address' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'coordinateId' and entityColumn named 'coordinateId'.");
                    }
                    qjjVar.g(j, new k8h(sa8Var, ma8Var, la8Var));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void s(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 12));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `table_trail`.`_rowId` AS `_rowId`,`table_trail`.`_canonicalTrailId` AS `_canonicalTrailId`,`table_trail`.`expirationId` AS `expirationId`,`table_trail`.`coordinateId` AS `coordinateId`,`table_trail`.`profilePhotoId` AS `profilePhotoId`,`table_trail`.`mapId` AS `mapId`,`table_trail`.`algoliaObjectId` AS `algoliaObjectId`,`table_trail`.`algoliaQueryId` AS `algoliaQueryId`,`table_trail`.`name` AS `name`,`table_trail`.`nameWithoutTags` AS `nameWithoutTags`,`table_trail`.`overview` AS `overview`,`table_trail`.`description` AS `description`,`table_trail`.`descriptionHtml` AS `descriptionHtml`,`table_trail`.`rating` AS `rating`,`table_trail`.`difficulty` AS `difficulty`,`table_trail`.`length` AS `length`,`table_trail`.`slug` AS `slug`,`table_trail`.`routeTypeIdentifier` AS `routeTypeIdentifier`,_junction.`_canonicalParkId` FROM `table_join_park_to_trail` AS _junction INNER JOIN `table_trail` ON (_junction.`_canonicalTrailId` = `table_trail`.`_canonicalTrailId`) WHERE _junction.`_canonicalParkId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        while (ufuVarC.g1()) {
            try {
                List list = (List) qjjVar.c(ufuVarC.getLong(18));
                if (list != null) {
                    list.add(new qa8(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.isNull(2) ? null : Long.valueOf(ufuVarC.getLong(2)), ufuVarC.getLong(3), ufuVarC.isNull(4) ? null : Long.valueOf(ufuVarC.getLong(4)), ufuVarC.isNull(5) ? null : Long.valueOf(ufuVarC.getLong(5)), ufuVarC.isNull(6) ? null : ufuVarC.Q0(6), ufuVarC.isNull(7) ? null : ufuVarC.Q0(7), ufuVarC.isNull(8) ? null : ufuVarC.Q0(8), ufuVarC.isNull(9) ? null : ufuVarC.Q0(9), ufuVarC.isNull(10) ? null : ufuVarC.Q0(10), ufuVarC.isNull(11) ? null : ufuVarC.Q0(11), ufuVarC.isNull(12) ? null : ufuVarC.Q0(12), ufuVarC.isNull(13) ? null : ufuVarC.Q0(13), ufuVarC.isNull(14) ? null : ufuVarC.Q0(14), ufuVarC.isNull(15) ? null : ufuVarC.Q0(15), ufuVarC.isNull(16) ? null : ufuVarC.Q0(16), ufuVarC.isNull(17) ? null : ufuVarC.Q0(17)));
                }
            } catch (Throwable th) {
                ufuVarC.close();
                throw th;
            }
        }
        ufuVarC.close();
    }

    public final void t(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 19));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_countsId`,`canonicalTrailId`,`completed`,`photo`,`review`,`track` FROM `table_trail_aspect_counts` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new ta8(ufuVarC.getLong(0), (int) ufuVarC.getLong(2), (int) ufuVarC.getLong(3), (int) ufuVarC.getLong(4), ufuVarC.getLong(1), (int) ufuVarC.getLong(5)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void u(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        int i = 0;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, HttpConstants.CR));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_extendedInfoId`,`canonicalTrailId`,`description`,`gettingThere`,`parkingFacilities`,`contactInfo`,`tips`,`accessibility`,`lowCellService`,`hasVisitations` FROM `table_trail_extended_info` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i2 = qjjVar.i();
        int i3 = 1;
        int iB = 1;
        for (int i4 = 0; i4 < i2; i4++) {
            iB = yjx.b(qjjVar, i4, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new va8(ufuVarC.getLong(i), ufuVarC.getLong(i3), ufuVarC.isNull(2) ? null : ufuVarC.Q0(2), ufuVarC.isNull(3) ? null : ufuVarC.Q0(3), ufuVarC.isNull(4) ? null : ufuVarC.Q0(4), ufuVarC.isNull(5) ? null : ufuVarC.Q0(5), ufuVarC.isNull(6) ? null : ufuVarC.Q0(6), ufuVarC.isNull(7) ? null : ufuVarC.Q0(7), ((int) ufuVarC.getLong(8)) != 0, ((int) ufuVarC.getLong(9)) != 0));
                    i3 = 1;
                    i = 0;
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void v(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 0));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_metadataId`,`canonicalTrailId`,`detailLevel`,`createdAt`,`retrievedAt`,`updatedAt`,`status`,`hideSummary` FROM `table_trail_metadata` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new wa8(ufuVarC.getLong(0), ufuVarC.getLong(1), (int) ufuVarC.getLong(2), ufuVarC.Q0(3), ufuVarC.Q0(4), ufuVarC.Q0(5), ufuVarC.Q0(6), ((int) ufuVarC.getLong(7)) != 0));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void w(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 7));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_trailRatingBreakdownId`,`canonicalTrailId`,`popularity`,`numStars1`,`numStars2`,`numStars3`,`numStars4`,`numStars5` FROM `table_trail_rating_breakdown` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new ya8(ufuVarC.getDouble(2), ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.getLong(3), ufuVarC.getLong(4), ufuVarC.getLong(5), ufuVarC.getLong(6), ufuVarC.getLong(7)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void x(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        int i = 0;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 22));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_statsActivityId`,`activityId`,`canonicalTrailId`,`difficulty`,`durationInMinutes`,`seasonStartMonth`,`seasonEndMonth`,`rating`,`visitorUsage` FROM `table_trail_stats_activity` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i2 = qjjVar.i();
        int i3 = 1;
        int iB = 1;
        for (int i4 = 0; i4 < i2; i4++) {
            iB = yjx.b(qjjVar, i4, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new za8(ufuVarC.getLong(i), ufuVarC.getLong(i3), ufuVarC.getLong(2), ufuVarC.getDouble(4), ufuVarC.getDouble(7), (int) ufuVarC.getLong(3), (int) ufuVarC.getLong(5), (int) ufuVarC.getLong(6), (int) ufuVarC.getLong(8)));
                    i3 = 1;
                    i = 0;
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void y(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new kb8(this, ofuVar, (byte) 9));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_statsGeoId`,`canonicalTrailId`,`lengthInMeters`,`elevationStartInMeters`,`elevationMaxInMeters`,`elevationGainInMeters`,`durationInMinutes`,`averageTimeToComplete`,`averageTimeToCompleteUnit` FROM `table_trail_stats_geo` WHERE `canonicalTrailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "canonicalTrailId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new ab8(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.getDouble(2), ufuVarC.getDouble(3), ufuVarC.getDouble(4), ufuVarC.getDouble(5), ufuVarC.isNull(6) ? null : Double.valueOf(ufuVarC.getDouble(6)), ufuVarC.isNull(7) ? null : ufuVarC.Q0(7), ufuVarC.isNull(8) ? null : ufuVarC.Q0(8)));
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void z(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new kb8(this, ofuVar, (byte) 1));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_trailTagId`,`trailId`,`tagName` FROM `table_trail_tags` WHERE `trailId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "trailId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new bb8(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.Q0(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }
}
