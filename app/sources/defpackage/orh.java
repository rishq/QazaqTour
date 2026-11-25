package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class orh {
    public static final orh IMAGE;
    public static final orh NULL;
    public static final orh PRE_COMP;
    public static final orh SHAPE;
    public static final orh SOLID;
    public static final orh TEXT;
    public static final orh UNKNOWN;
    public static final /* synthetic */ orh[] b;

    static {
        orh orhVar = new orh("PRE_COMP", 0);
        PRE_COMP = orhVar;
        orh orhVar2 = new orh("SOLID", 1);
        SOLID = orhVar2;
        orh orhVar3 = new orh("IMAGE", 2);
        IMAGE = orhVar3;
        orh orhVar4 = new orh(ActionConst.NULL, 3);
        NULL = orhVar4;
        orh orhVar5 = new orh("SHAPE", 4);
        SHAPE = orhVar5;
        orh orhVar6 = new orh("TEXT", 5);
        TEXT = orhVar6;
        orh orhVar7 = new orh("UNKNOWN", 6);
        UNKNOWN = orhVar7;
        b = new orh[]{orhVar, orhVar2, orhVar3, orhVar4, orhVar5, orhVar6, orhVar7};
    }

    public static orh valueOf(String str) {
        return (orh) Enum.valueOf(orh.class, str);
    }

    public static orh[] values() {
        return (orh[]) b.clone();
    }
}
