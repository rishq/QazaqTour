package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class otk {
    public static final otk DECLARED;
    public static final otk INHERITED;
    public static final /* synthetic */ otk[] b;

    static {
        otk otkVar = new otk("DECLARED", 0);
        DECLARED = otkVar;
        otk otkVar2 = new otk(ActionConst.INHERITED, 1);
        INHERITED = otkVar2;
        b = new otk[]{otkVar, otkVar2};
    }

    public static otk valueOf(String str) {
        return (otk) Enum.valueOf(otk.class, str);
    }

    public static otk[] values() {
        return (otk[]) b.clone();
    }

    public final boolean accept(fw3 fw3Var) {
        fw3Var.getClass();
        return fw3Var.b().isReal() == (this == DECLARED);
    }
}
