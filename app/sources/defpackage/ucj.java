package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ucj {
    public final hz0 a;
    public final g4y b;
    public final LinkedHashMap c;

    public ucj(hz0 hz0Var, g4y g4yVar) {
        hz0Var.getClass();
        g4yVar.getClass();
        this.a = hz0Var;
        this.b = g4yVar;
        this.c = new LinkedHashMap();
    }

    public static void a(ucj ucjVar, ogk ogkVar) {
        ucjVar.getClass();
        ((duy) ucjVar.b).getClass();
        tcj tcjVar = new tcj(System.currentTimeMillis());
        ucjVar.c.put(ogkVar, tcjVar);
        hz0 hz0Var = ucjVar.a;
        String string = tcjVar.a().toString();
        string.getClass();
        hz0Var.b(new lqj(string, String.valueOf(ogkVar.c()), String.valueOf(ogkVar.d()), ogkVar.b() + "-" + ogkVar.e(), 0L));
    }
}
