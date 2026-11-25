package defpackage;

import com.typesafe.config.ConfigException;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ts5 extends i2 implements nc10 {
    public final vnx c;
    public final int d;

    public ts5(ns5 ns5Var, vnx vnxVar, int i) {
        super(ns5Var);
        this.c = vnxVar;
        this.d = i;
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        return new ts5(ecwVar, this.c, this.d);
    }

    @Override // defpackage.i2
    public final i2 E(nqp nqpVar) {
        vnx vnxVar = this.c;
        nqp nqpVar2 = vnxVar.a;
        nqpVar2.getClass();
        Stack stack = new Stack();
        String str = nqpVar.a;
        nqp nqpVar3 = nqpVar.b;
        while (true) {
            stack.push(str);
            if (nqpVar3 == null) {
                break;
            }
            str = nqpVar3.a;
            nqpVar3 = nqpVar3.b;
        }
        String str2 = nqpVar2.a;
        nqp nqpVar4 = nqpVar2.b;
        while (true) {
            stack.push(str2);
            if (nqpVar4 == null) {
                break;
            }
            str2 = nqpVar4.a;
            nqpVar4 = nqpVar4.b;
        }
        nqp nqpVar5 = null;
        while (!stack.isEmpty()) {
            nqpVar5 = new nqp((String) stack.pop(), nqpVar5);
        }
        if (nqpVar5 != vnxVar.a) {
            vnxVar = new vnx(nqpVar5, vnxVar.b);
        }
        return new ts5(this.b, vnxVar, nqpVar.b() + this.d);
    }

    @Override // defpackage.i2
    public final void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        sb.append(this.c.toString());
    }

    @Override // defpackage.i2
    public final s9t J() {
        return s9t.UNRESOLVED;
    }

    @Override // defpackage.i2
    public final l9t K(o8t o8tVar, r9t r9tVar) {
        i2 i2Var;
        ecw ecwVar = this.b;
        vnx vnxVar = this.c;
        Set set = o8tVar.e;
        if (qr5.g()) {
            qr5.d(o8tVar.a(), "++ Cycle marker " + this + "@" + System.identityHashCode(this));
        }
        if (set.contains(this)) {
            gww.k(this, "Added cycle marker twice ");
            return null;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.addAll(set);
        setNewSetFromMap.add(this);
        o8t o8tVar2 = new o8t(o8tVar.a, o8tVar.b, o8tVar.c, o8tVar.d, setNewSetFromMap);
        try {
            unm unmVarC = r9tVar.c(o8tVar2, vnxVar, this.d);
            dgn dgnVar = (dgn) unmVarC.d;
            l9t l9tVar = (l9t) unmVarC.c;
            i2 i2Var2 = l9tVar.b;
            o8tVar2 = l9tVar.a;
            if (i2Var2 != null) {
                if (qr5.g()) {
                    qr5.d(o8tVar2.a(), "recursively resolving " + unmVarC + " which was the resolution of " + vnxVar + " against " + r9tVar);
                }
                dgn dgnVar2 = dgnVar;
                while (true) {
                    dgn dgnVar3 = (dgn) dgnVar2.d;
                    if (dgnVar3 == null) {
                        break;
                    }
                    dgnVar2 = dgnVar3;
                }
                r9t r9tVar2 = new r9t((e2) dgnVar2.c, dgnVar);
                if (qr5.g()) {
                    qr5.d(o8tVar2.a(), "will recursively resolve against " + r9tVar2);
                }
                l9t l9tVarC = o8tVar2.c(i2Var2, r9tVar2);
                i2Var = l9tVarC.b;
                o8tVar2 = l9tVarC.a;
            } else {
                o8tVar.b.getClass();
                vnxVar.a.d();
                i2Var = null;
            }
        } catch (h2 e) {
            boolean zG = qr5.g();
            String str = e.b;
            if (zG) {
                qr5.d(o8tVar2.a(), "not possible to resolve " + vnxVar + ", cycle involved: " + str);
            }
            if (!vnxVar.b) {
                throw new ConfigException.UnresolvedSubstitution(ecwVar, vnxVar + " was part of a cycle of substitutions involving " + str, e);
            }
        }
        if (i2Var == null && !vnxVar.b) {
            o8tVar2.b.getClass();
            throw new ConfigException.UnresolvedSubstitution(ecwVar, vnxVar.toString(), (h2) null);
        }
        o8tVar2.getClass();
        if (qr5.g()) {
            qr5.d(o8tVar2.a(), "-- Cycle marker " + this + "@" + System.identityHashCode(this));
        }
        Set setNewSetFromMap2 = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap2.addAll(o8tVar2.e);
        setNewSetFromMap2.remove(this);
        return new l9t(new o8t(o8tVar2.a, o8tVar2.b, o8tVar2.c, o8tVar2.d, setNewSetFromMap2), i2Var);
    }

    public final ConfigException.NotResolved Q() {
        return new ConfigException.NotResolved("need to Config#resolve(), see the API docs for Config#resolve(); substitution not resolved: " + this, null);
    }

    @Override // defpackage.gt5
    public final Object d() {
        throw Q();
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof ts5) {
            if (this.c.equals(((ts5) obj).c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        throw Q();
    }

    @Override // defpackage.nc10
    public final Collection r() {
        return Collections.singleton(this);
    }

    @Override // defpackage.i2
    public final boolean t(gt5 gt5Var) {
        return gt5Var instanceof ts5;
    }

    @Override // defpackage.i2
    public final boolean x() {
        return false;
    }
}
