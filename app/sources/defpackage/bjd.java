package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bjd {
    public static final bjd NO_CONNECTIVITY;
    public static final bjd SERVER_ERROR;
    public static final bjd SUCCESS;
    public static final bjd UNKNOWN_ERROR;
    public static final /* synthetic */ bjd[] b;

    static {
        bjd bjdVar = new bjd("SUCCESS", 0);
        SUCCESS = bjdVar;
        bjd bjdVar2 = new bjd("SERVER_ERROR", 1);
        SERVER_ERROR = bjdVar2;
        bjd bjdVar3 = new bjd("NO_CONNECTIVITY", 2);
        NO_CONNECTIVITY = bjdVar3;
        bjd bjdVar4 = new bjd("UNKNOWN_ERROR", 3);
        UNKNOWN_ERROR = bjdVar4;
        b = new bjd[]{bjdVar, bjdVar2, bjdVar3, bjdVar4};
    }

    public static bjd valueOf(String str) {
        str.getClass();
        return (bjd) Enum.valueOf(bjd.class, str);
    }

    public static bjd[] values() {
        return (bjd[]) Arrays.copyOf(b, 4);
    }
}
