package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zuc {
    public static final zuc ERROR;
    public static final zuc LOADING;
    public static final zuc NOT_LOADED;
    public static final zuc SUCCESS;
    public static final /* synthetic */ zuc[] b;

    static {
        zuc zucVar = new zuc("NOT_LOADED", 0);
        NOT_LOADED = zucVar;
        zuc zucVar2 = new zuc("LOADING", 1);
        LOADING = zucVar2;
        zuc zucVar3 = new zuc("SUCCESS", 2);
        SUCCESS = zucVar3;
        zuc zucVar4 = new zuc("ERROR", 3);
        ERROR = zucVar4;
        b = new zuc[]{zucVar, zucVar2, zucVar3, zucVar4};
    }

    public static zuc valueOf(String str) {
        str.getClass();
        return (zuc) Enum.valueOf(zuc.class, str);
    }

    public static zuc[] values() {
        return (zuc[]) Arrays.copyOf(b, 4);
    }
}
