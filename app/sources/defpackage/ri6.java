package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface ri6 {
    static ri6 current() {
        nj6 nj6Var = w1i.b;
        ri6 ri6VarCurrent = nj6Var.current();
        return ri6VarCurrent != null ? ri6VarCurrent : nj6Var.root();
    }

    ri6 a(zl8 zl8Var, Object obj);

    Object b(zl8 zl8Var);
}
