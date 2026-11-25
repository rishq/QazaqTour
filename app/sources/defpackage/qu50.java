package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qu50 implements uy50 {
    public final boolean b;
    public final ArrayList c = new ArrayList(1);
    public int d;
    public s160 e;

    public qu50(boolean z) {
        this.b = z;
    }

    public final void a() {
        s160 s160Var = this.e;
        int i = vi50.a;
        for (int i2 = 0; i2 < this.d; i2++) {
            ((qe60) this.c.get(i2)).h(s160Var, this.b);
        }
        this.e = null;
    }

    @Override // defpackage.uy50
    public final void b(qe60 qe60Var) {
        qe60Var.getClass();
        ArrayList arrayList = this.c;
        if (arrayList.contains(qe60Var)) {
            return;
        }
        arrayList.add(qe60Var);
        this.d++;
    }

    @Override // defpackage.uy50
    public /* synthetic */ Map c() {
        return Collections.EMPTY_MAP;
    }

    public final void e(s160 s160Var) {
        for (int i = 0; i < this.d; i++) {
            ((qe60) this.c.get(i)).getClass();
        }
    }

    public final void f(s160 s160Var) {
        this.e = s160Var;
        for (int i = 0; i < this.d; i++) {
            ((qe60) this.c.get(i)).a(this, s160Var, this.b);
        }
    }

    public final void y(int i) {
        s160 s160Var = this.e;
        int i2 = vi50.a;
        for (int i3 = 0; i3 < this.d; i3++) {
            ((qe60) this.c.get(i3)).b(s160Var, this.b, i);
        }
    }
}
