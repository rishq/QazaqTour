package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u8c {
    public static final u8c LOGIN_RECOVERABLE;
    public static final u8c OTHER;
    public static final u8c TRANSIENT;
    public static final /* synthetic */ u8c[] b;

    static {
        u8c u8cVar = new u8c("LOGIN_RECOVERABLE", 0);
        LOGIN_RECOVERABLE = u8cVar;
        u8c u8cVar2 = new u8c("OTHER", 1);
        OTHER = u8cVar2;
        u8c u8cVar3 = new u8c("TRANSIENT", 2);
        TRANSIENT = u8cVar3;
        b = new u8c[]{u8cVar, u8cVar2, u8cVar3};
    }

    public static u8c valueOf(String str) {
        str.getClass();
        return (u8c) Enum.valueOf(u8c.class, str);
    }

    public static u8c[] values() {
        return (u8c[]) Arrays.copyOf(b, 3);
    }
}
