package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ywa {
    public static final ywa CLICK;
    public static final ywa SELECTED;
    public static final ywa TEXT_CHANGED;
    public static final /* synthetic */ ywa[] b;

    static {
        ywa ywaVar = new ywa("CLICK", 0);
        CLICK = ywaVar;
        ywa ywaVar2 = new ywa("SELECTED", 1);
        SELECTED = ywaVar2;
        ywa ywaVar3 = new ywa("TEXT_CHANGED", 2);
        TEXT_CHANGED = ywaVar3;
        b = new ywa[]{ywaVar, ywaVar2, ywaVar3};
    }

    public static ywa valueOf(String str) {
        str.getClass();
        return (ywa) Enum.valueOf(ywa.class, str);
    }

    public static ywa[] values() {
        return (ywa[]) Arrays.copyOf(b, 3);
    }
}
