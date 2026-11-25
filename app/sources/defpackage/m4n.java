package defpackage;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import org.jsoup.helper.ValidationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class m4n implements Cloneable {
    public static final List d = Collections.EMPTY_LIST;
    public m4n b;
    public int c;

    public static void m(Appendable appendable, int i, qk9 qk9Var) {
        String strValueOf;
        Appendable appendableAppend = appendable.append('\n');
        qk9Var.getClass();
        String[] strArr = hdx.a;
        if (!(i >= 0)) {
            throw new ValidationException("width must be >= 0");
        }
        int iMin = Math.min(i, 30);
        String[] strArr2 = hdx.a;
        if (iMin < 21) {
            strValueOf = strArr2[iMin];
        } else {
            char[] cArr = new char[iMin];
            for (int i2 = 0; i2 < iMin; i2++) {
                cArr[i2] = ' ';
            }
            strValueOf = String.valueOf(cArr);
        }
        appendableAppend.append(strValueOf);
    }

    public String a(String str) {
        tb20.I(str);
        if (!l() || d().s(str) == -1) {
            return "";
        }
        String strE = e();
        String strP = d().p(str);
        Pattern pattern = hdx.d;
        String strReplaceAll = pattern.matcher(strE).replaceAll("");
        String strReplaceAll2 = pattern.matcher(strP).replaceAll("");
        try {
            try {
                return hdx.h(new URL(strReplaceAll), strReplaceAll2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(strReplaceAll2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return hdx.c.matcher(strReplaceAll2).find() ? strReplaceAll2 : "";
        }
    }

    public final void b(int i, m4n... m4nVarArr) {
        tb20.K(m4nVarArr);
        if (m4nVarArr.length == 0) {
            return;
        }
        List listJ = j();
        m4n m4nVarS = m4nVarArr[0].s();
        if (m4nVarS != null && m4nVarS.f() == m4nVarArr.length) {
            List listJ2 = m4nVarS.j();
            int length = m4nVarArr.length;
            while (true) {
                int i2 = length - 1;
                if (length <= 0) {
                    boolean z = f() == 0;
                    m4nVarS.i();
                    listJ.addAll(i, Arrays.asList(m4nVarArr));
                    int length2 = m4nVarArr.length;
                    while (true) {
                        int i3 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        m4nVarArr[i3].b = this;
                        length2 = i3;
                    }
                    if (z && m4nVarArr[0].c == 0) {
                        return;
                    }
                    t(i);
                    return;
                }
                if (m4nVarArr[i2] != listJ2.get(i2)) {
                    break;
                } else {
                    length = i2;
                }
            }
        }
        for (m4n m4nVar : m4nVarArr) {
            if (m4nVar == null) {
                throw new ValidationException("Array must not contain any null objects");
            }
        }
        for (m4n m4nVar2 : m4nVarArr) {
            m4nVar2.getClass();
            m4n m4nVar3 = m4nVar2.b;
            if (m4nVar3 != null) {
                m4nVar3.v(m4nVar2);
            }
            m4nVar2.b = this;
        }
        listJ.addAll(i, Arrays.asList(m4nVarArr));
        t(i);
    }

    public String c(String str) {
        tb20.K(str);
        if (!l()) {
            return "";
        }
        String strP = d().p(str);
        if (strP.length() > 0) {
            return strP;
        }
        return str.startsWith("abs:") ? a(str.substring(4)) : "";
    }

    public abstract ob2 d();

    public String e() {
        m4n m4nVar = this.b;
        return m4nVar != null ? m4nVar.e() : "";
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public int f() {
        return 0;
    }

    @Override // 
    public m4n g() {
        m4n m4nVarH = h(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(m4nVarH);
        while (!linkedList.isEmpty()) {
            m4n m4nVar = (m4n) linkedList.remove();
            int iF = m4nVar.f();
            for (int i = 0; i < iF; i++) {
                List listJ = m4nVar.j();
                m4n m4nVarH2 = ((m4n) listJ.get(i)).h(m4nVar);
                listJ.set(i, m4nVarH2);
                linkedList.add(m4nVarH2);
            }
        }
        return m4nVarH;
    }

    public m4n h(m4n m4nVar) {
        try {
            m4n m4nVar2 = (m4n) super.clone();
            m4nVar2.b = m4nVar;
            m4nVar2.c = m4nVar == null ? 0 : this.c;
            if (m4nVar == null && !(this instanceof sk9)) {
                m4n m4nVarW = w();
                sk9 sk9Var = m4nVarW instanceof sk9 ? (sk9) m4nVarW : null;
                if (sk9Var != null) {
                    sk9 sk9Var2 = new sk9(sk9Var.e());
                    ob2 ob2Var = sk9Var.h;
                    if (ob2Var != null) {
                        sk9Var2.h = ob2Var.clone();
                    }
                    sk9Var2.k = sk9Var.k.clone();
                    m4nVar2.b = sk9Var2;
                    sk9Var2.j().add(m4nVar2);
                }
            }
            return m4nVar2;
        } catch (CloneNotSupportedException e) {
            i1f.q(e);
            return null;
        }
    }

    public List j() {
        return d;
    }

    public final boolean k(String str) {
        tb20.K(str);
        if (!l()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (d().s(strSubstring) != -1 && !a(strSubstring).isEmpty()) {
                return true;
            }
        }
        return d().s(str) != -1;
    }

    public abstract boolean l();

    public final m4n n() {
        m4n m4nVar = this.b;
        if (m4nVar == null) {
            return null;
        }
        List listJ = m4nVar.j();
        int i = this.c + 1;
        if (listJ.size() > i) {
            return (m4n) listJ.get(i);
        }
        return null;
    }

    public String o() {
        return "#comment";
    }

    public String p() {
        StringBuilder sbB = hdx.b();
        m4n m4nVarW = w();
        sk9 sk9Var = m4nVarW instanceof sk9 ? (sk9) m4nVarW : null;
        if (sk9Var == null) {
            sk9Var = new sk9("");
        }
        swi.Q(new p9b(sbB, sk9Var.k), this);
        return hdx.g(sbB);
    }

    public abstract void q(Appendable appendable, int i, qk9 qk9Var);

    public m4n s() {
        return this.b;
    }

    public final void t(int i) {
        int iF = f();
        if (iF == 0) {
            return;
        }
        List listJ = j();
        while (i < iF) {
            ((m4n) listJ.get(i)).c = i;
            i++;
        }
    }

    public String toString() {
        return p();
    }

    public final void u() {
        tb20.K(this.b);
        this.b.v(this);
    }

    public void v(m4n m4nVar) {
        tb20.H(m4nVar.b == this);
        int i = m4nVar.c;
        j().remove(i);
        t(i);
        m4nVar.b = null;
    }

    public m4n w() {
        while (true) {
            m4n m4nVar = this.b;
            if (m4nVar == null) {
                return this;
            }
            this = m4nVar;
        }
    }

    public m4n i() {
        return this;
    }

    public void r(Appendable appendable, int i, qk9 qk9Var) {
    }
}
