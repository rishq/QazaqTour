package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pg9 implements Executor {
    public static volatile pg9 c;
    public static final pg9 d = new pg9(1);
    public static final /* synthetic */ pg9 e = new pg9(2);
    public static final /* synthetic */ pg9 f = new pg9(6);
    public static final /* synthetic */ pg9 g = new pg9(7);
    public final /* synthetic */ byte b;

    public /* synthetic */ pg9(byte b) {
        this.b = b;
    }

    public static pg9 b() {
        if (c != null) {
            return c;
        }
        synchronized (pg9.class) {
            try {
                if (c == null) {
                    c = new pg9((byte) 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.b) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                new Thread(runnable).start();
                break;
            case 4:
                ta20.M().post(runnable);
                break;
            case 5:
                runnable.run();
                break;
            case 6:
                runnable.run();
                break;
            case 7:
                runnable.run();
                break;
        }
    }

    private final void a(Runnable runnable) {
    }
}
