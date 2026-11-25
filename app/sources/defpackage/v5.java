package defpackage;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v5 {
    public w5[] b;
    public int c;
    public int d;
    public ojx e;

    public final w5 f() {
        w5 w5VarG;
        ojx ojxVar;
        synchronized (this) {
            try {
                w5[] w5VarArrH = this.b;
                if (w5VarArrH == null) {
                    w5VarArrH = h();
                    this.b = w5VarArrH;
                } else if (this.c >= w5VarArrH.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(w5VarArrH, w5VarArrH.length * 2);
                    this.b = (w5[]) objArrCopyOf;
                    w5VarArrH = (w5[]) objArrCopyOf;
                }
                int i = this.d;
                do {
                    w5VarG = w5VarArrH[i];
                    if (w5VarG == null) {
                        w5VarG = g();
                        w5VarArrH[i] = w5VarG;
                    }
                    i++;
                    if (i >= w5VarArrH.length) {
                        i = 0;
                    }
                } while (!w5VarG.a(this));
                this.d = i;
                this.c++;
                ojxVar = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ojxVar != null) {
            ojxVar.x(1);
        }
        return w5VarG;
    }

    public w5 g() {
        return new f6x();
    }

    public w5[] h() {
        return new f6x[2];
    }

    public final void i(w5 w5Var) {
        ojx ojxVar;
        int i;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i2 = this.c - 1;
                this.c = i2;
                ojxVar = this.e;
                if (i2 == 0) {
                    this.d = 0;
                }
                w5Var.getClass();
                continuationArrB = w5Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                ect ectVar = gct.c;
                continuation.resumeWith(Unit.a);
            }
        }
        if (ojxVar != null) {
            ojxVar.x(-1);
        }
    }

    public final ojx j() {
        ojx ojxVar;
        synchronized (this) {
            ojxVar = this.e;
            if (ojxVar == null) {
                int i = this.c;
                ojxVar = new ojx(1, Integer.MAX_VALUE, im3.DROP_OLDEST);
                ojxVar.a(Integer.valueOf(i));
                this.e = ojxVar;
            }
        }
        return ojxVar;
    }
}
