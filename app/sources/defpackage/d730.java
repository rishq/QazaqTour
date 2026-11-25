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
public class d730 {
    public static final d730 BOOL;
    public static final d730 BYTES;
    public static final d730 DOUBLE;
    public static final d730 ENUM;
    public static final d730 FIXED32;
    public static final d730 FIXED64;
    public static final d730 FLOAT;
    public static final d730 GROUP;
    public static final d730 INT32;
    public static final d730 INT64;
    public static final d730 MESSAGE;
    public static final d730 SFIXED32;
    public static final d730 SFIXED64;
    public static final d730 SINT32;
    public static final d730 SINT64;
    public static final d730 STRING;
    public static final d730 UINT32;
    public static final d730 UINT64;
    public static final /* synthetic */ d730[] d;
    public final h730 b;
    public final byte c;

    static {
        d730 d730Var = new d730("DOUBLE", 0, h730.DOUBLE, 1);
        DOUBLE = d730Var;
        d730 d730Var2 = new d730("FLOAT", 1, h730.FLOAT, 5);
        FLOAT = d730Var2;
        h730 h730Var = h730.LONG;
        d730 d730Var3 = new d730("INT64", 2, h730Var, 0);
        INT64 = d730Var3;
        d730 d730Var4 = new d730("UINT64", 3, h730Var, 0);
        UINT64 = d730Var4;
        h730 h730Var2 = h730.INT;
        d730 d730Var5 = new d730("INT32", 4, h730Var2, 0);
        INT32 = d730Var5;
        d730 d730Var6 = new d730("FIXED64", 5, h730Var, 1);
        FIXED64 = d730Var6;
        d730 d730Var7 = new d730("FIXED32", 6, h730Var2, 5);
        FIXED32 = d730Var7;
        d730 d730Var8 = new d730("BOOL", 7, h730.BOOLEAN, 0);
        BOOL = d730Var8;
        n630 n630Var = new n630("STRING", 8, h730.STRING, 2);
        STRING = n630Var;
        h730 h730Var3 = h730.MESSAGE;
        r630 r630Var = new r630("GROUP", 9, h730Var3, 3);
        GROUP = r630Var;
        v630 v630Var = new v630("MESSAGE", 10, h730Var3, 2);
        MESSAGE = v630Var;
        z630 z630Var = new z630("BYTES", 11, h730.BYTE_STRING, 2);
        BYTES = z630Var;
        d730 d730Var9 = new d730("UINT32", 12, h730Var2, 0);
        UINT32 = d730Var9;
        d730 d730Var10 = new d730("ENUM", 13, h730.ENUM, 0);
        ENUM = d730Var10;
        d730 d730Var11 = new d730("SFIXED32", 14, h730Var2, 5);
        SFIXED32 = d730Var11;
        d730 d730Var12 = new d730("SFIXED64", 15, h730Var, 1);
        SFIXED64 = d730Var12;
        d730 d730Var13 = new d730("SINT32", 16, h730Var2, 0);
        SINT32 = d730Var13;
        d730 d730Var14 = new d730("SINT64", 17, h730Var, 0);
        SINT64 = d730Var14;
        d = new d730[]{d730Var, d730Var2, d730Var3, d730Var4, d730Var5, d730Var6, d730Var7, d730Var8, n630Var, r630Var, v630Var, z630Var, d730Var9, d730Var10, d730Var11, d730Var12, d730Var13, d730Var14};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d730(String str, int i, h730 h730Var, int i2) {
        super(str, i);
        this.b = h730Var;
        this.c = i2;
    }

    public static d730 valueOf(String str) {
        return (d730) Enum.valueOf(d730.class, str);
    }

    public static d730[] values() {
        return (d730[]) d.clone();
    }

    public h730 getJavaType() {
        return this.b;
    }

    public int getWireType() {
        return this.c;
    }

    public boolean isPackable() {
        return true;
    }
}
