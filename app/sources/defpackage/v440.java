package defpackage;

import android.view.View;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v440 extends d540 {
    public final /* synthetic */ byte i = 3;
    public final Object j;

    public v440(k440 k440Var, z140 z140Var, int i, gb3 gb3Var) {
        super(k440Var, "mkxT9wGwpYvc37eJUy/mO8MzFK5vy/fyoqxDYyLTauyqugfjwzRoZnGwCYMOffWM", "yrKApWIiogD/j2z8LlUnSlw79Wsq7FxRW56QjqqoswM=", z140Var, i, 85);
        this.j = gb3Var;
    }

    @Override // defpackage.d540
    public final void a() {
        int i = 2;
        switch (this.i) {
            case 0:
                long[] jArr = (long[]) this.f.invoke(null, Long.valueOf(((gb3) this.j).c), Long.valueOf(((gb3) this.j).d), Long.valueOf(((gb3) this.j).e), Long.valueOf(((gb3) this.j).f));
                synchronized (this.e) {
                    z140 z140Var = this.e;
                    long j = jArr[0];
                    z140Var.d();
                    m240.z((m240) z140Var.c, j);
                    z140 z140Var2 = this.e;
                    long j2 = jArr[1];
                    z140Var2.d();
                    m240.K0((m240) z140Var2.c, j2);
                    break;
                }
                return;
            case 1:
                Method method = this.f;
                cc4 cc4Var = (cc4) this.j;
                List list = cc4Var.b;
                cc4Var.b = Collections.EMPTY_LIST;
                int iIntValue = ((Integer) method.invoke(null, list)).intValue();
                synchronized (this.e) {
                    z140 z140Var3 = this.e;
                    int iA0 = qej.a0(iIntValue);
                    z140Var3.d();
                    m240.k0((m240) z140Var3.c, iA0);
                    break;
                }
                return;
            case 2:
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) this.j;
                if (stackTraceElementArr != null) {
                    y340 y340Var = new y340((String) this.f.invoke(null, stackTraceElementArr));
                    synchronized (this.e) {
                        try {
                            z140 z140Var4 = this.e;
                            long jLongValue = y340Var.e.longValue();
                            z140Var4.d();
                            m240.J((m240) z140Var4.c, jLongValue);
                            boolean zBooleanValue = ((Boolean) y340Var.f).booleanValue();
                            z140 z140Var5 = this.e;
                            if (zBooleanValue) {
                                if (true == ((Boolean) y340Var.g).booleanValue()) {
                                    i = 1;
                                }
                                z140Var5.d();
                                m240.i0((m240) z140Var5.c, i);
                            } else {
                                z140Var5.d();
                                m240.i0((m240) z140Var5.c, 3);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                }
                return;
            default:
                View view = (View) this.j;
                if (view != null) {
                    qa40 qa40Var = xa40.q3;
                    qb40 qb40Var = qb40.d;
                    Boolean bool = (Boolean) qb40Var.c.a(qa40Var);
                    Boolean bool2 = (Boolean) qb40Var.c.a(xa40.Da);
                    String str = (String) this.f.invoke(null, view, this.b.a.getResources().getDisplayMetrics(), bool, bool2);
                    m440 m440Var = new m440((byte) 29);
                    HashMap mapN0 = gfj.n0(str);
                    if (mapN0 != null) {
                        m440Var.d = (Long) mapN0.get(0);
                        m440Var.e = (Long) mapN0.get(1);
                        m440Var.f = (Long) mapN0.get(2);
                        m440Var.g = (Long) mapN0.get(3);
                        m440Var.h = (Long) mapN0.get(4);
                    }
                    h240 h240VarZ = i240.z();
                    long jLongValue2 = m440Var.d.longValue();
                    h240VarZ.d();
                    i240.C((i240) h240VarZ.c, jLongValue2);
                    long jLongValue3 = m440Var.e.longValue();
                    h240VarZ.d();
                    i240.E((i240) h240VarZ.c, jLongValue3);
                    long jLongValue4 = m440Var.f.longValue();
                    h240VarZ.d();
                    i240.F((i240) h240VarZ.c, jLongValue4);
                    if (bool2.booleanValue()) {
                        long jLongValue5 = m440Var.h.longValue();
                        h240VarZ.d();
                        i240.D((i240) h240VarZ.c, jLongValue5);
                    }
                    if (bool.booleanValue()) {
                        long jLongValue6 = m440Var.g.longValue();
                        h240VarZ.d();
                        i240.B((i240) h240VarZ.c, jLongValue6);
                    }
                    z140 z140Var6 = this.e;
                    i240 i240Var = (i240) h240VarZ.c();
                    z140Var6.d();
                    m240.d0((m240) z140Var6.c, i240Var);
                    return;
                }
                return;
        }
    }

    public v440(k440 k440Var, z140 z140Var, int i, cc4 cc4Var) {
        super(k440Var, "YKQeaDOOJVYHYUK9Ci1tFvlnBAOpZht8/yLFuhAxLhcKuJay9vHjP+2zexHIKVEK", "wbzNkREEDJTKf6ocL1NI4RyoZkRM8VXZy0kVyFaQp5o=", z140Var, i, 94);
        this.j = cc4Var;
    }

    public v440(k440 k440Var, z140 z140Var, int i, View view) {
        super(k440Var, "qdXdYKGIDEc2nBTvoPjz+CgR+4W5sp2yvVwp3UKT3AUX5lHNEM0A4zI5MI07tN9G", "GvtK8JGCkHfavcPlTIA1koV/bSO3r4QwG/aY/ttYw/o=", z140Var, i, 57);
        this.j = view;
    }

    public v440(k440 k440Var, z140 z140Var, int i, StackTraceElement[] stackTraceElementArr) {
        super(k440Var, "DRZosogAisEOArK1SbKuv10KbVGKzJ5DHp2JnkR+iImfs1q87b6G3b1Ooqruee6b", "2FHp0bJQtrPbapHMX5Elki045HOFEBY5oxw0JLn9yqA=", z140Var, i, 45);
        this.j = stackTraceElementArr;
    }
}
