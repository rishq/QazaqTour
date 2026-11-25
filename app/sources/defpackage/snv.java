package defpackage;

import io.ktor.client.engine.okhttp.OkHttpSSESession;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class snv {
    public static final cbo d;
    public static final cs3 e;
    public final ym3 a;
    public final unm b;
    public String c;

    static {
        int i = cbo.e;
        cs3 cs3Var = cs3.e;
        d = j740.O(hct.s(ServerSentEventKt.END_OF_LINE), hct.s("\r"), hct.s("\n"), hct.s("data: "), hct.s("data:"), hct.s("data\r\n"), hct.s("data\r"), hct.s("data\n"), hct.s("id: "), hct.s("id:"), hct.s("id\r\n"), hct.s("id\r"), hct.s("id\n"), hct.s("event: "), hct.s("event:"), hct.s("event\r\n"), hct.s("event\r"), hct.s("event\n"), hct.s("retry: "), hct.s("retry:"));
        e = hct.s(ServerSentEventKt.END_OF_LINE);
    }

    public snv(ym3 ym3Var, unm unmVar) {
        ym3Var.getClass();
        this.a = ym3Var;
        this.b = unmVar;
    }

    public final boolean a() throws Throwable {
        String strW = this.c;
        fm3 fm3Var = new fm3();
        while (true) {
            String strW2 = null;
            while (true) {
                ym3 ym3Var = this.a;
                cbo cboVar = d;
                int iT0 = ym3Var.t0(cboVar);
                if (iT0 >= 0 && iT0 < 3) {
                    if (fm3Var.c == 0) {
                        return true;
                    }
                    this.c = strW;
                    fm3Var.skip(1L);
                    String strW3 = fm3Var.w();
                    unm unmVar = this.b;
                    ((OkHttpSSESession) unmVar.c).onEvent(unmVar, strW, strW2, strW3);
                    return true;
                }
                cs3 cs3Var = e;
                if (3 <= iT0 && iT0 < 5) {
                    fm3Var.H(10);
                    ym3Var.D(fm3Var, ym3Var.C(cs3Var));
                    ym3Var.t0(cboVar);
                } else if (5 <= iT0 && iT0 < 8) {
                    fm3Var.H(10);
                } else if (8 <= iT0 && iT0 < 10) {
                    strW = ym3Var.W();
                    if (strW.length() <= 0) {
                        strW = null;
                    }
                } else if (10 <= iT0 && iT0 < 13) {
                    strW = null;
                } else if (13 <= iT0 && iT0 < 15) {
                    strW2 = ym3Var.W();
                    if (strW2.length() <= 0) {
                        break;
                    }
                } else {
                    if (15 <= iT0 && iT0 < 18) {
                        break;
                    }
                    if (18 <= iT0 && iT0 < 20) {
                        String strW4 = ym3Var.W();
                        byte[] bArr = ua20.a;
                        try {
                            Long.parseLong(strW4);
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        if (iT0 != -1) {
                            throw new AssertionError();
                        }
                        long jC = ym3Var.C(cs3Var);
                        if (jC == -1) {
                            return false;
                        }
                        ym3Var.skip(jC);
                        ym3Var.t0(cboVar);
                    }
                }
            }
        }
    }
}
