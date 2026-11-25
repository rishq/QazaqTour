package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class c130 {
    public abstract void onClosed(a130 a130Var, int i, String str);

    public void onClosing(a130 a130Var, int i, String str) {
        a130Var.getClass();
        str.getClass();
    }

    public abstract void onFailure(a130 a130Var, Throwable th, kbt kbtVar);

    public abstract void onMessage(a130 a130Var, cs3 cs3Var);

    public abstract void onMessage(a130 a130Var, String str);

    public abstract void onOpen(a130 a130Var, kbt kbtVar);
}
