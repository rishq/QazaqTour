package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h570 implements pz50 {
    public final /* synthetic */ z570 b;

    public /* synthetic */ h570(z570 z570Var) {
        this.b = z570Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004c A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #0 {all -> 0x0059, blocks: (B:4:0x0007, B:6:0x000e, B:8:0x0012, B:12:0x001a, B:38:0x005b, B:40:0x0060, B:42:0x0064, B:44:0x0068, B:46:0x006e, B:48:0x0076, B:15:0x0021, B:29:0x004c, B:31:0x0050, B:33:0x0054, B:52:0x0082), top: B:56:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0050 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:4:0x0007, B:6:0x000e, B:8:0x0012, B:12:0x001a, B:38:0x005b, B:40:0x0060, B:42:0x0064, B:44:0x0068, B:46:0x006e, B:48:0x0076, B:15:0x0021, B:29:0x004c, B:31:0x0050, B:33:0x0054, B:52:0x0082), top: B:56:0x0007 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.pz50
    public final boolean a(Object obj) {
        boolean z;
        int i;
        u570 u570Var;
        u570 u570Var2;
        z570 z570Var = this.b;
        r670 r670Var = (r670) obj;
        synchronized (z570Var.c) {
            try {
                z = true;
                if (z570Var.f.o && !z570Var.e && (i = r670Var.C) != -1 && i > 2) {
                    String str = r670Var.m;
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -2123537834:
                                if (str.equals("audio/eac3-joc")) {
                                    if (vi50.a >= 32 && (u570Var = z570Var.g) != null && u570Var.b) {
                                    }
                                }
                                break;
                            case 187078296:
                                if (str.equals("audio/ac3")) {
                                    if (vi50.a >= 32) {
                                    }
                                }
                                break;
                            case 187078297:
                                if (str.equals("audio/ac4")) {
                                    if (vi50.a >= 32) {
                                    }
                                }
                                break;
                            case 1504578661:
                                if (str.equals("audio/eac3")) {
                                    if (vi50.a >= 32) {
                                    }
                                }
                                break;
                        }
                    }
                    if (vi50.a < 32 || (u570Var2 = z570Var.g) == null || !u570Var2.b || !u570Var2.e() || !z570Var.g.f() || !z570Var.g.d(z570Var.h, r670Var)) {
                        z = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
