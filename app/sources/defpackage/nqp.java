package defpackage;

import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nqp {
    public final String a;
    public final nqp b;

    public nqp(Iterator it) {
        nqp nqpVar = null;
        if (!it.hasNext()) {
            yll.n("empty path", null);
            throw null;
        }
        nqp nqpVar2 = (nqp) it.next();
        this.a = nqpVar2.a;
        Stack stack = new Stack();
        nqp nqpVar3 = nqpVar2.b;
        if (nqpVar3 != null) {
            String str = nqpVar3.a;
            nqp nqpVar4 = nqpVar3.b;
            while (true) {
                stack.push(str);
                if (nqpVar4 == null) {
                    break;
                }
                str = nqpVar4.a;
                nqpVar4 = nqpVar4.b;
            }
        }
        while (it.hasNext()) {
            nqp nqpVar5 = (nqp) it.next();
            String str2 = nqpVar5.a;
            nqp nqpVar6 = nqpVar5.b;
            while (true) {
                stack.push(str2);
                if (nqpVar6 != null) {
                    str2 = nqpVar6.a;
                    nqpVar6 = nqpVar6.b;
                }
            }
        }
        while (!stack.isEmpty()) {
            nqpVar = new nqp((String) stack.pop(), nqpVar);
        }
        this.b = nqpVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    public final void a(StringBuilder sb) {
        String str = this.a;
        int length = str.length();
        if (length != 0) {
            int i = 0;
            while (true) {
                if (i < length) {
                    char cCharAt = str.charAt(i);
                    if (Character.isLetterOrDigit(cCharAt) || cCharAt == '-' || cCharAt == '_') {
                        i++;
                    }
                } else if (str.isEmpty()) {
                    sb.append(str);
                }
                sb.append(rr5.d(str));
            }
        } else if (str.isEmpty()) {
            sb.append(str);
        } else {
            sb.append(rr5.d(str));
        }
        nqp nqpVar = this.b;
        if (nqpVar != null) {
            sb.append(".");
            nqpVar.a(sb);
        }
    }

    public final int b() {
        int i = 1;
        for (nqp nqpVar = this.b; nqpVar != null; nqpVar = nqpVar.b) {
            i++;
        }
        return i;
    }

    public final nqp c() {
        nqp nqpVar = null;
        if (this.b == null) {
            return null;
        }
        Stack stack = new Stack();
        while (this.b != null) {
            stack.push(this.a);
            this = this.b;
        }
        while (!stack.isEmpty()) {
            nqpVar = new nqp((String) stack.pop(), nqpVar);
        }
        return nqpVar;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }

    public final nqp e(int i) {
        nqp nqpVar = null;
        if (i < 0) {
            yll.n("bad call to subPath", null);
            return null;
        }
        Stack stack = new Stack();
        int i2 = i;
        while (i2 > 0) {
            i2--;
            stack.push(this.a);
            this = this.b;
            if (this == null) {
                yll.n(fbu.f(i, "subPath lastIndex out of range "), null);
                return null;
            }
        }
        while (!stack.isEmpty()) {
            nqpVar = new nqp((String) stack.pop(), nqpVar);
        }
        return nqpVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nqp) {
            nqp nqpVar = (nqp) obj;
            if (this.a.equals(nqpVar.a) && rr5.a(this.b, nqpVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = fbu.a(41, 41, this.a);
        nqp nqpVar = this.b;
        return iA + (nqpVar == null ? 0 : nqpVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Path(");
        a(sb);
        sb.append(")");
        return sb.toString();
    }

    public nqp(String str, nqp nqpVar) {
        this.a = str;
        this.b = nqpVar;
    }
}
