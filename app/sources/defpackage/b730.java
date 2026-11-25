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
/* JADX INFO: loaded from: classes.dex */
public class b730 {
    public static final b730 BOOL;
    public static final b730 BYTES;
    public static final b730 DOUBLE;
    public static final b730 ENUM;
    public static final b730 FIXED32;
    public static final b730 FIXED64;
    public static final b730 FLOAT;
    public static final b730 GROUP;
    public static final b730 INT32;
    public static final b730 INT64;
    public static final b730 MESSAGE;
    public static final b730 SFIXED32;
    public static final b730 SFIXED64;
    public static final b730 SINT32;
    public static final b730 SINT64;
    public static final b730 STRING;
    public static final b730 UINT32;
    public static final b730 UINT64;
    public static final /* synthetic */ b730[] d;
    public final f730 b;
    public final byte c;

    static {
        b730 b730Var = new b730("DOUBLE", 0, f730.DOUBLE, 1);
        DOUBLE = b730Var;
        b730 b730Var2 = new b730("FLOAT", 1, f730.FLOAT, 5);
        FLOAT = b730Var2;
        f730 f730Var = f730.LONG;
        b730 b730Var3 = new b730("INT64", 2, f730Var, 0);
        INT64 = b730Var3;
        b730 b730Var4 = new b730("UINT64", 3, f730Var, 0);
        UINT64 = b730Var4;
        f730 f730Var2 = f730.INT;
        b730 b730Var5 = new b730("INT32", 4, f730Var2, 0);
        INT32 = b730Var5;
        b730 b730Var6 = new b730("FIXED64", 5, f730Var, 1);
        FIXED64 = b730Var6;
        b730 b730Var7 = new b730("FIXED32", 6, f730Var2, 5);
        FIXED32 = b730Var7;
        b730 b730Var8 = new b730("BOOL", 7, f730.BOOLEAN, 0);
        BOOL = b730Var8;
        l630 l630Var = new l630("STRING", 8, f730.STRING, 2);
        STRING = l630Var;
        f730 f730Var3 = f730.MESSAGE;
        p630 p630Var = new p630("GROUP", 9, f730Var3, 3);
        GROUP = p630Var;
        t630 t630Var = new t630("MESSAGE", 10, f730Var3, 2);
        MESSAGE = t630Var;
        x630 x630Var = new x630("BYTES", 11, f730.BYTE_STRING, 2);
        BYTES = x630Var;
        b730 b730Var9 = new b730("UINT32", 12, f730Var2, 0);
        UINT32 = b730Var9;
        b730 b730Var10 = new b730("ENUM", 13, f730.ENUM, 0);
        ENUM = b730Var10;
        b730 b730Var11 = new b730("SFIXED32", 14, f730Var2, 5);
        SFIXED32 = b730Var11;
        b730 b730Var12 = new b730("SFIXED64", 15, f730Var, 1);
        SFIXED64 = b730Var12;
        b730 b730Var13 = new b730("SINT32", 16, f730Var2, 0);
        SINT32 = b730Var13;
        b730 b730Var14 = new b730("SINT64", 17, f730Var, 0);
        SINT64 = b730Var14;
        d = new b730[]{b730Var, b730Var2, b730Var3, b730Var4, b730Var5, b730Var6, b730Var7, b730Var8, l630Var, p630Var, t630Var, x630Var, b730Var9, b730Var10, b730Var11, b730Var12, b730Var13, b730Var14};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b730(String str, int i, f730 f730Var, int i2) {
        super(str, i);
        this.b = f730Var;
        this.c = i2;
    }

    public static b730 valueOf(String str) {
        return (b730) Enum.valueOf(b730.class, str);
    }

    public static b730[] values() {
        return (b730[]) d.clone();
    }

    public f730 getJavaType() {
        return this.b;
    }

    public int getWireType() {
        return this.c;
    }

    public boolean isPackable() {
        return true;
    }
}
