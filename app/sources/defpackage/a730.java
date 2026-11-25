package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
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
public class a730 {
    public static final a730 BOOL;
    public static final a730 BYTES;
    public static final a730 DOUBLE;
    public static final a730 ENUM;
    public static final a730 FIXED32;
    public static final a730 FIXED64;
    public static final a730 FLOAT;
    public static final a730 GROUP;
    public static final a730 INT32;
    public static final a730 INT64;
    public static final a730 MESSAGE;
    public static final a730 SFIXED32;
    public static final a730 SFIXED64;
    public static final a730 SINT32;
    public static final a730 SINT64;
    public static final a730 STRING;
    public static final a730 UINT32;
    public static final a730 UINT64;
    public static final /* synthetic */ a730[] d;
    public final e730 b;
    public final byte c;

    static {
        a730 a730Var = new a730("DOUBLE", 0, e730.DOUBLE, 1);
        DOUBLE = a730Var;
        a730 a730Var2 = new a730("FLOAT", 1, e730.FLOAT, 5);
        FLOAT = a730Var2;
        e730 e730Var = e730.LONG;
        a730 a730Var3 = new a730("INT64", 2, e730Var, 0);
        INT64 = a730Var3;
        a730 a730Var4 = new a730("UINT64", 3, e730Var, 0);
        UINT64 = a730Var4;
        e730 e730Var2 = e730.INT;
        a730 a730Var5 = new a730("INT32", 4, e730Var2, 0);
        INT32 = a730Var5;
        a730 a730Var6 = new a730("FIXED64", 5, e730Var, 1);
        FIXED64 = a730Var6;
        a730 a730Var7 = new a730("FIXED32", 6, e730Var2, 5);
        FIXED32 = a730Var7;
        a730 a730Var8 = new a730("BOOL", 7, e730.BOOLEAN, 0);
        BOOL = a730Var8;
        k630 k630Var = new k630("STRING", 8, e730.STRING, 2);
        STRING = k630Var;
        e730 e730Var3 = e730.MESSAGE;
        o630 o630Var = new o630("GROUP", 9, e730Var3, 3);
        GROUP = o630Var;
        s630 s630Var = new s630("MESSAGE", 10, e730Var3, 2);
        MESSAGE = s630Var;
        w630 w630Var = new w630("BYTES", 11, e730.BYTE_STRING, 2);
        BYTES = w630Var;
        a730 a730Var9 = new a730("UINT32", 12, e730Var2, 0);
        UINT32 = a730Var9;
        a730 a730Var10 = new a730("ENUM", 13, e730.ENUM, 0);
        ENUM = a730Var10;
        a730 a730Var11 = new a730("SFIXED32", 14, e730Var2, 5);
        SFIXED32 = a730Var11;
        a730 a730Var12 = new a730("SFIXED64", 15, e730Var, 1);
        SFIXED64 = a730Var12;
        a730 a730Var13 = new a730("SINT32", 16, e730Var2, 0);
        SINT32 = a730Var13;
        a730 a730Var14 = new a730("SINT64", 17, e730Var, 0);
        SINT64 = a730Var14;
        d = new a730[]{a730Var, a730Var2, a730Var3, a730Var4, a730Var5, a730Var6, a730Var7, a730Var8, k630Var, o630Var, s630Var, w630Var, a730Var9, a730Var10, a730Var11, a730Var12, a730Var13, a730Var14};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a730(String str, int i, e730 e730Var, int i2) {
        super(str, i);
        this.b = e730Var;
        this.c = i2;
    }

    public static a730 valueOf(String str) {
        return (a730) Enum.valueOf(a730.class, str);
    }

    public static a730[] values() {
        return (a730[]) d.clone();
    }

    public e730 getJavaType() {
        return this.b;
    }

    public int getWireType() {
        return this.c;
    }

    public boolean isPackable() {
        return true;
    }
}
