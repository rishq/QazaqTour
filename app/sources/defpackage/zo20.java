package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zo20 {
    public static final bqj a;

    static {
        bqj bqjVar = new bqj();
        bqjVar.put(vo20.c, 0);
        bqjVar.put(uo20.c, 0);
        bqjVar.put(ro20.c, 1);
        bqjVar.put(wo20.c, 1);
        bqjVar.put(xo20.c, 2);
        a = bqjVar.b();
    }

    public static Integer a(dp20 dp20Var, dp20 dp20Var2) {
        dp20Var2.getClass();
        if (dp20Var == dp20Var2) {
            return 0;
        }
        bqj bqjVar = a;
        Integer num = (Integer) bqjVar.get(dp20Var);
        Integer num2 = (Integer) bqjVar.get(dp20Var2);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }
}
