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
public final class w6h {
    public static final w6h BOOLEAN;
    public static final w6h BYTE_STRING;
    public static final w6h DOUBLE;
    public static final w6h ENUM;
    public static final w6h FLOAT;
    public static final w6h INT;
    public static final w6h LONG;
    public static final w6h MESSAGE;
    public static final w6h STRING;
    public static final w6h VOID;
    public static final /* synthetic */ w6h[] e;
    public final Class b;
    public final Class c;
    public final Object d;

    static {
        w6h w6hVar = new w6h("VOID", 0, Void.class, Void.class, null);
        VOID = w6hVar;
        Class cls = Integer.TYPE;
        w6h w6hVar2 = new w6h("INT", 1, cls, Integer.class, 0);
        INT = w6hVar2;
        w6h w6hVar3 = new w6h("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = w6hVar3;
        w6h w6hVar4 = new w6h("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = w6hVar4;
        w6h w6hVar5 = new w6h("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = w6hVar5;
        w6h w6hVar6 = new w6h("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = w6hVar6;
        w6h w6hVar7 = new w6h("STRING", 6, String.class, String.class, "");
        STRING = w6hVar7;
        w6h w6hVar8 = new w6h("BYTE_STRING", 7, wr3.class, wr3.class, wr3.d);
        BYTE_STRING = w6hVar8;
        w6h w6hVar9 = new w6h("ENUM", 8, cls, Integer.class, null);
        ENUM = w6hVar9;
        w6h w6hVar10 = new w6h("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = w6hVar10;
        e = new w6h[]{w6hVar, w6hVar2, w6hVar3, w6hVar4, w6hVar5, w6hVar6, w6hVar7, w6hVar8, w6hVar9, w6hVar10};
    }

    public w6h(String str, int i, Class cls, Class cls2, Serializable serializable) {
        super(str, i);
        this.b = cls;
        this.c = cls2;
        this.d = serializable;
    }

    public static w6h valueOf(String str) {
        return (w6h) Enum.valueOf(w6h.class, str);
    }

    public static w6h[] values() {
        return (w6h[]) e.clone();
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
