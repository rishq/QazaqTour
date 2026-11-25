package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ov7 {
    public final zk60 a;
    public final yza b;
    public final s0o c;
    public final ofy d;
    public final bov e;
    public final gma f;

    public ov7(zk60 zk60Var, yza yzaVar, s0o s0oVar, ofy ofyVar, bov bovVar, gma gmaVar) {
        yzaVar.getClass();
        s0oVar.getClass();
        ofyVar.getClass();
        bovVar.getClass();
        gmaVar.getClass();
        this.a = zk60Var;
        this.b = yzaVar;
        this.c = s0oVar;
        this.d = ofyVar;
        this.e = bovVar;
        this.f = gmaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, it7 it7Var, yk6 yk6Var) {
        lv7 lv7Var;
        if (yk6Var instanceof lv7) {
            lv7Var = (lv7) yk6Var;
            int i = lv7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                lv7Var.j = i - Level.ALL_INT;
            } else {
                lv7Var = new lv7(this, yk6Var);
            }
        } else {
            lv7Var = new lv7(this, yk6Var);
        }
        Object objA = lv7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lv7Var.j;
        if (i2 == 0) {
            hzg.W(objA);
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new ot7(vzd.m((cuq) it.next())));
            }
            pt7 pt7Var = new pt7(((int) it7Var.a) + "x" + ((int) it7Var.b), arrayList);
            lv7Var.j = 1;
            objA = this.f.a(pt7Var, lv7Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        String strF = ((lbt) objA).a.g.f("location");
        jt7 jt7Var = jt7.RoutePreview;
        jt7Var.getClass();
        return strF != null ? new yue(strF, jt7Var, 0) : new xue(jt7Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(List list, yk6 yk6Var) throws Throwable {
        mv7 mv7Var;
        Object objA;
        if (yk6Var instanceof mv7) {
            mv7Var = (mv7) yk6Var;
            int i = mv7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                mv7Var.j = i - Level.ALL_INT;
            } else {
                mv7Var = new mv7(this, yk6Var);
            }
        } else {
            mv7Var = new mv7(this, yk6Var);
        }
        Object obj = mv7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mv7Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            g60 g60Var = new g60(this, list, continuation, (byte) 14);
            qx5 qx5Var = new qx5((Object) this, continuation, (byte) 26);
            mv7Var.j = 1;
            objA = this.b.a(g60Var, qx5Var, mv7Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return (zue) objA;
        }
        throw thB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (r11 == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.util.List r8, defpackage.it7 r9, defpackage.jt7 r10, defpackage.yk6 r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof defpackage.nv7
            if (r0 == 0) goto L13
            r0 = r11
            nv7 r0 = (defpackage.nv7) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            nv7 r0 = new nv7
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2f
            jt7 r10 = r0.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L2c
            goto L60
        L2c:
            r0 = move-exception
            r8 = r0
            goto L7c
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L36:
            jt7 r10 = r0.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L2c
            goto L74
        L3c:
            defpackage.hzg.W(r11)
            ect r11 = defpackage.gct.c     // Catch: java.lang.Throwable -> L2c
            s0o r11 = r7.c     // Catch: java.lang.Throwable -> L2c
            boolean r11 = r11.isConnected()     // Catch: java.lang.Throwable -> L2c
            if (r11 == 0) goto L79
            int[] r11 = defpackage.kv7.a     // Catch: java.lang.Throwable -> L2c
            int r2 = r10.ordinal()     // Catch: java.lang.Throwable -> L2c
            r11 = r11[r2]     // Catch: java.lang.Throwable -> L2c
            if (r11 == r4) goto L69
            if (r11 != r3) goto L63
            r0.h = r10     // Catch: java.lang.Throwable -> L2c
            r0.k = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r11 = r7.b(r8, r0)     // Catch: java.lang.Throwable -> L2c
            if (r11 != r1) goto L60
            goto L73
        L60:
            zue r11 = (defpackage.zue) r11     // Catch: java.lang.Throwable -> L2c
            goto L76
        L63:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L2c
            r8.<init>()     // Catch: java.lang.Throwable -> L2c
            throw r8     // Catch: java.lang.Throwable -> L2c
        L69:
            r0.h = r10     // Catch: java.lang.Throwable -> L2c
            r0.k = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r11 = r7.a(r8, r9, r0)     // Catch: java.lang.Throwable -> L2c
            if (r11 != r1) goto L74
        L73:
            return r1
        L74:
            zue r11 = (defpackage.zue) r11     // Catch: java.lang.Throwable -> L2c
        L76:
            ect r8 = defpackage.gct.c     // Catch: java.lang.Throwable -> L2c
            goto L83
        L79:
            com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException r8 = com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException.b     // Catch: java.lang.Throwable -> L2c
            throw r8     // Catch: java.lang.Throwable -> L2c
        L7c:
            ect r9 = defpackage.gct.c
            fct r11 = new fct
            r11.<init>(r8)
        L83:
            java.lang.Throwable r3 = defpackage.gct.b(r11)
            if (r3 != 0) goto L8c
            zue r11 = (defpackage.zue) r11
            goto Lc0
        L8c:
            ofy r7 = r7.d
            tfj r0 = r7.a()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Error fetching route "
            r7.<init>(r8)
            r7.append(r10)
            java.lang.String r8 = " static image"
            r7.append(r8)
            java.lang.String r2 = r7.toString()
            r5 = 0
            r6 = 24
            java.lang.String r1 = "CustomRoutesStaticImagesRepositoryImpl"
            r4 = 0
            defpackage.tfj.k(r0, r1, r2, r3, r4, r5, r6)
            com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException r7 = com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException.b
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto Lb9
            cue r7 = defpackage.cue.a
            goto Lbb
        Lb9:
            bue r7 = defpackage.bue.a
        Lbb:
            wue r11 = new wue
            r11.<init>(r7, r10)
        Lc0:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov7.c(java.util.List, it7, jt7, yk6):java.lang.Object");
    }
}
