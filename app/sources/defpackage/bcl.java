package defpackage;

import android.view.ViewConfiguration;
import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bcl extends l5n {
    public final s0f f;
    public final sm3 g;
    public y1x h;

    public bcl(uzu uzuVar, s0f s0fVar, y61 y61Var, j39 j39Var) {
        super(uzuVar, y61Var, j39Var);
        this.f = s0fVar;
        this.g = ut3.I(Integer.MAX_VALUE, null, null, 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object f(bcl bclVar, els elsVar, bls blsVar, uzu uzuVar, els elsVar2, long j, yk6 yk6Var) {
        acl aclVar;
        uzu uzuVar2;
        els elsVar3;
        bcl bclVar2;
        els elsVar4;
        bls blsVar2;
        boolean z;
        if (yk6Var instanceof acl) {
            aclVar = (acl) yk6Var;
            int i = aclVar.n;
            if ((i & Level.ALL_INT) != 0) {
                aclVar.n = i - Level.ALL_INT;
            } else {
                aclVar = new acl(yk6Var);
            }
        } else {
            aclVar = new acl(yk6Var);
        }
        Object objZ = aclVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aclVar.n;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objZ);
            if (j < 0) {
                return Boolean.FALSE;
            }
            wdj wdjVar = new wdj((Object) bclVar, continuation, (byte) 10);
            aclVar.h = bclVar;
            aclVar.i = elsVar;
            aclVar.j = blsVar;
            uzuVar2 = uzuVar;
            aclVar.k = uzuVar2;
            elsVar3 = elsVar2;
            aclVar.l = elsVar3;
            aclVar.n = 1;
            objZ = isi.Z(j, wdjVar, aclVar);
            if (objZ == vo6Var) {
                return vo6Var;
            }
            bclVar2 = bclVar;
            elsVar4 = elsVar;
            blsVar2 = blsVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            els elsVar5 = aclVar.l;
            uzu uzuVar3 = aclVar.k;
            blsVar2 = aclVar.j;
            elsVar4 = aclVar.i;
            bcl bclVar3 = aclVar.h;
            hzg.W(objZ);
            elsVar3 = elsVar5;
            uzuVar2 = uzuVar3;
            bclVar2 = bclVar3;
        }
        xbl xblVar = (xbl) objZ;
        if (xblVar != null) {
            boolean z2 = ((xbl) elsVar4.b).c;
            long j2 = xblVar.a;
            elsVar4.b = new xbl(j2, xblVar.b, z2);
            blsVar2.b = uzuVar2.i(uzuVar2.e(j2));
            elsVar3.b = p45.a(30, 0.0f, 0.0f);
            zk60 zk60Var = bclVar2.e;
            long j3 = xblVar.b;
            long j4 = xblVar.a;
            ((je20) zk60Var.c).a(j3, Float.intBitsToFloat((int) (j4 >> 32)));
            ((je20) zk60Var.d).a(j3, Float.intBitsToFloat((int) (j4 & 4294967295L)));
            z = !s7j.J(blsVar2.b);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static xbl j(sm3 sm3Var) {
        xbl xblVar = null;
        olv olvVarA = slv.a(new m5n(new vbl(sm3Var, (byte) 0), null));
        while (olvVarA.hasNext()) {
            xbl xblVarA = (xbl) olvVarA.next();
            if (xblVar != null) {
                xblVarA = xblVar.a(xblVarA);
            }
            xblVar = xblVarA;
        }
        return xblVar;
    }

    public final float d(szu szuVar, float f) {
        uzu uzuVar = this.a;
        long jH = uzuVar.h(uzuVar.d(f));
        uzu uzuVar2 = szuVar.a;
        return uzuVar.g(uzuVar.e(uzuVar2.c(uzuVar2.k, jH, 1)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0160, code lost:
    
        if (r5.b.invoke(r0, r9) == r10) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.uzu r20, defpackage.xbl r21, float r22, float r23, defpackage.yk6 r24) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bcl.e(uzu, xbl, float, float, yk6):java.lang.Object");
    }

    public final boolean g(msq msqVar) {
        long j;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.f.c;
        float f = -viewConfiguration.getScaledVerticalScrollFactor();
        float f2 = -viewConfiguration.getScaledHorizontalScrollFactor();
        List list = msqVar.a;
        z1o z1oVar = new z1o(0L);
        int size = list.size();
        boolean zD = false;
        int i = 0;
        while (true) {
            j = z1oVar.a;
            if (i >= size) {
                break;
            }
            z1oVar = new z1o(z1o.i(j, ((ssq) list.get(i)).j));
            i++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f)) & 4294967295L);
        uzu uzuVar = this.a;
        float fI = uzuVar.i(uzuVar.e(jFloatToRawIntBits));
        if (fI != 0.0f) {
            ozu ozuVar = uzuVar.a;
            zD = fI > 0.0f ? ozuVar.d() : ozuVar.c();
        }
        if (zD) {
            return !(this.g.mo44trySendJP2dKIU(new xbl(jFloatToRawIntBits, ((ssq) CollectionsKt.U(msqVar.a)).b, false)) instanceof rh4);
        }
        return this.d;
    }

    public final void h(msq msqVar, nsq nsqVar, long j) {
        if (msqVar.f == 6) {
            List list = msqVar.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((ssq) list.get(i)).b()) {
                    return;
                }
            }
            if (nsqVar == nsq.Initial && this.d) {
                g(msqVar);
                l5n.a(msqVar);
            }
            if (nsqVar == nsq.Main && !this.d && g(msqVar)) {
                l5n.a(msqVar);
            }
        }
    }

    public final void i(to6 to6Var) {
        if (this.h == null) {
            this.h = ln1.f0(to6Var, null, null, new ibd(this, null, (byte) 11), 3);
        }
    }
}
