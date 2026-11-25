package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r5x {
    public s3x a;
    public boolean b = true;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final e86 f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public boolean j;
    public final j39 k;
    public long l;

    public r5x(j39 j39Var) {
        HashMap map = new HashMap();
        this.c = map;
        this.d = new HashMap();
        this.e = new HashMap();
        e86 e86Var = new e86(this);
        this.f = e86Var;
        this.g = 0;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = true;
        e86Var.a = 0;
        map.put(0, e86Var);
        this.k = j39Var;
        this.l = e96.b(0, 0, 0, 0, 15);
        huh huhVar = huh.Ltr;
        this.a = new s3x(this, (byte) 7);
    }

    public final void a(Object obj) {
        this.h.add(obj);
        this.j = true;
    }

    public final e86 b(Object obj) {
        HashMap map = this.c;
        gls glsVar = (gls) map.get(obj);
        Object obj2 = glsVar;
        if (glsVar == null) {
            e86 e86Var = new e86(this);
            map.put(obj, e86Var);
            e86Var.a = obj;
            obj2 = e86Var;
        }
        if (obj2 instanceof e86) {
            return (e86) obj2;
        }
        return null;
    }

    public final int c(Float f) {
        return Math.round(f.floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ndf d(int i, String str) {
        e86 e86VarB = b(str);
        l7c l7cVar = e86VarB.c;
        if (l7cVar == null || !(l7cVar instanceof ndf)) {
            ndf ndfVar = new ndf(this);
            ndfVar.b = i;
            ndfVar.g = str;
            e86VarB.c = ndfVar;
            e86VarB.b(ndfVar.a());
        }
        return (ndf) e86VarB.c;
    }

    public final inf e(p5x p5xVar) {
        inf k0gVar;
        StringBuilder sb = new StringBuilder("__HELPER_KEY_");
        int i = this.g;
        this.g = i + 1;
        String strQ = d6e.q(sb, "__", i);
        HashMap map = this.d;
        inf infVar = (inf) map.get(strQ);
        inf infVar2 = infVar;
        if (infVar == null) {
            switch (p5xVar.ordinal()) {
                case 0:
                    k0gVar = new k0g(this, p5x.HORIZONTAL_CHAIN);
                    break;
                case 1:
                    k0gVar = new yf20(this, p5x.VERTICAL_CHAIN);
                    break;
                case 2:
                    xy xyVar = new xy(this, p5x.ALIGN_VERTICALLY, (byte) 0);
                    xyVar.o0 = 0.5f;
                    k0gVar = xyVar;
                    break;
                case 3:
                    xy xyVar2 = new xy(this, p5x.ALIGN_VERTICALLY, (byte) 1);
                    xyVar2.o0 = 0.5f;
                    k0gVar = xyVar2;
                    break;
                case 4:
                    k0gVar = new q13(this);
                    break;
                case 5:
                default:
                    k0gVar = new inf(this, p5xVar);
                    break;
                case 6:
                case 7:
                    k0gVar = new yfd(this, p5xVar);
                    break;
                case 8:
                case 9:
                case 10:
                    k0gVar = new g6f(this, p5xVar);
                    break;
            }
            k0gVar.a = strQ;
            map.put(strQ, k0gVar);
            infVar2 = k0gVar;
        }
        return infVar2;
    }
}
