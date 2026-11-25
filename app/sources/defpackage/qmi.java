package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qmi implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tmi c;

    public /* synthetic */ qmi(tmi tmiVar, byte b) {
        this.b = b;
        this.c = tmiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        tmi tmiVar = this.c;
        switch (b) {
            case 0:
                ut9 ut9Var = tmiVar.d;
                if (ut9Var != null) {
                    ut9Var.setListSelectionHidden(true);
                    ut9Var.requestLayout();
                }
                break;
            default:
                ut9 ut9Var2 = tmiVar.d;
                if (ut9Var2 != null && ut9Var2.isAttachedToWindow() && tmiVar.d.getCount() > tmiVar.d.getChildCount() && tmiVar.d.getChildCount() <= tmiVar.n) {
                    tmiVar.z.setInputMethodMode(2);
                    tmiVar.a();
                    break;
                }
                break;
        }
    }
}
