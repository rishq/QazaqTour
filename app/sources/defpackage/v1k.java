package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v1k extends jal implements ke10 {
    public final lqh A;
    public final jp8 B;
    public final q0b C;
    public final io6 D;
    public final tfj E;
    public final k930 F;
    public final ya30 s;
    public final mu6 t;
    public final z930 u;
    public final m45 v;
    public final rgk w;
    public final opv x;
    public final ucj y;
    public final c6j z;

    public v1k(ya30 ya30Var, mu6 mu6Var, z930 z930Var, m45 m45Var, rgk rgkVar, opv opvVar, ucj ucjVar, c6j c6jVar, lqh lqhVar, jp8 jp8Var, q0b q0bVar, io6 io6Var, tfj tfjVar) {
        ya30Var.getClass();
        mu6Var.getClass();
        ucjVar.getClass();
        io6Var.getClass();
        tfjVar.getClass();
        this.s = ya30Var;
        this.t = mu6Var;
        this.u = z930Var;
        this.v = m45Var;
        this.w = rgkVar;
        this.x = opvVar;
        this.y = ucjVar;
        this.z = c6jVar;
        this.A = lqhVar;
        this.B = jp8Var;
        this.C = q0bVar;
        this.D = io6Var;
        this.E = tfjVar;
        this.F = new k930((byte) 12);
        ln1.D0(new nhn(cn1.j(rgkVar.g, h.b).w(tvu.a), (byte) 0).E(q0bVar).w(q0bVar), "MapLayerDownloadWorker", "Error observeMapLayerDownloads", null, new m1k(this, (byte) 0), 4);
    }

    public final zd5 a0(long j, String str) {
        tfj.h(this.E, "MapLayerDownloadWorker", cy3.i(j, "deleteMapLayerDownload mapLocalId=", " layerUid=", str), null, null, null, 28);
        opv opvVar = this.x;
        byte b = 3;
        return new zd5(new fin(new be5(((qty) ((ya30) opvVar.b)).f(j), new au6(new xb8((byte) 27), (byte) 11), b).q(new au6(new uk(str, (byte) 18), (byte) 12)), new au6(new x32(j, (Object) str, (Object) opvVar, (byte) 7), HttpConstants.CR)).k((q0b) opvVar.e), new de5(new zek(this, j, b), (byte) 2), (byte) 0);
    }

    public final ycd b0(List list) {
        list.getClass();
        qty qtyVar = (qty) this.s;
        return p45.G(new nfd(new q1k(qtyVar.c(), this, (byte) 0), new q1k(qtyVar.b(), this, (byte) 1), new ay5((Object) list, (Object) this, (Continuation) null, (byte) 2)), this.D);
    }

    public final bfw c0(long j) {
        qty qtyVar = (qty) this.s;
        return new bfw(new bfw(ddw.f(Boolean.valueOf(uq50.p(qtyVar.e))), new s3x(new fmy((byte) 8), (byte) 15), (byte) 0), new s3x(new bz0((Object) qtyVar, j, (byte) 19), (byte) 16), (byte) 1);
    }

    public final ymk d0(s0k s0kVar, fdk fdkVar, olw olwVar) {
        s0kVar.getClass();
        fdkVar.getClass();
        s0k s0kVarO = s0kVar.o();
        qty qtyVar = (qty) this.s;
        qtyVar.getClass();
        return new ymk(new tmk(new kty((Object) qtyVar, (Object) s0kVarO, (byte) 0)), new api(new ai((Object) olwVar, (Object) this, (Object) fdkVar, (Object) s0kVar, (byte) 25), (byte) 15));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009c, code lost:
    
        if (defpackage.p45.m(r10, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e0(defpackage.fdk r11, defpackage.yk6 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.t1k
            if (r0 == 0) goto L13
            r0 = r12
            t1k r0 = (defpackage.t1k) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            t1k r0 = new t1k
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2c
            defpackage.hzg.W(r12)
            goto L9f
        L2c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r5
        L32:
            y50 r11 = r0.i
            fdk r2 = r0.h
            defpackage.hzg.W(r12)
            r9 = r12
            r12 = r11
            r11 = r2
            r2 = r9
            goto L5c
        L3e:
            defpackage.hzg.W(r12)
            jp8 r12 = r10.B
            y50 r12 = r12.a()
            long r6 = r11.c()
            r0.h = r11
            r0.i = r12
            r0.l = r4
            ya30 r2 = r10.s
            qty r2 = (defpackage.qty) r2
            java.lang.Object r2 = r2.e(r6, r0)
            if (r2 != r1) goto L5c
            goto L9e
        L5c:
            java.util.List r2 = (java.util.List) r2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L69:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L88
            java.lang.Object r6 = r2.next()
            r7 = r6
            s0k r7 = (defpackage.s0k) r7
            java.lang.String r7 = r7.g()
            java.lang.String r8 = r12.getLayerUid()
            boolean r7 = kotlin.jvm.internal.Intrinsics.f(r7, r8)
            if (r7 == 0) goto L69
            r4.add(r6)
            goto L69
        L88:
            java.lang.Object r12 = kotlin.collections.CollectionsKt.U(r4)
            s0k r12 = (defpackage.s0k) r12
            ymk r10 = r10.d0(r12, r11, r5)
            r0.h = r5
            r0.i = r5
            r0.l = r3
            java.lang.Object r10 = defpackage.p45.m(r10, r0)
            if (r10 != r1) goto L9f
        L9e:
            return r1
        L9f:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1k.e0(fdk, yk6):java.lang.Object");
    }

    public final ank f0(fdk fdkVar, String str, String str2, olw olwVar, cx0 cx0Var) {
        str.getClass();
        str2.getClass();
        return new ank(this.t.b(fdkVar, str, str2), new api(new gk(olwVar, this, fdkVar, cx0Var, new hvp("MapLayerDownloadWorker", "createMapLayerDownload"), (byte) 7), (byte) 16), (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object g0(long j, long j2, long j3, yk6 yk6Var) {
        u1k u1kVar;
        if (yk6Var instanceof u1k) {
            u1kVar = (u1k) yk6Var;
            int i = u1kVar.j;
            if ((i & Level.ALL_INT) != 0) {
                u1kVar.j = i - Level.ALL_INT;
            } else {
                u1kVar = new u1k(this, yk6Var);
            }
        } else {
            u1kVar = new u1k(this, yk6Var);
        }
        Object objO = u1kVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u1kVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            StringBuilder sbP = fbu.p(j, "updateMapLayerDownload: mapLocalId: ", ", newMapLocalId: ");
            sbP.append(j2);
            sbP.append(", newMapRemoteId: ");
            sbP.append(j3);
            tfj.i(this.E, "MapLayerDownloadWorker", sbP.toString(), null, 12);
            qty qtyVar = (qty) this.s;
            oh4 oh4VarC = ued.c(cn1.i(qtyVar.f(j).m()), new pty(null, qtyVar, j2, j3));
            u1kVar.j = 1;
            objO = cn3.O(oh4VarC, u1kVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        if (((Unit) objO) == null) {
            tfj.h(this.E, "MapLayerDownloadWorker", "updateMapLayerDownload failed to complete", null, null, null, 28);
        }
        return Unit.a;
    }
}
