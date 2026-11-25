package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lah {
    public static final lah BEGIN_ARRAY;
    public static final lah BEGIN_OBJECT;
    public static final lah BOOLEAN;
    public static final lah END_ARRAY;
    public static final lah END_DOCUMENT;
    public static final lah END_OBJECT;
    public static final lah NAME;
    public static final lah NULL;
    public static final lah NUMBER;
    public static final lah STRING;
    public static final /* synthetic */ lah[] b;

    static {
        lah lahVar = new lah("BEGIN_ARRAY", 0);
        BEGIN_ARRAY = lahVar;
        lah lahVar2 = new lah("END_ARRAY", 1);
        END_ARRAY = lahVar2;
        lah lahVar3 = new lah("BEGIN_OBJECT", 2);
        BEGIN_OBJECT = lahVar3;
        lah lahVar4 = new lah("END_OBJECT", 3);
        END_OBJECT = lahVar4;
        lah lahVar5 = new lah("NAME", 4);
        NAME = lahVar5;
        lah lahVar6 = new lah("STRING", 5);
        STRING = lahVar6;
        lah lahVar7 = new lah("NUMBER", 6);
        NUMBER = lahVar7;
        lah lahVar8 = new lah("BOOLEAN", 7);
        BOOLEAN = lahVar8;
        lah lahVar9 = new lah(ActionConst.NULL, 8);
        NULL = lahVar9;
        lah lahVar10 = new lah("END_DOCUMENT", 9);
        END_DOCUMENT = lahVar10;
        b = new lah[]{lahVar, lahVar2, lahVar3, lahVar4, lahVar5, lahVar6, lahVar7, lahVar8, lahVar9, lahVar10};
    }

    public static lah valueOf(String str) {
        return (lah) Enum.valueOf(lah.class, str);
    }

    public static lah[] values() {
        return (lah[]) b.clone();
    }
}
