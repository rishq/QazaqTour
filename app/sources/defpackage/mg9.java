package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mg9 implements Executor {
    public static final mg9 INSTANCE;
    public static final /* synthetic */ mg9[] b;

    static {
        mg9 mg9Var = new mg9("INSTANCE", 0);
        INSTANCE = mg9Var;
        b = new mg9[]{mg9Var};
    }

    public static mg9 valueOf(String str) {
        return (mg9) Enum.valueOf(mg9.class, str);
    }

    public static mg9[] values() {
        return (mg9[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }
}
