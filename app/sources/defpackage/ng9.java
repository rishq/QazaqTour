package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ng9 implements Executor {
    public static final ng9 INSTANCE;
    public static final /* synthetic */ ng9[] b;

    static {
        ng9 ng9Var = new ng9("INSTANCE", 0);
        INSTANCE = ng9Var;
        b = new ng9[]{ng9Var};
    }

    public static ng9 valueOf(String str) {
        return (ng9) Enum.valueOf(ng9.class, str);
    }

    public static ng9[] values() {
        return (ng9[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
