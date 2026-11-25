package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kg9 implements Executor {
    public static final kg9 INSTANCE;
    public static final /* synthetic */ kg9[] b;

    static {
        kg9 kg9Var = new kg9("INSTANCE", 0);
        INSTANCE = kg9Var;
        b = new kg9[]{kg9Var};
    }

    public static kg9 valueOf(String str) {
        return (kg9) Enum.valueOf(kg9.class, str);
    }

    public static kg9[] values() {
        return (kg9[]) b.clone();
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
