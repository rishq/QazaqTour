package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class m1v implements ztw {
    public static final yjr j;
    public static final ri6 k;
    public final String b;
    public final ut2 c;
    public final xaz d;
    public final wu2 e;
    public ri6 f;
    public qb2 h;
    public tuw g = tuw.INTERNAL;
    public long i = 0;

    static {
        fgg fggVar = fgg.c[((byte) (fgg.d.b | 2)) & 255];
        fggVar.getClass();
        yjr yjrVarI = vtw.I(mt2.a("00000000000000000000000000000000", "0000000000000000", fggVar, s42.c, false, false));
        j = yjrVarI;
        ri6 ri6VarRoot = w1i.b.root();
        ri6VarRoot.getClass();
        yjrVarI.getClass();
        k = ri6VarRoot.a(oo3.i, yjrVarI);
    }

    public m1v(String str, ut2 ut2Var, xaz xazVar, wu2 wu2Var) {
        this.b = str;
        this.c = ut2Var;
        this.d = xazVar;
        this.e = wu2Var;
    }

    @Override // defpackage.ztw
    public final vtw b() {
        boolean z;
        ri6 ri6Var;
        String str;
        t01 t01Var;
        ri6 ri6VarA;
        ri6 ri6VarCurrent = this.f;
        if (ri6VarCurrent == null) {
            ri6VarCurrent = ri6.current();
        }
        vtw vtwVarM = vtw.m(ri6VarCurrent);
        mt2 mt2VarA = vtwVarM.a();
        xaz xazVar = this.d;
        v9g v9gVar = xazVar.c;
        String strGenerateSpanId = v9gVar.generateSpanId();
        boolean z2 = false;
        byte b = 1;
        if (mt2VarA.f) {
            String str2 = mt2VarA.a;
            z = (mt2VarA.c.b & 2) != 0;
            ri6Var = ri6VarCurrent;
            str = str2;
        } else {
            String strGenerateTraceId = v9gVar.generateTraceId();
            if (v9gVar.generatesRandomTraceIds()) {
                if (ri6VarCurrent == w1i.b.root()) {
                    ri6VarA = k;
                } else {
                    ri6VarCurrent.getClass();
                    yjr yjrVar = j;
                    yjrVar.getClass();
                    ri6VarA = ri6VarCurrent.a(oo3.i, yjrVar);
                }
                ri6Var = ri6VarA;
                str = strGenerateTraceId;
                z = true;
            } else {
                ri6Var = ri6VarCurrent;
                str = strGenerateTraceId;
                z = false;
            }
        }
        List list = Collections.EMPTY_LIST;
        pb2 pb2Var = this.h;
        if (pb2Var == null) {
            pb2Var = o42.e;
        }
        pb2 pb2Var2 = pb2Var;
        sgu sguVar = xazVar.g;
        tuw tuwVar = this.g;
        String str3 = this.b;
        wgu wguVarShouldSample = sguVar.shouldSample(ri6Var, str, str3, tuwVar, pb2Var2, list);
        ugu uguVar = ((lt2) wguVarShouldSample).a;
        tq2 tq2Var = mt2VarA.d;
        fgg fggVar = fgg.d;
        ugu uguVar2 = ugu.RECORD_AND_SAMPLE;
        boolean zEquals = uguVar2.equals(uguVar);
        byte b2 = fggVar.b;
        byte b3 = (byte) (zEquals ? b2 | 1 : b2 & (-2));
        fgg[] fggVarArr = fgg.c;
        byte b4 = fggVarArr[b3 & 255].b;
        fgg fggVar2 = fggVarArr[((byte) (z ? b4 | 2 : b4 & (-3))) & 255];
        fggVar2.getClass();
        mt2 mt2VarA2 = mt2.a(str, strGenerateSpanId, fggVar2, tq2Var, false, xazVar.d);
        Runnable runnableB = xazVar.i.b(mt2VarA, uguVar);
        if (!ugu.RECORD_ONLY.equals(uguVar) && !uguVar2.equals(uguVar)) {
            return vtw.I(mt2VarA2);
        }
        pb2 pb2Var3 = ((lt2) wguVarShouldSample).b;
        if (!pb2Var3.isEmpty()) {
            pb2Var3.forEach(new p42(this, b));
        }
        qb2 qb2Var = this.h;
        this.h = null;
        tuw tuwVar2 = this.g;
        dvw dvwVar = xazVar.h;
        dr4 dr4Var = xazVar.b;
        ou2 ou2Var = xazVar.e;
        long jS = this.i;
        if (vtwVarM instanceof l1v) {
            t01Var = ((l1v) vtwVarM).f;
        } else {
            Logger logger = l1v.v;
            z2 = true;
            t01Var = new t01(dr4Var, dr4Var.d(), dr4Var.s());
        }
        if (jS == 0) {
            jS = z2 ? t01Var.a : (((dr4) t01Var.c).s() - t01Var.b) + t01Var.a;
        }
        l1v l1vVar = new l1v(mt2VarA2, str3, this.c, tuwVar2, vtwVarM.a(), this.e, dvwVar, t01Var, ou2Var, qb2Var, jS, runnableB);
        if (dvwVar.l()) {
            dvwVar.V0(ri6VarCurrent, l1vVar);
        }
        return l1vVar;
    }

    @Override // defpackage.ztw
    public ztw c() {
        this.f = w1i.b.root();
        return this;
    }

    @Override // defpackage.ztw
    public ztw h(long j2) {
        if (j2 >= 0 && TimeUnit.NANOSECONDS != null) {
            this.i = j2;
        }
        return this;
    }

    @Override // defpackage.ztw
    public ztw m(tuw tuwVar) {
        if (tuwVar == null) {
            return this;
        }
        this.g = tuwVar;
        return this;
    }

    @Override // defpackage.ztw
    public ztw t(ri6 ri6Var) {
        this.f = ri6Var;
        return this;
    }
}
