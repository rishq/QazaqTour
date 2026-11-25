package defpackage;

import androidx.constraintlayout.core.parser.CLParsingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ls3 extends ms3 {
    public ArrayList f;

    public ls3(char[] cArr) {
        super(cArr);
        this.f = new ArrayList();
    }

    public final String A(String str) throws CLParsingException {
        ms3 ms3VarS = s(str);
        if (ms3VarS instanceof ss3) {
            return ms3VarS.f();
        }
        StringBuilder sbW = rr4.w("no string found for key <", str, ">, found [", ms3VarS != null ? ms3VarS.n() : null, "] : ");
        sbW.append(ms3VarS);
        throw new CLParsingException(sbW.toString(), this);
    }

    public final String B(String str) {
        ms3 ms3VarY = y(str);
        if (ms3VarY instanceof ss3) {
            return ms3VarY.f();
        }
        return null;
    }

    public final boolean C(String str) {
        for (ms3 ms3Var : this.f) {
            if ((ms3Var instanceof ns3) && ((ns3) ms3Var).f().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList D() {
        ArrayList arrayList = new ArrayList();
        for (ms3 ms3Var : this.f) {
            if (ms3Var instanceof ns3) {
                arrayList.add(((ns3) ms3Var).f());
            }
        }
        return arrayList;
    }

    public final void E(String str, ms3 ms3Var) {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ns3 ns3Var = (ns3) ((ms3) it.next());
            if (ns3Var.f().equals(str)) {
                int size = ns3Var.f.size();
                ArrayList arrayList = ns3Var.f;
                if (size > 0) {
                    arrayList.set(0, ms3Var);
                    return;
                } else {
                    arrayList.add(ms3Var);
                    return;
                }
            }
        }
        ns3 ns3Var2 = new ns3(str.toCharArray());
        ns3Var2.c = 0L;
        long length = str.length() - 1;
        if (ns3Var2.d == Long.MAX_VALUE) {
            ns3Var2.d = length;
            ls3 ls3Var = ns3Var2.e;
            if (ls3Var != null) {
                ls3Var.p(ns3Var2);
            }
        }
        int size2 = ns3Var2.f.size();
        ArrayList arrayList2 = ns3Var2.f;
        if (size2 > 0) {
            arrayList2.set(0, ms3Var);
        } else {
            arrayList2.add(ms3Var);
        }
        this.f.add(ns3Var2);
    }

    @Override // defpackage.ms3
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ls3) {
            return this.f.equals(((ls3) obj).f);
        }
        return false;
    }

    @Override // defpackage.ms3
    public int hashCode() {
        return Objects.hash(this.f, Integer.valueOf(super.hashCode()));
    }

    public final void p(ms3 ms3Var) {
        this.f.add(ms3Var);
    }

    @Override // defpackage.ms3
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ls3 d() {
        ls3 ls3Var = (ls3) super.d();
        ArrayList arrayList = new ArrayList(this.f.size());
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ms3 ms3VarD = ((ms3) it.next()).d();
            ms3VarD.e = ls3Var;
            arrayList.add(ms3VarD);
        }
        ls3Var.f = arrayList;
        return ls3Var;
    }

    public final ms3 r(int i) throws CLParsingException {
        if (i < 0 || i >= this.f.size()) {
            throw new CLParsingException(fbu.f(i, "no element at index "), this);
        }
        return (ms3) this.f.get(i);
    }

    public final ms3 s(String str) throws CLParsingException {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ns3 ns3Var = (ns3) ((ms3) it.next());
            if (ns3Var.f().equals(str)) {
                if (ns3Var.f.size() > 0) {
                    return (ms3) ns3Var.f.get(0);
                }
                return null;
            }
        }
        throw new CLParsingException(d6e.B("no element for key <", str, ">"), this);
    }

    public final float t(int i) throws CLParsingException {
        ms3 ms3VarR = r(i);
        if (ms3VarR != null) {
            return ms3VarR.k();
        }
        throw new CLParsingException(fbu.f(i, "no float at index "), this);
    }

    @Override // defpackage.ms3
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (ms3 ms3Var : this.f) {
            if (sb.length() > 0) {
                sb.append("; ");
            }
            sb.append(ms3Var);
        }
        return super.toString() + " = <" + ((Object) sb) + " >";
    }

    public final float u(String str) throws CLParsingException {
        ms3 ms3VarS = s(str);
        if (ms3VarS != null) {
            return ms3VarS.k();
        }
        StringBuilder sbU = u.u("no float found for key <", str, ">, found [");
        sbU.append(ms3VarS.n());
        sbU.append("] : ");
        sbU.append(ms3VarS);
        throw new CLParsingException(sbU.toString(), this);
    }

    public final int v(int i) throws CLParsingException {
        ms3 ms3VarR = r(i);
        if (ms3VarR != null) {
            return ms3VarR.l();
        }
        throw new CLParsingException(fbu.f(i, "no int at index "), this);
    }

    public final ms3 x(int i) {
        if (i < 0 || i >= this.f.size()) {
            return null;
        }
        return (ms3) this.f.get(i);
    }

    public final ms3 y(String str) {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ns3 ns3Var = (ns3) ((ms3) it.next());
            if (ns3Var.f().equals(str)) {
                if (ns3Var.f.size() <= 0) {
                    break;
                }
                return (ms3) ns3Var.f.get(0);
            }
        }
        return null;
    }

    public final String z(int i) throws CLParsingException {
        ms3 ms3VarR = r(i);
        if (ms3VarR instanceof ss3) {
            return ms3VarR.f();
        }
        throw new CLParsingException(fbu.f(i, "no string at index "), this);
    }
}
