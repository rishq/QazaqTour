package defpackage;

import androidx.recyclerview.widget.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cvm {
    public final euw a;
    public final yzw b;
    public final c c;
    public final m45 d;
    public int e;

    public cvm(c cVar, m45 m45Var, q6x q6xVar, yzw yzwVar) {
        j35 j35Var = new j35(this, (byte) 2);
        this.c = cVar;
        this.d = m45Var;
        q6xVar.getClass();
        this.a = new euw(q6xVar, this);
        this.b = yzwVar;
        this.e = cVar.getItemCount();
        cVar.registerAdapterDataObserver(j35Var);
    }
}
