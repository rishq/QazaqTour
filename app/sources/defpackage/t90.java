package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t90 implements sgu {
    public static final t90 INSTANCE;
    public static final /* synthetic */ t90[] b;

    static {
        t90 t90Var = new t90("INSTANCE", 0);
        INSTANCE = t90Var;
        b = new t90[]{t90Var};
    }

    public static t90 valueOf(String str) {
        return (t90) Enum.valueOf(t90.class, str);
    }

    public static t90[] values() {
        return (t90[]) b.clone();
    }

    @Override // defpackage.sgu
    public String getDescription() {
        return "AlwaysOnSampler";
    }

    @Override // defpackage.sgu
    public wgu shouldSample(ri6 ri6Var, String str, String str2, tuw tuwVar, pb2 pb2Var, List<qdi> list) {
        return lt2.c;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getDescription();
    }
}
