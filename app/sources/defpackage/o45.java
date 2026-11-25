package defpackage;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o45 {
    public static final o45 ARM64;
    public static final o45 ARMV6;
    public static final o45 ARMV7;
    public static final o45 ARMV7S;
    public static final o45 ARM_UNKNOWN;
    public static final o45 PPC;
    public static final o45 PPC64;
    public static final o45 UNKNOWN;
    public static final o45 X86_32;
    public static final o45 X86_64;
    public static final HashMap b;
    public static final /* synthetic */ o45[] c;

    static {
        o45 o45Var = new o45("X86_32", 0);
        X86_32 = o45Var;
        o45 o45Var2 = new o45("X86_64", 1);
        X86_64 = o45Var2;
        o45 o45Var3 = new o45("ARM_UNKNOWN", 2);
        ARM_UNKNOWN = o45Var3;
        o45 o45Var4 = new o45("PPC", 3);
        PPC = o45Var4;
        o45 o45Var5 = new o45("PPC64", 4);
        PPC64 = o45Var5;
        o45 o45Var6 = new o45("ARMV6", 5);
        ARMV6 = o45Var6;
        o45 o45Var7 = new o45("ARMV7", 6);
        ARMV7 = o45Var7;
        o45 o45Var8 = new o45("UNKNOWN", 7);
        UNKNOWN = o45Var8;
        o45 o45Var9 = new o45("ARMV7S", 8);
        ARMV7S = o45Var9;
        o45 o45Var10 = new o45("ARM64", 9);
        ARM64 = o45Var10;
        c = new o45[]{o45Var, o45Var2, o45Var3, o45Var4, o45Var5, o45Var6, o45Var7, o45Var8, o45Var9, o45Var10};
        HashMap map = new HashMap(4);
        b = map;
        map.put("armeabi-v7a", o45Var7);
        map.put("armeabi", o45Var6);
        map.put("arm64-v8a", o45Var10);
        map.put("x86", o45Var);
    }

    public static o45 valueOf(String str) {
        return (o45) Enum.valueOf(o45.class, str);
    }

    public static o45[] values() {
        return (o45[]) c.clone();
    }
}
