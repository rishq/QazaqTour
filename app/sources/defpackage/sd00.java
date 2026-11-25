package defpackage;

import com.qazaqtour.infra.db.database.user.UserDatabase;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sd00 {
    public final rd00 a;
    public final UserDatabase b;
    public final io6 c;
    public final qvu d;

    public sd00(rd00 rd00Var, UserDatabase userDatabase, io6 io6Var, qvu qvuVar) {
        rd00Var.getClass();
        userDatabase.getClass();
        io6Var.getClass();
        qvuVar.getClass();
        this.a = rd00Var;
        this.b = userDatabase;
        this.c = io6Var;
        this.d = qvuVar;
    }

    public final pd00 a(long j) {
        wq10 wq10VarZ;
        xd00 xd00VarA = this.b.Q().a(j);
        if (xd00VarA == null) {
            return null;
        }
        af00 af00VarW = wgj.W(xd00VarA);
        pd00 pd00VarJ = c88.j(af00VarW);
        pd00VarJ.getClass();
        d(pd00VarJ, af00VarW);
        v78 v78Var = (v78) this.a;
        ca20 ca20VarR = v78Var.x.r(af00VarW.i);
        if (ca20VarR != null && (wq10VarZ = v78Var.z(ca20VarR, false)) != null) {
            pd00VarJ.setUser(wq10VarZ);
        }
        return pd00VarJ;
    }

    public final pd00 b(long j) {
        wq10 wq10VarZ;
        xd00 xd00Var = (xd00) khg.x0(this.b.Q().a, true, false, new f9s(j, (byte) 24));
        if (xd00Var == null) {
            return null;
        }
        af00 af00VarW = wgj.W(xd00Var);
        pd00 pd00VarJ = c88.j(af00VarW);
        pd00VarJ.getClass();
        d(pd00VarJ, af00VarW);
        v78 v78Var = (v78) this.a;
        ca20 ca20VarR = v78Var.x.r(af00VarW.i);
        if (ca20VarR != null && (wq10VarZ = v78Var.z(ca20VarR, false)) != null) {
            pd00VarJ.setUser(wq10VarZ);
        }
        return pd00VarJ;
    }

    public final long c(pd00 pd00Var) {
        pd00Var.getClass();
        k8j location = pd00Var.getLocation();
        rd00 rd00Var = this.a;
        if (location != null && pd00Var.getLocation().getLocalId() == 0) {
            k8j location2 = pd00Var.getLocation();
            k8j location3 = pd00Var.getLocation();
            v78 v78Var = (v78) rd00Var;
            v78Var.getClass();
            if (location3 == null) {
                k530.l("insertLocation: parameter cannot be null");
                return 0L;
            }
            if (location3.getLocalId() > 0) {
                k530.l("insertLocation: locationLocalId should not be set");
                return 0L;
            }
            location2.setLocalId(v78Var.k.D(c88.c(location3)));
        }
        if (pd00Var.getUser() != null && pd00Var.getUser().getLocalId() == 0) {
            if (pd00Var.getUser().getRemoteId() != 0) {
                wq10 wq10VarA = ((v78) rd00Var).A(pd00Var.getUser().getRemoteId());
                if (wq10VarA != null) {
                    pd00Var.setUser(wq10VarA);
                }
            }
            if (pd00Var.getUser().getLocalId() == 0) {
                pd00Var.getUser().setLocalId(((v78) rd00Var).M(pd00Var.getUser()));
            }
        }
        af00 af00VarI = c88.i(pd00Var);
        if (af00VarI.d == null) {
            af00VarI.d = hyg.a();
        }
        qe00 qe00VarQ = this.b.Q();
        xd00 xd00VarA = af00VarI.a();
        qe00VarQ.getClass();
        return ((Number) khg.x0(qe00VarQ.a, false, true, new pe00(qe00VarQ, xd00VarA, (byte) 1))).longValue();
    }

    public final void d(pd00 pd00Var, af00 af00Var) {
        k8j k8jVarD;
        ubj ubjVarO = ((v78) this.a).k.o(af00Var.h);
        if (ubjVarO == null || (k8jVarD = c88.d(ubjVarO)) == null) {
            return;
        }
        if (k8jVarD.getLat() == 0.0d && k8jVarD.getLng() == 0.0d) {
            return;
        }
        pd00Var.setLocation(k8jVarD);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:6:0x0017  */
    public final void e(boolean z, v30 v30Var, pd00 pd00Var) {
        boolean z2;
        boolean z3;
        pd00Var.getClass();
        UserDatabase userDatabase = this.b;
        xd00 xd00VarA = userDatabase.Q().a(pd00Var.getLocalId());
        if (xd00VarA != null) {
            byte b = 0;
            if (z) {
                z2 = false;
            } else {
                if (!pd00Var.isMarkedForSync()) {
                    Boolean boolM = xd00VarA.m();
                    if (!(boolM != null ? boolM.booleanValue() : false)) {
                        z2 = false;
                    }
                }
                z2 = true;
            }
            pd00Var.setMarkedForSync(z2);
            if (pd00Var.isMarkedForDeletion()) {
                z3 = true;
            } else {
                Boolean boolL = xd00VarA.l();
                if (boolL != null ? boolL.booleanValue() : false) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            pd00Var.setMarkedForDeletion(z3);
            af00 af00VarI = c88.i(pd00Var);
            qe00 qe00VarQ = userDatabase.Q();
            khg.x0(qe00VarQ.a, false, true, new pe00(qe00VarQ, af00VarI.a(), b));
            if (pd00Var.isMarkedForDeletion() || v30Var == null) {
                return;
            }
            long jE = v30Var.e();
            long localId = pd00Var.getLocalId();
            ae00 ae00VarP = userDatabase.P();
            yd00 yd00Var = new yd00(jE, localId);
            ae00VarP.getClass();
            khg.x0(ae00VarP.a, false, true, new zd00(ae00VarP, yd00Var, b));
        }
    }
}
