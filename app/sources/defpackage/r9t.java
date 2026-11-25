package defpackage;

import com.typesafe.config.ConfigException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r9t {
    public final e2 a;
    public final dgn b;

    public r9t(e2 e2Var) {
        this.a = e2Var;
        this.b = null;
    }

    public static unm a(e2 e2Var, o8t o8tVar, nqp nqpVar) {
        if (qr5.g()) {
            qr5.e("*** finding '" + nqpVar + "' in " + e2Var);
        }
        nqp nqpVar2 = o8tVar.c;
        l9t l9tVarC = o8tVar.d(nqpVar).c(e2Var, new r9t(e2Var));
        o8t o8tVarD = l9tVarC.a.d(nqpVar2);
        i2 i2Var = l9tVarC.b;
        if (!(i2Var instanceof e2)) {
            p7t.k("resolved object to non-object ", e2Var, " to ", l9tVarC);
            return null;
        }
        try {
            zxm zxmVarB = b((e2) i2Var, nqpVar, null);
            return new unm((Object) new l9t(o8tVarD, (i2) zxmVarB.c), zxmVarB.d, (byte) 11);
        } catch (ConfigException.NotResolved e) {
            throw qr5.c(nqpVar, e);
        }
    }

    public static zxm b(e2 e2Var, nqp nqpVar, dgn dgnVar) {
        String str = nqpVar.a;
        nqp nqpVar2 = nqpVar.b;
        if (qr5.g()) {
            qr5.e("*** looking up '" + str + "' in " + e2Var);
        }
        i2 i2VarQ = e2Var.Q(str);
        byte b = 10;
        Object obj = null;
        dgn dgnVar2 = dgnVar == null ? new dgn(e2Var, obj, b) : new dgn(e2Var, dgnVar, b);
        byte b2 = 12;
        if (nqpVar2 == null) {
            return new zxm(i2VarQ, dgnVar2, b2);
        }
        return i2VarQ instanceof e2 ? b((e2) i2VarQ, nqpVar2, dgnVar2) : new zxm(obj, dgnVar2, b2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static dgn e(dgn dgnVar, ia6 ia6Var, i2 i2Var) {
        Object obj = dgnVar.c;
        dgn dgnVar2 = (dgn) dgnVar.d;
        ia6 ia6Var2 = (ia6) obj;
        Object obj2 = null;
        if (ia6Var2 != ia6Var) {
            throw new ConfigException.BugOrBroken("Can only replace() the top node we're resolving; had " + ia6Var2 + " on top and tried to replace " + ia6Var + " overall list was " + dgnVar, null);
        }
        ia6 ia6Var3 = dgnVar2 == null ? null : (ia6) dgnVar2.c;
        if (i2Var == 0 || !(i2Var instanceof ia6)) {
            if (ia6Var3 == null) {
                return null;
            }
            return e(dgnVar2, ia6Var3, ia6Var3.p((i2) ia6Var, null));
        }
        byte b = 10;
        if (ia6Var3 == null) {
            return new dgn((ia6) i2Var, obj2, b);
        }
        dgn dgnVarE = e(dgnVar2, ia6Var3, ia6Var3.p((i2) ia6Var, i2Var));
        return dgnVarE != null ? new dgn((ia6) i2Var, dgnVarE, b) : new dgn((ia6) i2Var, obj2, b);
    }

    public final unm c(o8t o8tVar, vnx vnxVar, int i) {
        if (qr5.g()) {
            qr5.d(o8tVar.a(), "searching for " + vnxVar);
        }
        if (qr5.g()) {
            qr5.d(o8tVar.a(), vnxVar + " - looking up relative to file it occurred in");
        }
        unm unmVarA = a(this.a, o8tVar, vnxVar.a);
        if (((l9t) unmVarA.c).b == null) {
            nqp nqpVar = vnxVar.a;
            nqpVar.getClass();
            int i2 = i;
            while (nqpVar != null && i2 > 0) {
                i2--;
                nqpVar = nqpVar.b;
            }
            if (i > 0) {
                if (qr5.g()) {
                    qr5.d(((l9t) unmVarA.c).a.a(), nqpVar + " - looking up relative to parent file");
                }
                unmVarA = a(this.a, ((l9t) unmVarA.c).a, nqpVar);
            }
            l9t l9tVar = (l9t) unmVarA.c;
            if (l9tVar.b == null) {
                l9tVar.a.b.getClass();
                if (qr5.g()) {
                    qr5.d(((l9t) unmVarA.c).a.a(), nqpVar + " - looking up in system environment");
                }
                try {
                    unmVarA = a(kr5.a, o8tVar, nqpVar);
                } catch (ExceptionInInitializerError e) {
                    throw rr5.b(e);
                }
            }
        }
        if (qr5.g()) {
            qr5.d(((l9t) unmVarA.c).a.a(), "resolved to " + unmVarA);
        }
        return unmVarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final r9t d(ia6 ia6Var) {
        boolean zG = qr5.g();
        e2 e2Var = this.a;
        if (zG) {
            StringBuilder sb = new StringBuilder("pushing parent ");
            sb.append(ia6Var);
            sb.append(" ==root ");
            sb.append(ia6Var == e2Var);
            sb.append(" onto ");
            sb.append(this);
            qr5.e(sb.toString());
        }
        byte b = 10;
        dgn dgnVar = this.b;
        if (dgnVar == null) {
            if (ia6Var == e2Var) {
                return new r9t(e2Var, new dgn(ia6Var, (Object) null, b));
            }
            if (qr5.g() && e2Var.n((i2) ia6Var)) {
                qr5.e("***** BUG ***** tried to push parent " + ia6Var + " without having a path to it in " + this);
            }
            return this;
        }
        ia6 ia6Var2 = (ia6) dgnVar.c;
        if (qr5.g() && ia6Var2 != null && !ia6Var2.n((i2) ia6Var)) {
            qr5.e("***** BUG ***** trying to push non-child of " + ia6Var2 + ", non-child was " + ia6Var);
        }
        return new r9t(e2Var, new dgn(ia6Var, dgnVar, b));
    }

    public final String toString() {
        return "ResolveSource(root=" + this.a + ", pathFromRoot=" + this.b + ")";
    }

    public r9t(e2 e2Var, dgn dgnVar) {
        this.a = e2Var;
        this.b = dgnVar;
    }
}
