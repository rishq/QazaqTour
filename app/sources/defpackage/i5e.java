package defpackage;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i5e implements Callable {
    public static final i5e INSTANCE;
    public static final /* synthetic */ i5e[] b;

    static {
        i5e i5eVar = new i5e("INSTANCE", 0);
        INSTANCE = i5eVar;
        b = new i5e[]{i5eVar};
    }

    public static i5e valueOf(String str) {
        return (i5e) Enum.valueOf(i5e.class, str);
    }

    public static i5e[] values() {
        return (i5e[]) b.clone();
    }

    @Override // java.util.concurrent.Callable
    public Set<Object> call() throws Exception {
        return new HashSet();
    }
}
