package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b52 implements Callable, x3e {
    public static final b52 INSTANCE;
    public static final /* synthetic */ b52[] b;

    static {
        b52 b52Var = new b52("INSTANCE", 0);
        INSTANCE = b52Var;
        b = new b52[]{b52Var};
    }

    public static <T> Callable<List<T>> asCallable() {
        return INSTANCE;
    }

    public static <T, O> x3e asFunction() {
        return INSTANCE;
    }

    public static b52 valueOf(String str) {
        return (b52) Enum.valueOf(b52.class, str);
    }

    public static b52[] values() {
        return (b52[]) b.clone();
    }

    @Override // defpackage.x3e
    public List<Object> apply(Object obj) throws Exception {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    public List<Object> call() throws Exception {
        return new ArrayList();
    }
}
