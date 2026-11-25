package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class iu8 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ju8 c;
    public final /* synthetic */ Runnable d;
    public final /* synthetic */ ox50 e;

    public /* synthetic */ iu8(ju8 ju8Var, Runnable runnable, ox50 ox50Var, byte b) {
        this.b = b;
        this.c = ju8Var;
        this.d = runnable;
        this.e = ox50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        final ox50 ox50Var = this.e;
        final Runnable runnable = this.d;
        ju8 ju8Var = this.c;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ju8Var.b.execute(new Runnable() { // from class: gu8
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        byte b3 = b2;
                        ox50 ox50Var2 = ox50Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ox50Var2.l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ox50Var2.l(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    ox50Var2.j(null);
                                    return;
                                } catch (Exception e3) {
                                    ox50Var2.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                ju8Var.b.execute(new Runnable() { // from class: gu8
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        byte b4 = b3;
                        ox50 ox50Var2 = ox50Var;
                        Runnable runnable2 = runnable;
                        switch (b4) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ox50Var2.l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ox50Var2.l(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    ox50Var2.j(null);
                                    return;
                                } catch (Exception e3) {
                                    ox50Var2.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                ju8Var.b.execute(new Runnable() { // from class: gu8
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        byte b5 = b4;
                        ox50 ox50Var2 = ox50Var;
                        Runnable runnable2 = runnable;
                        switch (b5) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ox50Var2.l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ox50Var2.l(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    ox50Var2.j(null);
                                    return;
                                } catch (Exception e3) {
                                    ox50Var2.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
