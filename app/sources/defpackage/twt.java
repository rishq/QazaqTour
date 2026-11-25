package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class twt implements p33, ja6 {
    public final ylj a;
    public final t33 b;
    public vwv c;

    public twt(ylj yljVar, v33 v33Var, swt swtVar) {
        this.a = yljVar;
        t33 t33VarA0 = swtVar.a.a0();
        this.b = t33VarA0;
        v33Var.f(t33VarA0);
        t33VarA0.a(this);
    }

    public static int c(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // defpackage.p33
    public final void a() {
        this.a.invalidateSelf();
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
    }
}
