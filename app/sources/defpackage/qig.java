package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qig {
    public final int a;
    public final t7n b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public qig(int i, t7n t7nVar, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = t7nVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public static qig a(qig qigVar, q7n q7nVar, boolean z, int i) {
        int i2 = qigVar.a;
        t7n t7nVar = q7nVar;
        if ((i & 2) != 0) {
            t7nVar = qigVar.b;
        }
        t7n t7nVar2 = t7nVar;
        if ((i & 4) != 0) {
            z = qigVar.c;
        }
        boolean z2 = z;
        boolean z3 = (i & 8) != 0 ? qigVar.d : true;
        boolean z4 = (i & 16) != 0 ? qigVar.e : true;
        qigVar.getClass();
        t7nVar2.getClass();
        return new qig(i2, t7nVar2, z2, z3, z4);
    }

    public final boolean b() {
        mr10 mr10VarF;
        t7n t7nVar = this.b;
        p7n p7nVar = t7nVar instanceof p7n ? (p7n) t7nVar : null;
        if (p7nVar == null || (mr10VarF = p7nVar.f()) == null || !(mr10VarF instanceof lr10)) {
            return false;
        }
        lr10 lr10Var = (lr10) mr10VarF;
        if (a3j.z(lr10Var) == null && a3j.y(lr10Var) == null) {
            return false;
        }
        List list = lr10Var.c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((jr10) it.next()) == jr10.FollowedBy) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qig)) {
            return false;
        }
        qig qigVar = (qig) obj;
        return this.a == qigVar.a && this.b.equals(qigVar.b) && this.c == qigVar.c && this.d == qigVar.d && this.e == qigVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(jg3.b((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndexedNotification(index=");
        sb.append(this.a);
        sb.append(", notification=");
        sb.append(this.b);
        sb.append(", selected=");
        cy3.r(", dismissed=", ", read=", sb, this.c, this.d);
        return u.m(")", sb, this.e);
    }
}
