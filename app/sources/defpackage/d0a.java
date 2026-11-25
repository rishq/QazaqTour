package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class d0a extends m4n {
    public static final List i = Collections.EMPTY_LIST;
    public static final String j;
    public final c6y e;
    public WeakReference f;
    public List g;
    public ob2 h;

    static {
        Pattern.compile("\\s+");
        j = "/baseUri";
    }

    public d0a(c6y c6yVar, String str, ob2 ob2Var) {
        tb20.K(c6yVar);
        this.g = m4n.d;
        this.h = ob2Var;
        this.e = c6yVar;
        if (str != null) {
            D(str);
        }
    }

    public static boolean G(m4n m4nVar) {
        if (m4nVar instanceof d0a) {
            d0a d0aVar = (d0a) m4nVar;
            int i2 = 0;
            while (!d0aVar.e.h) {
                d0aVar = (d0a) d0aVar.b;
                i2++;
                if (i2 >= 6 || d0aVar == null) {
                }
            }
            return true;
        }
        return false;
    }

    public static void z(m4n m4nVar, StringBuilder sb) {
        if (m4nVar instanceof ony) {
            sb.append(((ony) m4nVar).y());
        } else if ((m4nVar instanceof d0a) && ((d0a) m4nVar).e.c.equals("br")) {
            sb.append("\n");
        }
    }

    public final List A() {
        List list;
        if (this.g.size() == 0) {
            return i;
        }
        WeakReference weakReference = this.f;
        if (weakReference != null && (list = (List) weakReference.get()) != null) {
            return list;
        }
        int size = this.g.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            m4n m4nVar = (m4n) this.g.get(i2);
            if (m4nVar instanceof d0a) {
                arrayList.add((d0a) m4nVar);
            }
        }
        this.f = new WeakReference(arrayList);
        return arrayList;
    }

    @Override // defpackage.m4n
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d0a g() {
        return (d0a) super.g();
    }

    public final String C() {
        StringBuilder sbB = hdx.b();
        for (m4n m4nVar : this.g) {
            if (m4nVar instanceof d88) {
                sbB.append(((d88) m4nVar).y());
            } else if (m4nVar instanceof s15) {
                sbB.append(((s15) m4nVar).y());
            } else if (m4nVar instanceof d0a) {
                sbB.append(((d0a) m4nVar).C());
            } else if (m4nVar instanceof is3) {
                sbB.append(((is3) m4nVar).y());
            }
        }
        return hdx.g(sbB);
    }

    public final void D(String str) {
        d().v(j, str);
    }

    public final int E() {
        d0a d0aVar = (d0a) this.b;
        if (d0aVar == null) {
            return 0;
        }
        List listA = d0aVar.A();
        int size = listA.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (listA.get(i2) == this) {
                return i2;
            }
        }
        return 0;
    }

    public final String F() {
        StringBuilder sbB = hdx.b();
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            m4n m4nVar = (m4n) this.g.get(i2);
            if (m4nVar instanceof ony) {
                ony onyVar = (ony) m4nVar;
                String strY = onyVar.y();
                if (G(onyVar.b) || (onyVar instanceof is3)) {
                    sbB.append(strY);
                } else {
                    hdx.a(strY, sbB, ony.B(sbB));
                }
            } else if ((m4nVar instanceof d0a) && ((d0a) m4nVar).e.c.equals("br") && !ony.B(sbB)) {
                sbB.append(ServerSentEventKt.SPACE);
            }
        }
        return hdx.g(sbB).trim();
    }

    public final d0a H() {
        m4n m4nVar = this.b;
        if (m4nVar == null) {
            return null;
        }
        List listA = ((d0a) m4nVar).A();
        int size = listA.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (listA.get(i3) == this) {
                i2 = i3;
                break;
            }
        }
        if (i2 > 0) {
            return (d0a) listA.get(i2 - 1);
        }
        return null;
    }

    public final boolean I(qk9 qk9Var) {
        d0a d0aVar;
        qk9Var.getClass();
        c6y c6yVar = this.e;
        if (!c6yVar.e && ((d0aVar = (d0a) this.b) == null || !d0aVar.e.e)) {
            return false;
        }
        if (!c6yVar.d) {
            m4n m4nVar = this.b;
            d0a d0aVar2 = (d0a) m4nVar;
            if (d0aVar2 == null || d0aVar2.e.d) {
                m4n m4nVar2 = null;
                if (m4nVar != null && this.c > 0) {
                    m4nVar2 = (m4n) m4nVar.j().get(this.c - 1);
                }
                if (m4nVar2 != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final String J() {
        StringBuilder sbB = hdx.b();
        swi.Q(new owm((Object) sbB, (byte) 19), this);
        return hdx.g(sbB).trim();
    }

    public final String K() {
        StringBuilder sbB = hdx.b();
        int size = this.g.size();
        for (int i2 = 0; i2 < size; i2++) {
            z((m4n) this.g.get(i2), sbB);
        }
        return hdx.g(sbB);
    }

    @Override // defpackage.m4n
    public final ob2 d() {
        ob2 ob2Var = this.h;
        if (ob2Var != null) {
            return ob2Var;
        }
        ob2 ob2Var2 = new ob2();
        this.h = ob2Var2;
        return ob2Var2;
    }

    @Override // defpackage.m4n
    public final String e() {
        while (this != null) {
            ob2 ob2Var = this.h;
            if (ob2Var != null) {
                String str = j;
                if (ob2Var.r(str) != -1) {
                    return this.h.n(str);
                }
            }
            this = (d0a) this.b;
        }
        return "";
    }

    @Override // defpackage.m4n
    public final int f() {
        return this.g.size();
    }

    @Override // defpackage.m4n
    public final m4n h(m4n m4nVar) {
        d0a d0aVar = (d0a) super.h(m4nVar);
        ob2 ob2Var = this.h;
        d0aVar.h = ob2Var != null ? ob2Var.clone() : null;
        c0a c0aVar = new c0a(d0aVar, this.g.size());
        d0aVar.g = c0aVar;
        c0aVar.addAll(this.g);
        return d0aVar;
    }

    @Override // defpackage.m4n
    public final m4n i() {
        this.g.clear();
        return this;
    }

    @Override // defpackage.m4n
    public final List j() {
        List list = this.g;
        if (list != m4n.d) {
            return list;
        }
        c0a c0aVar = new c0a(this, 4);
        this.g = c0aVar;
        return c0aVar;
    }

    @Override // defpackage.m4n
    public final boolean l() {
        return this.h != null;
    }

    @Override // defpackage.m4n
    public String o() {
        return this.e.b;
    }

    @Override // defpackage.m4n
    public void q(Appendable appendable, int i2, qk9 qk9Var) throws IOException {
        boolean z;
        if (I(qk9Var) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            m4n.m(appendable, i2, qk9Var);
        }
        Appendable appendableAppend = appendable.append('<');
        c6y c6yVar = this.e;
        appendableAppend.append(c6yVar.b);
        ob2 ob2Var = this.h;
        if (ob2Var != null) {
            ob2Var.q(appendable, qk9Var);
        }
        if (!this.g.isEmpty() || (!(z = c6yVar.f) && !c6yVar.g)) {
            appendable.append('>');
        } else if (qk9Var.f == pk9.html && z) {
            appendable.append('>');
        } else {
            appendable.append(" />");
        }
    }

    @Override // defpackage.m4n
    public void r(Appendable appendable, int i2, qk9 qk9Var) throws IOException {
        boolean zIsEmpty = this.g.isEmpty();
        c6y c6yVar = this.e;
        if (zIsEmpty && (c6yVar.f || c6yVar.g)) {
            return;
        }
        qk9Var.getClass();
        if (!this.g.isEmpty() && c6yVar.e) {
            m4n.m(appendable, i2, qk9Var);
        }
        appendable.append("</").append(c6yVar.b).append('>');
    }

    @Override // defpackage.m4n
    public final m4n s() {
        return (d0a) this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [m4n] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // defpackage.m4n
    public final m4n w() {
        ?? r1 = this;
        while (true) {
            m4n m4nVar = r1.b;
            if (m4nVar == null) {
                return (d0a) r1;
            }
            r1 = m4nVar;
        }
    }

    public final void x(m4n m4nVar) {
        m4n m4nVar2 = m4nVar.b;
        if (m4nVar2 != null) {
            m4nVar2.v(m4nVar);
        }
        m4nVar.b = this;
        j();
        this.g.add(m4nVar);
        m4nVar.c = this.g.size() - 1;
    }

    public final d0a y(String str) {
        m4n m4nVarW = w();
        sk9 sk9Var = m4nVarW instanceof sk9 ? (sk9) m4nVarW : null;
        int i2 = 0;
        if (sk9Var == null || sk9Var.l == null) {
            new ixy();
            new hxy();
            new g0a(i2, (byte) 1);
        }
        HashMap map = c6y.k;
        c6y c6yVar = (c6y) map.get(str);
        if (c6yVar == null) {
            String strK = syi.K(str.trim());
            tb20.I(strK);
            c6yVar = (c6y) map.get(syi.K(strK));
            if (c6yVar == null) {
                c6yVar = new c6y(strK);
                c6yVar.d = false;
            }
        }
        d0a d0aVar = new d0a(c6yVar, e(), null);
        x(d0aVar);
        return d0aVar;
    }
}
