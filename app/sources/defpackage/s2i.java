package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s2i {
    public final o220 a;
    public final pyx b;
    public final v2i c;

    public s2i(o220 o220Var, pyx pyxVar, v2i v2iVar) {
        o220Var.getClass();
        pyxVar.getClass();
        v2iVar.getClass();
        this.a = o220Var;
        this.b = pyxVar;
        this.c = v2iVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object a(long j, long j2, boolean z, yk6 yk6Var) {
        r2i r2iVar;
        Object objN;
        boolean z2;
        p2y p2yVar;
        String string;
        long j3 = j;
        long j4 = j2;
        boolean z3 = z;
        if (yk6Var instanceof r2i) {
            r2iVar = (r2i) yk6Var;
            int i = r2iVar.m;
            if ((i & Level.ALL_INT) != 0) {
                r2iVar.m = i - Level.ALL_INT;
            } else {
                r2iVar = new r2i(this, yk6Var);
            }
        } else {
            r2iVar = new r2i(this, yk6Var);
        }
        Object obj = r2iVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r2iVar.m;
        o220 o220Var = this.a;
        if (i2 == 0) {
            hzg.W(obj);
            if (z3) {
                r2iVar.h = j3;
                r2iVar.i = j4;
                r2iVar.j = z3;
                r2iVar.m = 1;
                if (((p320) o220Var).c(j4, r2iVar) != vo6Var) {
                    z2 = z3;
                    ect ectVar = gct.c;
                }
            } else {
                r2iVar.h = j3;
                r2iVar.i = j4;
                r2iVar.j = z3;
                r2iVar.m = 2;
                objN = ((p320) o220Var).n(j3, r2iVar);
                if (objN != vo6Var) {
                    ect ectVar2 = gct.c;
                    if (objN instanceof fct) {
                        r2iVar.h = j3;
                        r2iVar.i = j4;
                        r2iVar.j = z3;
                        r2iVar.m = 4;
                        if (((p320) o220Var).c(j4, r2iVar) != vo6Var) {
                            z2 = z3;
                            ect ectVar3 = gct.c;
                        }
                    } else {
                        p2yVar = p2y.ListLeft;
                        r2iVar.h = j3;
                        r2iVar.i = j4;
                        r2iVar.j = z3;
                        r2iVar.m = 3;
                        if (this.b.a(p2yVar, r2iVar) != vo6Var) {
                            z2 = z3;
                            Unit unit = Unit.a;
                        }
                    }
                }
            }
            return vo6Var;
        }
        if (i2 == 1) {
            z2 = r2iVar.j;
            hzg.W(obj);
            Object obj2 = ((gct) obj).b;
            ect ectVar4 = gct.c;
        } else {
            if (i2 == 2) {
                boolean z4 = r2iVar.j;
                long j5 = r2iVar.i;
                long j6 = r2iVar.h;
                hzg.W(obj);
                objN = ((gct) obj).b;
                z3 = z4;
                j4 = j5;
                j3 = j6;
                ect ectVar5 = gct.c;
                if (objN instanceof fct) {
                    p2yVar = p2y.ListLeft;
                    r2iVar.h = j3;
                    r2iVar.i = j4;
                    r2iVar.j = z3;
                    r2iVar.m = 3;
                    if (this.b.a(p2yVar, r2iVar) != vo6Var) {
                        z2 = z3;
                        Unit unit2 = Unit.a;
                    }
                } else {
                    r2iVar.h = j3;
                    r2iVar.i = j4;
                    r2iVar.j = z3;
                    r2iVar.m = 4;
                    if (((p320) o220Var).c(j4, r2iVar) != vo6Var) {
                        z2 = z3;
                        ect ectVar6 = gct.c;
                    }
                }
                return vo6Var;
            }
            if (i2 == 3) {
                z2 = r2iVar.j;
                hzg.W(obj);
                Unit unit3 = Unit.a;
            } else {
                if (i2 != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z2 = r2iVar.j;
                hzg.W(obj);
                Object obj3 = ((gct) obj).b;
                ect ectVar7 = gct.c;
            }
        }
        t2i t2iVar = t2i.a;
        u2i u2iVar = u2i.a;
        Object obj4 = z2 ? u2iVar : t2iVar;
        v2i v2iVar = this.c;
        Context context = v2iVar.a;
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        bx8 bx8Var = bx8.s;
        if (obj4.equals(u2iVar)) {
            string = context.getString(R.string.list_transferred);
        } else {
            if (!obj4.equals(t2iVar)) {
                k530.a();
                return null;
            }
            string = context.getString(R.string.list_removed);
        }
        string.getClass();
        v2iVar.b.a(yu4.b, new b810(bx8Var, string, a810.Info, null, null, 242));
        return Unit.a;
    }
}
