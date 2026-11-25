package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s90 implements sgu {
    public static final s90 INSTANCE;
    public static final /* synthetic */ s90[] b;

    static {
        s90 s90Var = new s90("INSTANCE", 0);
        INSTANCE = s90Var;
        b = new s90[]{s90Var};
    }

    public static s90 valueOf(String str) {
        return (s90) Enum.valueOf(s90.class, str);
    }

    public static s90[] values() {
        return (s90[]) b.clone();
    }

    @Override // defpackage.sgu
    public String getDescription() {
        return "AlwaysOffSampler";
    }

    @Override // defpackage.sgu
    public wgu shouldSample(ri6 ri6Var, String str, String str2, tuw tuwVar, pb2 pb2Var, List<qdi> list) {
        return lt2.d;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getDescription();
    }
}
