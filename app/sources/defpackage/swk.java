package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class swk {
    public final i2 a;
    public final nqp b;

    public swk(i2 i2Var, nqp nqpVar) {
        this.a = i2Var;
        this.b = nqpVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof swk) {
            swk swkVar = (swk) obj;
            if (swkVar.a != this.a) {
                return false;
            }
            nqp nqpVar = swkVar.b;
            nqp nqpVar2 = this.b;
            if (nqpVar == nqpVar2) {
                return true;
            }
            if (nqpVar != null && nqpVar2 != null) {
                return nqpVar.equals(nqpVar2);
            }
        }
        return false;
    }

    public final int hashCode() {
        int iIdentityHashCode = System.identityHashCode(this.a);
        nqp nqpVar = this.b;
        return nqpVar != null ? ((nqpVar.hashCode() + 41) * 41) + iIdentityHashCode : iIdentityHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MemoKey(");
        i2 i2Var = this.a;
        sb.append(i2Var);
        sb.append("@");
        sb.append(System.identityHashCode(i2Var));
        sb.append(",");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}
