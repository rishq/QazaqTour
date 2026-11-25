package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.community.service.privacy.a;
import com.google.gson.Gson;
import java.io.Serializable;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ba20 extends jal implements sb10, u620, g2h {
    public final vax A;
    public final q0b B;
    public final gif C;
    public final io6 D;
    public final un8 E;
    public final s0o F;
    public final m4w G;
    public final m4w H;
    public final elv I;
    public final v78 s;
    public final IAllTrailsService t;
    public final hm2 u;
    public final g0r v;
    public final Gson w;
    public final yct x;
    public final hz0 y;
    public final vlf z;

    public ba20(v78 v78Var, IAllTrailsService iAllTrailsService, hm2 hm2Var, g0r g0rVar, Gson gson, yct yctVar, hz0 hz0Var, vlf vlfVar, vax vaxVar, q0b q0bVar, gif gifVar, io6 io6Var, un8 un8Var, s0o s0oVar) {
        this.s = v78Var;
        this.t = iAllTrailsService;
        this.u = hm2Var;
        this.v = g0rVar;
        this.w = gson;
        this.x = yctVar;
        this.y = hz0Var;
        this.z = vlfVar;
        this.A = vaxVar;
        this.B = q0bVar;
        this.C = gifVar;
        this.D = io6Var;
        this.E = un8Var;
        this.F = s0oVar;
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        this.G = m4wVarC;
        this.H = m4wVarC;
        this.I = new elv();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a0(String str, yk6 yk6Var) {
        x920 x920Var;
        if (yk6Var instanceof x920) {
            x920Var = (x920) yk6Var;
            int i = x920Var.j;
            if ((i & Level.ALL_INT) != 0) {
                x920Var.j = i - Level.ALL_INT;
            } else {
                x920Var = new x920(this, yk6Var);
            }
        } else {
            x920Var = new x920(this, yk6Var);
        }
        Object objN = x920Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x920Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objN);
                str.getClass();
                tew tewVarF0 = f0(this.t.getUserBySlug(str).A(), "userSlug ".concat(str));
                x920Var.j = 1;
                objN = p45.n(tewVarF0, x920Var);
                if (objN == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objN);
            }
            return new Long(((wq10) objN).getRemoteId());
        } catch (Exception unused) {
            y.c("UserWorker", "Failed to retrieveAndStoreUserBySlug", true);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b0(yk6 yk6Var) {
        y920 y920Var;
        if (yk6Var instanceof y920) {
            y920Var = (y920) yk6Var;
            int i = y920Var.j;
            if ((i & Level.ALL_INT) != 0) {
                y920Var.j = i - Level.ALL_INT;
            } else {
                y920Var = new y920(this, yk6Var);
            }
        } else {
            y920Var = new y920(this, yk6Var);
        }
        Object objM = y920Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y920Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                nw3 nw3VarI = cn1.i(c0(this.u.k.p()));
                y920Var.j = 1;
                objM = cn3.M(nw3VarI, y920Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objM);
            }
            wq10 wq10Var = (wq10) objM;
            ect ectVar = gct.c;
            return wq10Var;
        } catch (NoSuchElementException e) {
            y.a("UserWorker", "getCurrentUserAsync failure");
            ect ectVar2 = gct.c;
            return new fct(e);
        }
    }

    public final ehn c0(long j) {
        return new vf3(new n63((Object) this, j, (byte) 5), (byte) 2).E(this.B).w(this.C);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d0(long j, yk6 yk6Var) {
        z920 z920Var;
        if (yk6Var instanceof z920) {
            z920Var = (z920) yk6Var;
            int i = z920Var.j;
            if ((i & Level.ALL_INT) != 0) {
                z920Var.j = i - Level.ALL_INT;
            } else {
                z920Var = new z920(this, yk6Var);
            }
        } else {
            z920Var = new z920(this, yk6Var);
        }
        Object objO = z920Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z920Var.j;
        if (i2 == 0) {
            hzg.W(objO);
            ehn ehnVarC0 = c0(j);
            z920Var.j = 1;
            objO = p45.o(ehnVarC0, k6l.FIRST, z920Var);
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
        objO.getClass();
        return objO;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    public final g420 e0() {
        erw erwVar;
        a privacyPreferenceLevel;
        a privacyPreferenceLevel2;
        a privacyPreferenceLevel3;
        a privacyPreferenceLevel4;
        a privacyPreferenceLevel5;
        a privacyPreferenceLevel6;
        a privacyPreferenceLevel7;
        mt10 mt10VarR = this.s.d.R();
        lt10 lt10VarA = mt10VarR.a(PrivacyPreferenceType.YourCommunity.INSTANCE);
        isy isyVar = null;
        isy isyVar2 = (lt10VarA == null || (privacyPreferenceLevel7 = lt10VarA.getPrivacyPreferenceLevel()) == null) ? null : new isy(l7r.a(privacyPreferenceLevel7));
        lt10 lt10VarA2 = mt10VarR.a(PrivacyPreferenceType.CommunityFollowerRequests.INSTANCE);
        if (lt10VarA2 == null || (privacyPreferenceLevel6 = lt10VarA2.getPrivacyPreferenceLevel()) == null) {
            erwVar = null;
        } else {
            Boolean boolValueOf = privacyPreferenceLevel6 instanceof a.C0032a ? Boolean.valueOf(((a.C0032a) privacyPreferenceLevel6).getValue()) : null;
            if (boolValueOf != null) {
                erwVar = new erw(boolValueOf);
            } else {
                erwVar = null;
            }
        }
        lt10 lt10VarA3 = mt10VarR.a(PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE);
        isy isyVar3 = (lt10VarA3 == null || (privacyPreferenceLevel5 = lt10VarA3.getPrivacyPreferenceLevel()) == null) ? null : new isy(l7r.a(privacyPreferenceLevel5));
        lt10 lt10VarA4 = mt10VarR.a(PrivacyPreferenceType.RecordingsDefault.INSTANCE);
        isy isyVar4 = (lt10VarA4 == null || (privacyPreferenceLevel4 = lt10VarA4.getPrivacyPreferenceLevel()) == null) ? null : new isy(l7r.a(privacyPreferenceLevel4));
        lt10 lt10VarA5 = mt10VarR.a(PrivacyPreferenceType.MapsDefault.INSTANCE);
        isy isyVar5 = (lt10VarA5 == null || (privacyPreferenceLevel3 = lt10VarA5.getPrivacyPreferenceLevel()) == null) ? null : new isy(l7r.a(privacyPreferenceLevel3));
        lt10 lt10VarA6 = mt10VarR.a(PrivacyPreferenceType.ListsDefault.INSTANCE);
        isy isyVar6 = (lt10VarA6 == null || (privacyPreferenceLevel2 = lt10VarA6.getPrivacyPreferenceLevel()) == null) ? null : new isy(l7r.a(privacyPreferenceLevel2));
        lt10 lt10VarA7 = mt10VarR.a(PrivacyPreferenceType.WaypointsDefault.INSTANCE);
        if (lt10VarA7 != null && (privacyPreferenceLevel = lt10VarA7.getPrivacyPreferenceLevel()) != null) {
            isyVar = new isy(l7r.a(privacyPreferenceLevel));
        }
        return new g420(new zdr(isyVar2), erwVar, new sh6(isyVar3, isyVar4, isyVar5, isyVar6, isyVar));
    }

    public final tew f0(ljn ljnVar, String str) {
        return new tew(new bfw(ljnVar.l(tvu.b).g(tvu.c), new w920(new z320(this, str, (byte) 6)), (byte) 0), new qbz(new agy(str, (byte) 17), (byte) 20), (byte) 1);
    }

    public final tew g0(long j) {
        return f0(this.t.getUser(j).A(), "userRemoteId " + j);
    }

    public final vf3 h0(boolean z) {
        this.G.a(Boolean.valueOf(z));
        return new vf3(new f2b(this, z), (byte) 2);
    }

    public final qhn i0(wq10 wq10Var) {
        wq10Var.getClass();
        return new iin(new qq5(this, wq10Var, (byte) 5)).E(tvu.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Serializable j0(wq10 wq10Var, yk6 yk6Var) {
        aa20 aa20Var;
        if (yk6Var instanceof aa20) {
            aa20Var = (aa20) yk6Var;
            int i = aa20Var.k;
            if ((i & Level.ALL_INT) != 0) {
                aa20Var.k = i - Level.ALL_INT;
            } else {
                aa20Var = new aa20(this, yk6Var);
            }
        } else {
            aa20Var = new aa20(this, yk6Var);
        }
        Object objM = aa20Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aa20Var.k;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                y.a("UserWorker", "updateCurrentUserAsync for: " + wq10Var);
                nw3 nw3VarI = cn1.i(i0(wq10Var));
                aa20Var.h = wq10Var;
                aa20Var.k = 1;
                objM = cn3.M(nw3VarI, aa20Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wq10Var = aa20Var.h;
                hzg.W(objM);
            }
            wq10 wq10Var2 = (wq10) objM;
            ect ectVar = gct.c;
            return wq10Var2;
        } catch (NoSuchElementException e) {
            y.a("UserWorker", "updateCurrentUserAsync failure: " + wq10Var);
            ect ectVar2 = gct.c;
            return new fct(e);
        }
    }
}
