package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tmb {
    public final dte a;
    public final j6b b;
    public final s5a c;
    public final ctx d;
    public final q9t e;

    public tmb(dte dteVar, j6b j6bVar, s5a s5aVar, ctx ctxVar, q9t q9tVar) {
        dteVar.getClass();
        j6bVar.getClass();
        s5aVar.getClass();
        ctxVar.getClass();
        q9tVar.getClass();
        this.a = dteVar;
        this.b = j6bVar;
        this.c = s5aVar;
        this.d = ctxVar;
        this.e = q9tVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        rmb rmbVar;
        mjr mjrVar;
        if (yk6Var instanceof rmb) {
            rmbVar = (rmb) yk6Var;
            int i = rmbVar.k;
            if ((i & Level.ALL_INT) != 0) {
                rmbVar.k = i - Level.ALL_INT;
            } else {
                rmbVar = new rmb(this, yk6Var);
            }
        } else {
            rmbVar = new rmb(this, yk6Var);
        }
        Object objF = rmbVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rmbVar.k;
        j6b j6bVar = this.b;
        if (i2 == 0) {
            hzg.W(objF);
            njr njrVar = njr.h;
            rmbVar.k = 1;
            objF = j6bVar.f(njrVar, rmbVar);
            if (objF != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objF);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mjrVar = rmbVar.h;
            hzg.W(objF);
        }
        return Boolean.valueOf(mjrVar == mjr.Treatment);
        mjr mjrVar2 = (mjr) objF;
        njr njrVar2 = njr.h;
        rmbVar.h = mjrVar2;
        rmbVar.k = 2;
        if (j6bVar.i(njrVar2, rmbVar) != vo6Var) {
            mjrVar = mjrVar2;
            return Boolean.valueOf(mjrVar == mjr.Treatment);
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(nnx nnxVar, yk6 yk6Var) {
        smb smbVar;
        boolean z;
        int i;
        if (yk6Var instanceof smb) {
            smbVar = (smb) yk6Var;
            int i2 = smbVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                smbVar.k = i2 - Level.ALL_INT;
            } else {
                smbVar = new smb(this, yk6Var);
            }
        } else {
            smbVar = new smb(this, yk6Var);
        }
        Object objB = smbVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = smbVar.k;
        if (i3 == 0) {
            hzg.W(objB);
            j2t j2tVar = new j2t(i2t.Retention30, f2t.Explore);
            smbVar.h = nnxVar;
            smbVar.k = 1;
            objB = this.e.b(j2tVar, smbVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nnxVar = smbVar.h;
            hzg.W(objB);
        }
        g7b g7bVar = (g7b) objB;
        if (g7bVar == null) {
            return null;
        }
        rkx rkxVar = g7bVar.a;
        rkxVar.getClass();
        qkx qkxVar = rkxVar.c;
        if (qkxVar == null) {
            z = false;
        } else if (qkxVar instanceof pkx) {
            z = true;
        } else if (qkxVar instanceof kkx) {
            z = ((kkx) qkxVar).a;
        } else {
            z = false;
        }
        apy apyVarF = dpy.f(mri.J(g7bVar.b, true));
        n6a n6aVar = new n6a(nnxVar);
        bpy bpyVar = new bpy(z ? R.string.explore_retention_banner_trial_title : R.string.explore_retention_banner_active_title);
        if (nnxVar.equals(mnx.INSTANCE)) {
            i = R.string.explore_retention_banner_plus_subtitle;
        } else {
            if (!nnxVar.equals(lnx.INSTANCE)) {
                k530.a();
                return null;
            }
            i = R.string.explore_retention_banner_peak_subtitle;
        }
        return new pmb(new k6a(n6aVar, bpyVar, dpy.e(i, apyVarF), dpy.e(z ? R.string.explore_retention_banner_trial_cta : R.string.explore_retention_banner_active_cta, apyVarF)), new lmb(rkxVar), new jmb(rkxVar), new imb(new kec(g7bVar)));
    }
}
