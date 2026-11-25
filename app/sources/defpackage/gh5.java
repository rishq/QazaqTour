package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gh5 implements Function2, y3e, a4e, c4e, d4e, e4e, f4e, g4e, j3e, k3e, m3e, n3e, o3e, p3e, q3e, r3e, s3e, u3e, v3e {
    public final int b;
    public final boolean c;
    public Object d;
    public f6s e;
    public ArrayList f;

    public gh5(boolean z, int i, Object obj) {
        this.b = i;
        this.c = z;
        this.d = obj;
    }

    public final Object a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(this.b);
        h(wceVar);
        int i2 = i | (wceVar.h(this) ? szr.i(2, 0) : szr.i(1, 0));
        Object obj = this.d;
        obj.getClass();
        p310.e(2, obj);
        Object objInvoke = ((Function2) obj).invoke(wceVar, Integer.valueOf(i2));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fh5(2, this, gh5.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, (byte) 0);
        }
        return objInvoke;
    }

    public final Object b(Object obj, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(this.b);
        h(wceVar);
        byte b = 1;
        int i2 = wceVar.h(this) ? szr.i(2, 1) : szr.i(1, 1);
        Object obj2 = this.d;
        obj2.getClass();
        p310.e(3, obj2);
        Object objInvoke = ((y3e) obj2).invoke(obj, wceVar, Integer.valueOf(i2 | i));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o74(this, obj, i, b);
        }
        return objInvoke;
    }

    public final Object c(Object obj, Object obj2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(this.b);
        h(wceVar);
        int i2 = wceVar.h(this) ? szr.i(2, 2) : szr.i(1, 2);
        Object obj3 = this.d;
        obj3.getClass();
        p310.e(4, obj3);
        Object objInvoke = ((a4e) obj3).invoke(obj, obj2, wceVar, Integer.valueOf(i2 | i));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dh5((Object) this, obj, obj2, i, (byte) 0);
        }
        return objInvoke;
    }

    @Override // defpackage.f4e
    public final /* bridge */ /* synthetic */ Object d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return g(obj, obj2, obj3, obj4, obj5, obj6, (rk5) obj7, ((Number) obj8).intValue());
    }

    public final Object e(Object obj, Object obj2, Object obj3, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(this.b);
        h(wceVar);
        int i2 = wceVar.h(this) ? szr.i(2, 3) : szr.i(1, 3);
        Object obj4 = this.d;
        obj4.getClass();
        p310.e(5, obj4);
        Object objInvoke = ((c4e) obj4).invoke(obj, obj2, obj3, wceVar, Integer.valueOf(i2 | i));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) this, obj, obj2, obj3, i, (byte) 7);
        }
        return objInvoke;
    }

    public final Object f(final Object obj, final Object obj2, final Object obj3, final Object obj4, rk5 rk5Var, final int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(this.b);
        h(wceVar);
        int i2 = wceVar.h(this) ? szr.i(2, 4) : szr.i(1, 4);
        Object obj5 = this.d;
        obj5.getClass();
        p310.e(6, obj5);
        Object objN = ((d4e) obj5).n(obj, obj2, obj3, obj4, wceVar, Integer.valueOf(i2 | i));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: eh5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    this.b.f(obj, obj2, obj3, obj4, (rk5) obj6, p45.i0(i) | 1);
                    return Unit.a;
                }
            };
        }
        return objN;
    }

    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(this.b);
        h(wceVar);
        int i2 = wceVar.h(this) ? szr.i(2, 6) : szr.i(1, 6);
        Object obj7 = this.d;
        obj7.getClass();
        p310.e(8, obj7);
        Object objD = ((f4e) obj7).d(obj, obj2, obj3, obj4, obj5, obj6, wceVar, Integer.valueOf(i | i2));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) this, obj, obj2, obj3, obj4, obj5, obj6, i, (byte) 1);
        }
        return objD;
    }

    public final void h(rk5 rk5Var) {
        wce wceVar;
        f6s f6sVarV;
        if (!this.c || (f6sVarV = (wceVar = (wce) rk5Var).V()) == null) {
            return;
        }
        wceVar.n0(f6sVarV);
        if (szr.M(this.e, f6sVarV)) {
            this.e = f6sVarV;
            return;
        }
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f = arrayList2;
            arrayList2.add(f6sVarV);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (szr.M((f6s) arrayList.get(i), f6sVarV)) {
                arrayList.set(i, f6sVarV);
                return;
            }
        }
        arrayList.add(f6sVarV);
    }

    public final void i(b4e b4eVar) {
        if (Intrinsics.f(this.d, b4eVar)) {
            return;
        }
        boolean z = this.d == null;
        this.d = b4eVar;
        if (z || !this.c) {
            return;
        }
        f6s f6sVar = this.e;
        if (f6sVar != null) {
            g6s g6sVar = f6sVar.a;
            if (g6sVar != null) {
                g6sVar.b(f6sVar, null);
            }
            this.e = null;
        }
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                f6s f6sVar2 = (f6s) arrayList.get(i);
                g6s g6sVar2 = f6sVar2.a;
                if (g6sVar2 != null) {
                    g6sVar2.b(f6sVar2, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a((rk5) obj, ((Number) obj2).intValue());
    }

    @Override // defpackage.d4e
    public final /* bridge */ /* synthetic */ Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return f(obj, obj2, obj3, obj4, (rk5) obj5, ((Number) obj6).intValue());
    }

    @Override // defpackage.y3e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return b(obj, (rk5) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.a4e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return c(obj, obj2, (rk5) obj3, ((Number) obj4).intValue());
    }

    @Override // defpackage.c4e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return e(obj, obj2, obj3, (rk5) obj4, ((Number) obj5).intValue());
    }
}
