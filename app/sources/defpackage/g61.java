package defpackage;

import java.util.Random;
import java.util.function.Supplier;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g61 implements Supplier {
    public static final g61 INSTANCE;
    public static final Random b;
    public static final /* synthetic */ g61[] c;

    static {
        g61 g61Var = new g61("INSTANCE", 0);
        INSTANCE = g61Var;
        c = new g61[]{g61Var};
        b = new Random();
    }

    public static g61 valueOf(String str) {
        return (g61) Enum.valueOf(g61.class, str);
    }

    public static g61[] values() {
        return (g61[]) c.clone();
    }

    @Override // java.util.function.Supplier
    public Random get() {
        return b;
    }
}
