package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q0z {
    public static final lxy a = lxy.c(oxy.START, "start of file", "");
    public static final lxy b = lxy.c(oxy.END, "end of file", "");
    public static final lxy c = lxy.c(oxy.COMMA, "','", ",");
    public static final lxy d = lxy.c(oxy.EQUALS, "'='", "=");
    public static final lxy e = lxy.c(oxy.COLON, "':'", ServerSentEventKt.COLON);
    public static final lxy f = lxy.c(oxy.OPEN_CURLY, "'{'", "{");
    public static final lxy g = lxy.c(oxy.CLOSE_CURLY, "'}'", "}");
    public static final lxy h = lxy.c(oxy.OPEN_SQUARE, "'['", "[");
    public static final lxy i = lxy.c(oxy.CLOSE_SQUARE, "']'", "]");
    public static final lxy j = lxy.c(oxy.PLUS_EQUALS, "'+='", "+=");

    public static String a(lxy lxyVar) {
        if (lxyVar instanceof o0z) {
            return ((o0z) lxyVar).e;
        }
        gww.k(lxyVar, "tried to get unquoted text from ");
        return null;
    }

    public static i2 b(lxy lxyVar) {
        if (lxyVar instanceof p0z) {
            return ((p0z) lxyVar).e;
        }
        gww.k(lxyVar, "tried to get value of non-value token ");
        return null;
    }

    public static boolean c(lxy lxyVar, ht5 ht5Var) {
        return (lxyVar instanceof p0z) && b(lxyVar).l() == ht5Var;
    }
}
