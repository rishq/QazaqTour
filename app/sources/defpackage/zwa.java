package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zwa {
    public static final zwa INFERENCE;
    public static final zwa MANUAL;
    public static final /* synthetic */ zwa[] b;

    static {
        zwa zwaVar = new zwa("MANUAL", 0);
        MANUAL = zwaVar;
        zwa zwaVar2 = new zwa("INFERENCE", 1);
        INFERENCE = zwaVar2;
        b = new zwa[]{zwaVar, zwaVar2};
    }

    public static zwa valueOf(String str) {
        str.getClass();
        return (zwa) Enum.valueOf(zwa.class, str);
    }

    public static zwa[] values() {
        return (zwa[]) Arrays.copyOf(b, 2);
    }
}
