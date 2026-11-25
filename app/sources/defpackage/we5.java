package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class we5 extends qgn {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ we5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((de5) obj).i(new ve5(mznVar));
                break;
            case 1:
                ((qmk) obj).c(new jnk(mznVar));
                break;
            case 2:
                try {
                    Object obj2 = ((j5e) obj).b;
                    cn1.d0(obj2, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
                    th = (Throwable) obj2;
                } catch (Throwable th) {
                    th = th;
                    hvo.K(th);
                }
                v9a.error(th, mznVar);
                break;
            case 3:
                ((njn) obj).b(mznVar);
                break;
            default:
                ((vf3) obj).b(new ymg((Object) mznVar, (byte) 18));
                break;
        }
    }
}
