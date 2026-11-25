package defpackage;

import java.io.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y6h {
    public static final y6h BOOLEAN;
    public static final y6h BYTE_STRING;
    public static final y6h DOUBLE;
    public static final y6h ENUM;
    public static final y6h FLOAT;
    public static final y6h INT;
    public static final y6h LONG;
    public static final y6h MESSAGE;
    public static final y6h STRING;
    public static final y6h VOID;
    public static final /* synthetic */ y6h[] e;
    public final Class b;
    public final Class c;
    public final Object d;

    static {
        y6h y6hVar = new y6h("VOID", 0, Void.class, Void.class, null);
        VOID = y6hVar;
        Class cls = Integer.TYPE;
        y6h y6hVar2 = new y6h("INT", 1, cls, Integer.class, 0);
        INT = y6hVar2;
        y6h y6hVar3 = new y6h("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = y6hVar3;
        y6h y6hVar4 = new y6h("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = y6hVar4;
        y6h y6hVar5 = new y6h("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = y6hVar5;
        y6h y6hVar6 = new y6h("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = y6hVar6;
        y6h y6hVar7 = new y6h("STRING", 6, String.class, String.class, "");
        STRING = y6hVar7;
        y6h y6hVar8 = new y6h("BYTE_STRING", 7, yr3.class, yr3.class, yr3.d);
        BYTE_STRING = y6hVar8;
        y6h y6hVar9 = new y6h("ENUM", 8, cls, Integer.class, null);
        ENUM = y6hVar9;
        y6h y6hVar10 = new y6h("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = y6hVar10;
        e = new y6h[]{y6hVar, y6hVar2, y6hVar3, y6hVar4, y6hVar5, y6hVar6, y6hVar7, y6hVar8, y6hVar9, y6hVar10};
    }

    public y6h(String str, int i, Class cls, Class cls2, Serializable serializable) {
        super(str, i);
        this.b = cls;
        this.c = cls2;
        this.d = serializable;
    }

    public static y6h valueOf(String str) {
        return (y6h) Enum.valueOf(y6h.class, str);
    }

    public static y6h[] values() {
        return (y6h[]) e.clone();
    }

    public Class<?> getBoxedType() {
        return this.c;
    }

    public Object getDefaultDefault() {
        return this.d;
    }

    public Class<?> getType() {
        return this.b;
    }

    public boolean isValidType(Class<?> cls) {
        return this.b.isAssignableFrom(cls);
    }
}
