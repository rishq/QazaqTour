package defpackage;

import com.typesafe.config.ConfigException;
import com.typesafe.config.b;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wbw implements kq5, w0l, Serializable {
    public final e2 b;

    public wbw(e2 e2Var) {
        this.b = e2Var;
    }

    public static i2 a(e2 e2Var, String str, ht5 ht5Var, nqp nqpVar) {
        e2Var.getClass();
        try {
            i2 i2VarQ = e2Var.Q(str);
            if (i2VarQ == null) {
                throw new ConfigException.Missing(e2Var.b, d6e.B("No configuration setting found for key '", nqpVar.d(), "'"), null);
            }
            if (ht5Var != null) {
                i2VarQ = zi3.V(i2VarQ, ht5Var);
            }
            if (ht5Var == null || i2VarQ.l() == ht5Var || i2VarQ.l() == ht5.NULL) {
                return i2VarQ;
            }
            throw new ConfigException.WrongType(i2VarQ.b, nqpVar.d(), ht5Var.name(), i2VarQ.l().name());
        } catch (ConfigException.NotResolved e) {
            throw qr5.c(nqpVar, e);
        }
    }

    public static i2 b(e2 e2Var, nqp nqpVar, ht5 ht5Var, nqp nqpVar2) {
        try {
            String str = nqpVar.a;
            nqp nqpVar3 = nqpVar.b;
            if (nqpVar3 == null) {
                return a(e2Var, str, ht5Var, nqpVar2);
            }
            ht5 ht5Var2 = ht5.OBJECT;
            nqp nqpVarE = nqpVar2.e(nqpVar2.b() - nqpVar3.b());
            i2 i2VarA = a(e2Var, str, ht5Var2, nqpVarE);
            i(i2VarA, ht5Var2, nqpVarE);
            return b((e2) i2VarA, nqpVar3, ht5Var, nqpVar2);
        } catch (ConfigException.NotResolved e) {
            throw qr5.c(nqpVar, e);
        }
    }

    public static void c(HashSet hashSet, nqp nqpVar, e2 e2Var) {
        for (Map.Entry entry : e2Var.entrySet()) {
            String str = (String) entry.getKey();
            gt5 gt5Var = (gt5) entry.getValue();
            nqp nqpVar2 = new nqp(str, null);
            if (nqpVar != null) {
                Stack stack = new Stack();
                String str2 = nqpVar.a;
                nqp nqpVar3 = nqpVar.b;
                while (true) {
                    stack.push(str2);
                    if (nqpVar3 == null) {
                        break;
                    }
                    str2 = nqpVar3.a;
                    nqpVar3 = nqpVar3.b;
                }
                String str3 = nqpVar2.a;
                nqp nqpVar4 = nqpVar2.b;
                while (true) {
                    stack.push(str3);
                    if (nqpVar4 == null) {
                        break;
                    }
                    str3 = nqpVar4.a;
                    nqpVar4 = nqpVar4.b;
                }
                nqpVar2 = null;
                while (!stack.isEmpty()) {
                    nqpVar2 = new nqp((String) stack.pop(), nqpVar2);
                }
            }
            if (gt5Var instanceof e2) {
                c(hashSet, nqpVar2, (e2) gt5Var);
            } else if (!(gt5Var instanceof ks5)) {
                hashSet.add(new AbstractMap.SimpleImmutableEntry(nqpVar2.d(), gt5Var));
            }
        }
    }

    public static void i(i2 i2Var, ht5 ht5Var, nqp nqpVar) {
        if (i2Var.l() == ht5.NULL) {
            ecw ecwVar = i2Var.b;
            String strD = nqpVar.d();
            String strName = ht5Var != null ? ht5Var.name() : null;
            throw new ConfigException.Null(ecwVar, strName != null ? u.j("Configuration key '", strD, "' is set to null but expected ", strName) : d6e.B("Configuration key '", strD, "' is null"), null);
        }
    }

    private Object writeReplace() throws ObjectStreamException {
        wmv wmvVar = new wmv(this.b);
        wmvVar.d = true;
        return wmvVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList e(String str) {
        ht5 ht5Var = ht5.STRING;
        ArrayList arrayList = new ArrayList();
        ht5 ht5Var2 = ht5.LIST;
        nqp nqpVarC = urp.c(str);
        i2 i2VarB = b(this.b, nqpVarC, ht5Var2, nqpVarC);
        i(i2VarB, ht5Var2, nqpVarC);
        Iterator it = ((ur5) i2VarB).iterator();
        while (it.hasNext()) {
            i2 i2VarV = (i2) ((gt5) it.next());
            if (ht5Var != null) {
                i2VarV = zi3.V(i2VarV, ht5Var);
            }
            if (i2VarV.l() != ht5Var) {
                throw new ConfigException.WrongType(i2VarV.b, str, "list of " + ht5Var.name(), "list of " + i2VarV.l().name());
            }
            arrayList.add(i2VarV.d());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wbw)) {
            return false;
        }
        return this.b.equals(((wbw) obj).b);
    }

    public final boolean g(String str) {
        nqp nqpVarC = urp.c(str);
        try {
            e2 e2Var = this.b;
            e2Var.getClass();
            i2 i2VarU = e2.U(e2Var, nqpVarC);
            return (i2VarU == null || i2VarU.l() == ht5.NULL) ? false : true;
        } catch (ConfigException.NotResolved e) {
            throw qr5.c(nqpVarC, e);
        }
    }

    public final wbw h(wbw wbwVar, b bVar) {
        e2 e2Var = this.b;
        r9t r9tVar = new r9t(wbwVar.b);
        byte b = 0;
        o8t o8tVar = new o8t(new ykg((Object) new kz2(b, kz2.e, b), (byte) 20), bVar, null, new ArrayList(), Collections.newSetFromMap(new IdentityHashMap()));
        if (qr5.g()) {
            qr5.d(o8tVar.a(), "ResolveContext restrict to child null");
        }
        try {
            i2 i2Var = o8tVar.c(e2Var, r9tVar).b;
            return i2Var == e2Var ? this : new wbw((e2) i2Var);
        } catch (h2 e) {
            yll.n("NotPossibleToResolve was thrown from an outermost resolve", e);
            return null;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() * 41;
    }

    @Override // defpackage.w0l
    public final gt5 q() {
        return this.b;
    }

    public final String toString() {
        return "Config(" + this.b.toString() + ")";
    }
}
