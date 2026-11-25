package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h550 implements fz40 {
    public final Map a;
    public final Map b;
    public final Map c;
    public final rl60 d;
    public final h650 e;

    public h550(Map map, Map map2, Map map3, rl60 rl60Var, h650 h650Var) {
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = rl60Var;
        this.e = h650Var;
    }

    @Override // defpackage.fz40
    public final ng50 a(int i, String str) {
        ng50 ng50VarA;
        ng50 ng50Var = (ng50) this.a.get(str);
        if (ng50Var != null) {
            return ng50Var;
        }
        if (i != 1) {
            if (i != 4) {
                return null;
            }
            ph50 ph50Var = (ph50) this.c.get(str);
            if (ph50Var != null) {
                return new og50(ph50Var, new ew30((byte) 7));
            }
            ng50VarA = (ng50) this.b.get(str);
            if (ng50VarA == null) {
                return null;
            }
        } else if (this.e.d == null || (ng50VarA = ((fz40) this.d.g()).a(i, str)) == null) {
            return null;
        }
        return new og50(ng50VarA, new ew30((byte) 8));
    }
}
