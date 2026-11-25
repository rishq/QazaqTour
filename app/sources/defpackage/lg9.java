package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lg9 implements Executor {
    public static final lg9 INSTANCE;
    public static final /* synthetic */ lg9[] b;

    static {
        lg9 lg9Var = new lg9("INSTANCE", 0);
        INSTANCE = lg9Var;
        b = new lg9[]{lg9Var};
    }

    public static lg9 valueOf(String str) {
        return (lg9) Enum.valueOf(lg9.class, str);
    }

    public static lg9[] values() {
        return (lg9[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.getClass();
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }
}
