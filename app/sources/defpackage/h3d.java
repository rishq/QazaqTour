package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h3d implements Executor {
    public static final h3d INSTANCE;
    public static final /* synthetic */ h3d[] b;

    static {
        h3d h3dVar = new h3d("INSTANCE", 0);
        INSTANCE = h3dVar;
        b = new h3d[]{h3dVar};
    }

    public static h3d valueOf(String str) {
        return (h3d) Enum.valueOf(h3d.class, str);
    }

    public static h3d[] values() {
        return (h3d[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
