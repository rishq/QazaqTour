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
/* JADX INFO: loaded from: classes.dex */
public final class x6h {
    public static final x6h BOOLEAN;
    public static final x6h BYTE_STRING;
    public static final x6h DOUBLE;
    public static final x6h ENUM;
    public static final x6h FLOAT;
    public static final x6h INT;
    public static final x6h LONG;
    public static final x6h MESSAGE;
    public static final x6h STRING;
    public static final x6h VOID;
    public static final /* synthetic */ x6h[] e;
    public final Class b;
    public final Class c;
    public final Object d;

    static {
        x6h x6hVar = new x6h("VOID", 0, Void.class, Void.class, null);
        VOID = x6hVar;
        Class cls = Integer.TYPE;
        x6h x6hVar2 = new x6h("INT", 1, cls, Integer.class, 0);
        INT = x6hVar2;
        x6h x6hVar3 = new x6h("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = x6hVar3;
        x6h x6hVar4 = new x6h("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = x6hVar4;
        x6h x6hVar5 = new x6h("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = x6hVar5;
        x6h x6hVar6 = new x6h("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = x6hVar6;
        x6h x6hVar7 = new x6h("STRING", 6, String.class, String.class, "");
        STRING = x6hVar7;
        x6h x6hVar8 = new x6h("BYTE_STRING", 7, xr3.class, xr3.class, xr3.d);
        BYTE_STRING = x6hVar8;
        x6h x6hVar9 = new x6h("ENUM", 8, cls, Integer.class, null);
        ENUM = x6hVar9;
        x6h x6hVar10 = new x6h("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = x6hVar10;
        e = new x6h[]{x6hVar, x6hVar2, x6hVar3, x6hVar4, x6hVar5, x6hVar6, x6hVar7, x6hVar8, x6hVar9, x6hVar10};
    }

    public x6h(String str, int i, Class cls, Class cls2, Serializable serializable) {
        super(str, i);
        this.b = cls;
        this.c = cls2;
        this.d = serializable;
    }

    public static x6h valueOf(String str) {
        return (x6h) Enum.valueOf(x6h.class, str);
    }

    public static x6h[] values() {
        return (x6h[]) e.clone();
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
