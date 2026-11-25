package defpackage;

import android.util.Base64;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ww60 {
    public static final Random h = new Random();
    public bx60 d;
    public String f;
    public final nh40 a = new nh40();
    public final tg40 b = new tg40();
    public final HashMap c = new HashMap();
    public ci40 e = ci40.a;
    public long g = -1;

    public final synchronized String a(ci40 ci40Var, z270 z270Var) {
        return c(ci40Var.n(z270Var.a, this.b).c, z270Var).a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x0021, B:16:0x002d, B:18:0x0033, B:20:0x003f, B:22:0x0045, B:15:0x0028, B:27:0x004e, B:29:0x005a, B:30:0x005e, B:32:0x0063, B:34:0x0069, B:36:0x007e, B:37:0x009a, B:39:0x009e, B:40:0x00a0, B:42:0x00aa, B:44:0x00ae, B:50:0x00bc), top: B:53:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x004e A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x0021, B:16:0x002d, B:18:0x0033, B:20:0x003f, B:22:0x0045, B:15:0x0028, B:27:0x004e, B:29:0x005a, B:30:0x005e, B:32:0x0063, B:34:0x0069, B:36:0x007e, B:37:0x009a, B:39:0x009e, B:40:0x00a0, B:42:0x00aa, B:44:0x00ae, B:50:0x00bc), top: B:53:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x005a A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x0021, B:16:0x002d, B:18:0x0033, B:20:0x003f, B:22:0x0045, B:15:0x0028, B:27:0x004e, B:29:0x005a, B:30:0x005e, B:32:0x0063, B:34:0x0069, B:36:0x007e, B:37:0x009a, B:39:0x009e, B:40:0x00a0, B:42:0x00aa, B:44:0x00ae, B:50:0x00bc), top: B:53:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x0021, B:16:0x002d, B:18:0x0033, B:20:0x003f, B:22:0x0045, B:15:0x0028, B:27:0x004e, B:29:0x005a, B:30:0x005e, B:32:0x0063, B:34:0x0069, B:36:0x007e, B:37:0x009a, B:39:0x009e, B:40:0x00a0, B:42:0x00aa, B:44:0x00ae, B:50:0x00bc), top: B:53:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009e A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x0021, B:16:0x002d, B:18:0x0033, B:20:0x003f, B:22:0x0045, B:15:0x0028, B:27:0x004e, B:29:0x005a, B:30:0x005e, B:32:0x0063, B:34:0x0069, B:36:0x007e, B:37:0x009a, B:39:0x009e, B:40:0x00a0, B:42:0x00aa, B:44:0x00ae, B:50:0x00bc), top: B:53:0x0001 }] */
    public final synchronized void b(gu60 gu60Var) {
        tw60 tw60VarC;
        z270 z270Var;
        tw60 tw60VarC2;
        long j;
        tw60 tw60Var;
        try {
            if (this.d == null) {
                throw null;
            }
            if (!gu60Var.b.o()) {
                z270 z270Var2 = gu60Var.d;
                if (z270Var2 == null) {
                    tw60VarC = c(gu60Var.c, gu60Var.d);
                    if (this.f == null) {
                        this.f = tw60VarC.a;
                    }
                    z270Var = gu60Var.d;
                    if (z270Var != null && z270Var.b()) {
                        tw60VarC2 = c(gu60Var.c, new z270(z270Var.a, z270Var.d, z270Var.b));
                        if (!tw60VarC2.e) {
                            tw60VarC2.e = true;
                            gu60Var.b.n(gu60Var.d.a, this.b);
                            k740.b.a(gu60Var.d.b).getClass();
                            int i = vi50.a;
                        }
                    }
                    if (!tw60VarC.e) {
                        tw60VarC.e = true;
                    }
                    if (tw60VarC.a.equals(this.f) && !tw60VarC.f) {
                        tw60VarC.f = true;
                        this.d.a(gu60Var, tw60VarC.a);
                    }
                } else {
                    tw60 tw60Var2 = (tw60) this.c.get(this.f);
                    if (tw60Var2 != null) {
                        j = tw60Var2.c;
                        if (j == -1) {
                            j = this.g + 1;
                        }
                    } else {
                        j = this.g + 1;
                    }
                    if (z270Var2.d >= j && ((tw60Var = (tw60) this.c.get(this.f)) == null || tw60Var.c != -1 || tw60Var.b == gu60Var.c)) {
                        tw60VarC = c(gu60Var.c, gu60Var.d);
                        if (this.f == null) {
                            this.f = tw60VarC.a;
                        }
                        z270Var = gu60Var.d;
                        if (z270Var != null) {
                            tw60VarC2 = c(gu60Var.c, new z270(z270Var.a, z270Var.d, z270Var.b));
                            if (!tw60VarC2.e) {
                                tw60VarC2.e = true;
                                gu60Var.b.n(gu60Var.d.a, this.b);
                                k740.b.a(gu60Var.d.b).getClass();
                                int i2 = vi50.a;
                            }
                        }
                        if (!tw60VarC.e) {
                            tw60VarC.e = true;
                        }
                        if (tw60VarC.a.equals(this.f)) {
                            tw60VarC.f = true;
                            this.d.a(gu60Var, tw60VarC.a);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final tw60 c(int i, z270 z270Var) {
        long j;
        long j2;
        long j3;
        HashMap map = this.c;
        long j4 = Long.MAX_VALUE;
        tw60 tw60Var = null;
        for (tw60 tw60Var2 : map.values()) {
            long j5 = tw60Var2.c;
            z270 z270Var2 = tw60Var2.d;
            if (j5 == -1 && i == tw60Var2.b && z270Var != null) {
                ww60 ww60Var = tw60Var2.g;
                long j6 = z270Var.d;
                j = -1;
                tw60 tw60Var3 = (tw60) ww60Var.c.get(ww60Var.f);
                if (tw60Var3 != null) {
                    j3 = tw60Var3.c;
                    if (j3 == -1) {
                        j3 = 1 + ww60Var.g;
                    }
                } else {
                    j3 = 1 + ww60Var.g;
                }
                if (j6 >= j3) {
                    tw60Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (z270Var != null) {
                long j7 = z270Var.d;
                if (z270Var2 == null) {
                    if (!z270Var.b() && j7 == tw60Var2.c) {
                        j2 = tw60Var2.c;
                        if (j2 != j) {
                        }
                        tw60Var = tw60Var2;
                        j4 = j2;
                    }
                } else if (j7 == z270Var2.d && z270Var.b == z270Var2.b && z270Var.c == z270Var2.c) {
                    j2 = tw60Var2.c;
                    if (j2 != j) {
                    }
                    tw60Var = tw60Var2;
                    j4 = j2;
                }
            } else if (i == tw60Var2.b) {
                j2 = tw60Var2.c;
                if (j2 != j || j2 < j4) {
                    tw60Var = tw60Var2;
                    j4 = j2;
                } else if (j2 == j4) {
                    int i2 = vi50.a;
                    if (tw60Var.d != null && z270Var2 != null) {
                        tw60Var = tw60Var2;
                    }
                }
            }
        }
        if (tw60Var != null) {
            return tw60Var;
        }
        byte[] bArr = new byte[12];
        h.nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 10);
        tw60 tw60Var4 = new tw60(this, strEncodeToString, i, z270Var);
        map.put(strEncodeToString, tw60Var4);
        return tw60Var4;
    }

    public final void d(tw60 tw60Var) {
        long j = tw60Var.c;
        if (j != -1) {
            this.g = j;
        }
        this.f = null;
    }

    public final void e(gu60 gu60Var) {
        z270 z270Var;
        ci40 ci40Var = gu60Var.b;
        int i = gu60Var.c;
        z270 z270Var2 = gu60Var.d;
        boolean zO = ci40Var.o();
        String str = this.f;
        HashMap map = this.c;
        if (zO) {
            if (str != null) {
                tw60 tw60Var = (tw60) map.get(str);
                tw60Var.getClass();
                d(tw60Var);
                return;
            }
            return;
        }
        tw60 tw60Var2 = (tw60) map.get(str);
        this.f = c(i, z270Var2).a;
        b(gu60Var);
        if (z270Var2 != null) {
            long j = z270Var2.d;
            if (z270Var2.b()) {
                if (tw60Var2 != null && tw60Var2.c == j && (z270Var = tw60Var2.d) != null && z270Var.b == z270Var2.b && z270Var.c == z270Var2.c) {
                    return;
                }
                c(i, new z270(z270Var2.a, j));
            }
        }
    }
}
