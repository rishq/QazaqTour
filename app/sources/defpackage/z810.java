package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z810 implements Executor {
    public static final z810 INSTANCE;
    public static final Handler b;
    public static final /* synthetic */ z810[] c;

    static {
        z810 z810Var = new z810("INSTANCE", 0);
        INSTANCE = z810Var;
        c = new z810[]{z810Var};
        b = new Handler(Looper.getMainLooper());
    }

    public static z810 valueOf(String str) {
        return (z810) Enum.valueOf(z810.class, str);
    }

    public static z810[] values() {
        return (z810[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        b.post(runnable);
    }
}
