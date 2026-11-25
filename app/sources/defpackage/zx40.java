package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zx40 {
    public static final /* synthetic */ zx40[] b;
    public static final zx40 zza;

    static {
        zx40 zx40Var = new zx40("READ_AND_WRITE", 0);
        zza = zx40Var;
        b = new zx40[]{zx40Var, new zx40("READ_ONLY", 1), new zx40("WRITE_ONLY", 2)};
    }

    public static zx40[] values() {
        return (zx40[]) b.clone();
    }
}
