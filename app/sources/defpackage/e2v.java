package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e2v extends bl20 {
    public final e6x c;
    public final e6x d;

    public e2v(fs7 fs7Var) {
        Object value;
        e6x e6xVarO = al6.O(f2v.d);
        this.c = e6xVarO;
        this.d = e6xVarO;
        T(true);
        do {
            value = e6xVarO.getValue();
        } while (!e6xVarO.k(value, f2v.a((f2v) this.c.getValue(), null, false, new a3v(isg.H(new bpy(R.string.search_hint_part_two_cities), new bpy(R.string.search_hint_part_two_parks), new bpy(R.string.search_hint_part_two_sights)), new bpy(R.string.search_hint_part_one)), 511)));
    }

    public final void B6(String str) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, f2v.a((f2v) e6xVar.getValue(), str, false, null, 1022)));
    }

    public final void T(boolean z) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, f2v.a((f2v) e6xVar.getValue(), null, z, null, 1021)));
    }
}
