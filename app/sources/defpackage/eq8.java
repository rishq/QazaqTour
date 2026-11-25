package defpackage;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eq8 {
    public static final he2 h = new he2(1);
    public static final Random i = new Random();
    public sqk d;
    public String f;
    public final tuy a = new tuy();
    public final suy b = new suy();
    public final HashMap c = new HashMap();
    public avy e = avy.a;
    public long g = -1;

    public final void a(dq8 dq8Var) {
        long j = dq8Var.c;
        if (j != -1 && dq8Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final dq8 b(int i2, ark arkVar) {
        long j;
        long j2;
        long j3;
        HashMap map = this.c;
        dq8 dq8Var = null;
        long j4 = Long.MAX_VALUE;
        for (dq8 dq8Var2 : map.values()) {
            long j5 = dq8Var2.c;
            ark arkVar2 = dq8Var2.d;
            if (j5 == -1 && i2 == dq8Var2.b && arkVar != null) {
                long j6 = arkVar.d;
                eq8 eq8Var = dq8Var2.g;
                j = -1;
                dq8 dq8Var3 = (dq8) eq8Var.c.get(eq8Var.f);
                if (dq8Var3 != null) {
                    j3 = dq8Var3.c;
                    if (j3 == -1) {
                        j3 = eq8Var.g + 1;
                    }
                } else {
                    j3 = eq8Var.g + 1;
                }
                if (j6 >= j3) {
                    dq8Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (arkVar != null) {
                long j7 = arkVar.d;
                if (j7 != j) {
                    if (arkVar2 == null) {
                        if (!arkVar.c() && j7 == dq8Var2.c) {
                            j2 = dq8Var2.c;
                            if (j2 != j || j2 < j4) {
                                dq8Var = dq8Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = va20.a;
                                if (dq8Var.d != null && arkVar2 != null) {
                                    dq8Var = dq8Var2;
                                }
                            }
                        }
                    } else if (j7 == arkVar2.d && arkVar.b == arkVar2.b && arkVar.c == arkVar2.c) {
                        j2 = dq8Var2.c;
                        if (j2 != j) {
                        }
                        dq8Var = dq8Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == dq8Var2.b) {
                j2 = dq8Var2.c;
                if (j2 != j) {
                }
                dq8Var = dq8Var2;
                j4 = j2;
            }
        }
        if (dq8Var != null) {
            return dq8Var;
        }
        String str2 = (String) h.get();
        dq8 dq8Var4 = new dq8(this, str2, i2, arkVar);
        map.put(str2, dq8Var4);
        return dq8Var4;
    }

    public final synchronized String c(avy avyVar, ark arkVar) {
        return b(avyVar.g(arkVar.a, this.b).c, arkVar).a;
    }

    public final void d(fz0 fz0Var) {
        ark arkVar;
        avy avyVar = fz0Var.b;
        int i2 = fz0Var.c;
        ark arkVar2 = fz0Var.d;
        boolean zP = avyVar.p();
        String str = this.f;
        HashMap map = this.c;
        if (zP) {
            if (str != null) {
                dq8 dq8Var = (dq8) map.get(str);
                dq8Var.getClass();
                a(dq8Var);
                return;
            }
            return;
        }
        dq8 dq8Var2 = (dq8) map.get(str);
        this.f = b(i2, arkVar2).a;
        e(fz0Var);
        if (arkVar2 != null) {
            long j = arkVar2.d;
            if (arkVar2.c()) {
                if (dq8Var2 != null && dq8Var2.c == j && (arkVar = dq8Var2.d) != null && arkVar.b == arkVar2.b && arkVar.c == arkVar2.c) {
                    return;
                }
                b(i2, new ark(arkVar2.a, j));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x001c, B:13:0x0028, B:16:0x002f, B:22:0x003a, B:24:0x0046, B:26:0x004c, B:32:0x0056, B:34:0x0062, B:35:0x0066, B:37:0x006b, B:39:0x0071, B:41:0x0088, B:42:0x00a5, B:44:0x00a9, B:45:0x00b0, B:47:0x00ba, B:49:0x00be), top: B:54:0x0001 }] */
    public final synchronized void e(fz0 fz0Var) {
        long j;
        this.d.getClass();
        if (fz0Var.b.p()) {
            return;
        }
        ark arkVar = fz0Var.d;
        if (arkVar != null) {
            long j2 = arkVar.d;
            if (j2 != -1) {
                dq8 dq8Var = (dq8) this.c.get(this.f);
                if (dq8Var != null) {
                    j = dq8Var.c;
                    if (j == -1) {
                        j = this.g + 1;
                    }
                } else {
                    j = this.g + 1;
                }
                if (j2 < j) {
                    return;
                }
            }
            dq8 dq8Var2 = (dq8) this.c.get(this.f);
            if (dq8Var2 != null && dq8Var2.c == -1 && dq8Var2.b != fz0Var.c) {
                return;
            }
        }
        dq8 dq8VarB = b(fz0Var.c, fz0Var.d);
        if (this.f == null) {
            this.f = dq8VarB.a;
        }
        ark arkVar2 = fz0Var.d;
        if (arkVar2 != null && arkVar2.c()) {
            ark arkVar3 = fz0Var.d;
            dq8 dq8VarB2 = b(fz0Var.c, new ark(arkVar3.a, arkVar3.d, arkVar3.b));
            if (!dq8VarB2.e) {
                dq8VarB2.e = true;
                fz0Var.b.g(fz0Var.d.a, this.b);
                this.b.d(fz0Var.d.b);
                String str = va20.a;
                this.d.getClass();
            }
        }
        if (!dq8VarB.e) {
            dq8VarB.e = true;
            this.d.getClass();
        }
        if (dq8VarB.a.equals(this.f) && !dq8VarB.f) {
            dq8VarB.f = true;
            this.d.b0(fz0Var, dq8VarB.a);
        }
    }
}
