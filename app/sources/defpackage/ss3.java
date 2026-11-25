package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ss3 extends ms3 {
    public static ss3 p(String str) {
        ss3 ss3Var = new ss3(str.toCharArray());
        ss3Var.c = 0L;
        long length = str.length() - 1;
        if (ss3Var.d == Long.MAX_VALUE) {
            ss3Var.d = length;
            ls3 ls3Var = ss3Var.e;
            if (ls3Var != null) {
                ls3Var.p(ss3Var);
            }
        }
        return ss3Var;
    }

    @Override // defpackage.ms3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ss3) && f().equals(((ss3) obj).f())) {
            return true;
        }
        return super.equals(obj);
    }
}
