package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s5t extends bl20 {
    public final spu c;
    public final zxm d;
    public final e6x e;
    public final g1s f;
    public final g1s g;

    public s5t(spu spuVar, zxm zxmVar) {
        Pair pair;
        this.c = spuVar;
        this.d = zxmVar;
        e6x e6xVarO = al6.O(v5t.a);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
        xy9 xy9Var = (xy9) spuVar.b.h("REPORT_TYPE");
        int i = r5t.a[(xy9Var == null ? xy9.TRAIL : xy9Var).ordinal()];
        if (i == 1) {
            pair = new Pair(Integer.valueOf(R.string.suggest_trail_update), Integer.valueOf(R.string.report_issue_hint));
        } else {
            if (i != 2) {
                k530.a();
                throw null;
            }
            pair = new Pair(Integer.valueOf(R.string.leave_feedback_guide_overflow_option), Integer.valueOf(R.string.send_feedback_guide));
        }
        this.g = oo3.s(al6.O(new l5t(new bpy(((Number) pair.b).intValue()), new bpy(((Number) pair.c).intValue()))));
    }

    public final void B6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.e;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, v5t.a));
    }
}
