package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jfz extends l5n {
    public final sm3 f;
    public y1x g;

    public jfz(uzu uzuVar, y61 y61Var, j39 j39Var) {
        super(uzuVar, y61Var, j39Var);
        this.f = ut3.I(Integer.MAX_VALUE, null, null, 6);
    }

    public static hfz h(sm3 sm3Var) {
        hfz hfzVar = null;
        olv olvVarA = slv.a(new m5n(new vbl(sm3Var, (byte) 1), null));
        while (olvVarA.hasNext()) {
            hfz hfzVarA = (hfz) olvVarA.next();
            if (hfzVar != null) {
                hfzVarA = hfzVar.a(hfzVarA);
            }
            hfzVar = hfzVarA;
        }
        return hfzVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d7, code lost:
    
        if (r16.b.invoke(r0, r6) == r7) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.uzu r17, defpackage.hfz r18, defpackage.yk6 r19) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jfz.d(uzu, hfz, yk6):java.lang.Object");
    }

    public final boolean e(msq msqVar) {
        boolean z;
        boolean z2;
        boolean z3;
        sm3 sm3Var;
        uzu uzuVar;
        ssq ssqVar = (ssq) CollectionsKt.firstOrNull(msqVar.a);
        if (ssqVar != null) {
            List list = ssqVar.m;
            if (list == null) {
                list = y9a.b;
            }
            int size = list.size();
            int i = 0;
            z3 = false;
            while (true) {
                sm3Var = this.f;
                uzuVar = this.a;
                if (i >= size) {
                    break;
                }
                uuf uufVar = (uuf) list.get(i);
                long j = uufVar.d ^ (-9223372034707292160L);
                if (!(uzuVar.i(uzuVar.e(j)) == 0.0f)) {
                    z3 = !(sm3Var.mo44trySendJP2dKIU(new hfz(j, uufVar.a, false)) instanceof rh4) || z3;
                }
                i++;
            }
            z = true;
            z2 = false;
            long j2 = ssqVar.l ^ (-9223372034707292160L);
            boolean z4 = msqVar.f == 12;
            if (!(uzuVar.i(uzuVar.e(j2)) == 0.0f) || z4) {
                if (!(sm3Var.mo44trySendJP2dKIU(new hfz(j2, ssqVar.b, z4)) instanceof rh4) || z3) {
                    z3 = true;
                }
            }
            return (!z3 || this.d) ? z : z2;
        }
        z = true;
        z2 = false;
        z3 = z2;
        if (z3) {
        }
    }

    public final void f(msq msqVar, nsq nsqVar, long j) {
        int i = msqVar.f;
        if (i == 10 || i == 11 || i == 12) {
            List list = msqVar.a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((ssq) list.get(i2)).b()) {
                    return;
                }
            }
            if (nsqVar == nsq.Initial && this.d) {
                e(msqVar);
                l5n.a(msqVar);
            }
            if (nsqVar == nsq.Main && !this.d && e(msqVar)) {
                l5n.a(msqVar);
            }
        }
    }

    public final void g(to6 to6Var) {
        if (this.g == null) {
            this.g = ln1.f0(to6Var, null, null, new c1w(this, null, (byte) 5), 3);
        }
    }
}
