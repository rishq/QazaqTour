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
public class c730 {
    public static final c730 BOOL;
    public static final c730 BYTES;
    public static final c730 DOUBLE;
    public static final c730 ENUM;
    public static final c730 FIXED32;
    public static final c730 FIXED64;
    public static final c730 FLOAT;
    public static final c730 GROUP;
    public static final c730 INT32;
    public static final c730 INT64;
    public static final c730 MESSAGE;
    public static final c730 SFIXED32;
    public static final c730 SFIXED64;
    public static final c730 SINT32;
    public static final c730 SINT64;
    public static final c730 STRING;
    public static final c730 UINT32;
    public static final c730 UINT64;
    public static final /* synthetic */ c730[] d;
    public final g730 b;
    public final byte c;

    static {
        c730 c730Var = new c730("DOUBLE", 0, g730.DOUBLE, 1);
        DOUBLE = c730Var;
        c730 c730Var2 = new c730("FLOAT", 1, g730.FLOAT, 5);
        FLOAT = c730Var2;
        g730 g730Var = g730.LONG;
        c730 c730Var3 = new c730("INT64", 2, g730Var, 0);
        INT64 = c730Var3;
        c730 c730Var4 = new c730("UINT64", 3, g730Var, 0);
        UINT64 = c730Var4;
        g730 g730Var2 = g730.INT;
        c730 c730Var5 = new c730("INT32", 4, g730Var2, 0);
        INT32 = c730Var5;
        c730 c730Var6 = new c730("FIXED64", 5, g730Var, 1);
        FIXED64 = c730Var6;
        c730 c730Var7 = new c730("FIXED32", 6, g730Var2, 5);
        FIXED32 = c730Var7;
        c730 c730Var8 = new c730("BOOL", 7, g730.BOOLEAN, 0);
        BOOL = c730Var8;
        m630 m630Var = new m630("STRING", 8, g730.STRING, 2);
        STRING = m630Var;
        g730 g730Var3 = g730.MESSAGE;
        q630 q630Var = new q630("GROUP", 9, g730Var3, 3);
        GROUP = q630Var;
        u630 u630Var = new u630("MESSAGE", 10, g730Var3, 2);
        MESSAGE = u630Var;
        y630 y630Var = new y630("BYTES", 11, g730.BYTE_STRING, 2);
        BYTES = y630Var;
        c730 c730Var9 = new c730("UINT32", 12, g730Var2, 0);
        UINT32 = c730Var9;
        c730 c730Var10 = new c730("ENUM", 13, g730.ENUM, 0);
        ENUM = c730Var10;
        c730 c730Var11 = new c730("SFIXED32", 14, g730Var2, 5);
        SFIXED32 = c730Var11;
        c730 c730Var12 = new c730("SFIXED64", 15, g730Var, 1);
        SFIXED64 = c730Var12;
        c730 c730Var13 = new c730("SINT32", 16, g730Var2, 0);
        SINT32 = c730Var13;
        c730 c730Var14 = new c730("SINT64", 17, g730Var, 0);
        SINT64 = c730Var14;
        d = new c730[]{c730Var, c730Var2, c730Var3, c730Var4, c730Var5, c730Var6, c730Var7, c730Var8, m630Var, q630Var, u630Var, y630Var, c730Var9, c730Var10, c730Var11, c730Var12, c730Var13, c730Var14};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c730(String str, int i, g730 g730Var, int i2) {
        super(str, i);
        this.b = g730Var;
        this.c = i2;
    }

    public static c730 valueOf(String str) {
        return (c730) Enum.valueOf(c730.class, str);
    }

    public static c730[] values() {
        return (c730[]) d.clone();
    }

    public g730 getJavaType() {
        return this.b;
    }

    public int getWireType() {
        return this.c;
    }

    public boolean isPackable() {
        return true;
    }
}
