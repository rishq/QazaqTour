package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class u39 implements q39 {
    public final t230 d;
    public int f;
    public int g;
    public t230 a = null;
    public boolean b = false;
    public boolean c = false;
    public t39 e = t39.UNKNOWN;
    public int h = 1;
    public hg9 i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public u39(t230 t230Var) {
        this.d = t230Var;
    }

    @Override // defpackage.q39
    public final void a(q39 q39Var) {
        ArrayList<u39> arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((u39) it.next()).j) {
                return;
            }
        }
        this.c = true;
        t230 t230Var = this.a;
        if (t230Var != null) {
            t230Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        u39 u39Var = null;
        int i = 0;
        for (u39 u39Var2 : arrayList) {
            if (!(u39Var2 instanceof hg9)) {
                i++;
                u39Var = u39Var2;
            }
        }
        if (u39Var != null && i == 1 && u39Var.j) {
            hg9 hg9Var = this.i;
            if (hg9Var != null) {
                if (!hg9Var.j) {
                    return;
                } else {
                    this.f = this.h * hg9Var.g;
                }
            }
            d(u39Var.g + this.f);
        }
        t230 t230Var2 = this.a;
        if (t230Var2 != null) {
            t230Var2.a(this);
        }
    }

    public final void b(t230 t230Var) {
        this.k.add(t230Var);
        if (this.j) {
            t230Var.a(t230Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (q39 q39Var : this.k) {
            q39Var.a(q39Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.k0);
        sb.append(ServerSentEventKt.COLON);
        sb.append(this.e);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
