package defpackage;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p340 {
    public static final ConditionVariable c = new ConditionVariable();
    public static volatile nw50 d = null;
    public static volatile Random e = null;
    public final k440 a;
    public volatile Boolean b;

    public p340(k440 k440Var) {
        this.a = k440Var;
        k440Var.b.execute(new o340(this, (byte) 0));
    }

    public final void a(int i, int i2, long j, String str, Exception exc) {
        try {
            c.block();
            if (!this.b.booleanValue() || d == null) {
                return;
            }
            o140 o140VarZ = r140.z();
            String packageName = this.a.a.getPackageName();
            o140VarZ.d();
            r140.A((r140) o140VarZ.c, packageName);
            o140VarZ.d();
            r140.E((r140) o140VarZ.c, j);
            if (str != null) {
                o140VarZ.d();
                r140.B((r140) o140VarZ.c, str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                String string = stringWriter.toString();
                o140VarZ.d();
                r140.F((r140) o140VarZ.c, string);
                String name = exc.getClass().getName();
                o140VarZ.d();
                r140.D((r140) o140VarZ.c, name);
            }
            nw50 nw50Var = d;
            byte[] bArrC = ((r140) o140VarZ.c()).c();
            nw50Var.getClass();
            bq8 bq8Var = new bq8(nw50Var, bArrC);
            bq8Var.b = i;
            if (i2 != -1) {
                bq8Var.a = i2;
            }
            bq8Var.o();
        } catch (Exception unused) {
        }
    }
}
