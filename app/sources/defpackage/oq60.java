package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oq60 {
    public static final oq60[] c;
    public static final /* synthetic */ oq60[] d;
    public static final oq60 zza;
    public static final oq60 zzb;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    oq60 EF0;

    static {
        sq60 sq60Var = sq60.zza;
        ms60 ms60Var = ms60.DOUBLE;
        oq60 oq60Var = new oq60("DOUBLE", 0, 0, sq60Var, ms60Var);
        ms60 ms60Var2 = ms60.FLOAT;
        oq60 oq60Var2 = new oq60("FLOAT", 1, 1, sq60Var, ms60Var2);
        ms60 ms60Var3 = ms60.LONG;
        oq60 oq60Var3 = new oq60("INT64", 2, 2, sq60Var, ms60Var3);
        oq60 oq60Var4 = new oq60("UINT64", 3, 3, sq60Var, ms60Var3);
        ms60 ms60Var4 = ms60.INT;
        oq60 oq60Var5 = new oq60("INT32", 4, 4, sq60Var, ms60Var4);
        oq60 oq60Var6 = new oq60("FIXED64", 5, 5, sq60Var, ms60Var3);
        oq60 oq60Var7 = new oq60("FIXED32", 6, 6, sq60Var, ms60Var4);
        ms60 ms60Var5 = ms60.BOOLEAN;
        oq60 oq60Var8 = new oq60("BOOL", 7, 7, sq60Var, ms60Var5);
        ms60 ms60Var6 = ms60.STRING;
        oq60 oq60Var9 = new oq60("STRING", 8, 8, sq60Var, ms60Var6);
        ms60 ms60Var7 = ms60.MESSAGE;
        oq60 oq60Var10 = new oq60("MESSAGE", 9, 9, sq60Var, ms60Var7);
        ms60 ms60Var8 = ms60.BYTE_STRING;
        oq60 oq60Var11 = new oq60("BYTES", 10, 10, sq60Var, ms60Var8);
        oq60 oq60Var12 = new oq60("UINT32", 11, 11, sq60Var, ms60Var4);
        ms60 ms60Var9 = ms60.ENUM;
        oq60 oq60Var13 = new oq60("ENUM", 12, 12, sq60Var, ms60Var9);
        oq60 oq60Var14 = new oq60("SFIXED32", 13, 13, sq60Var, ms60Var4);
        oq60 oq60Var15 = new oq60("SFIXED64", 14, 14, sq60Var, ms60Var3);
        oq60 oq60Var16 = new oq60("SINT32", 15, 15, sq60Var, ms60Var4);
        oq60 oq60Var17 = new oq60("SINT64", 16, 16, sq60Var, ms60Var3);
        oq60 oq60Var18 = new oq60("GROUP", 17, 17, sq60Var, ms60Var7);
        sq60 sq60Var2 = sq60.zzb;
        oq60 oq60Var19 = new oq60("DOUBLE_LIST", 18, 18, sq60Var2, ms60Var);
        oq60 oq60Var20 = new oq60("FLOAT_LIST", 19, 19, sq60Var2, ms60Var2);
        oq60 oq60Var21 = new oq60("INT64_LIST", 20, 20, sq60Var2, ms60Var3);
        oq60 oq60Var22 = new oq60("UINT64_LIST", 21, 21, sq60Var2, ms60Var3);
        oq60 oq60Var23 = new oq60("INT32_LIST", 22, 22, sq60Var2, ms60Var4);
        oq60 oq60Var24 = new oq60("FIXED64_LIST", 23, 23, sq60Var2, ms60Var3);
        oq60 oq60Var25 = new oq60("FIXED32_LIST", 24, 24, sq60Var2, ms60Var4);
        oq60 oq60Var26 = new oq60("BOOL_LIST", 25, 25, sq60Var2, ms60Var5);
        oq60 oq60Var27 = new oq60("STRING_LIST", 26, 26, sq60Var2, ms60Var6);
        oq60 oq60Var28 = new oq60("MESSAGE_LIST", 27, 27, sq60Var2, ms60Var7);
        oq60 oq60Var29 = new oq60("BYTES_LIST", 28, 28, sq60Var2, ms60Var8);
        oq60 oq60Var30 = new oq60("UINT32_LIST", 29, 29, sq60Var2, ms60Var4);
        oq60 oq60Var31 = new oq60("ENUM_LIST", 30, 30, sq60Var2, ms60Var9);
        oq60 oq60Var32 = new oq60("SFIXED32_LIST", 31, 31, sq60Var2, ms60Var4);
        oq60 oq60Var33 = new oq60("SFIXED64_LIST", 32, 32, sq60Var2, ms60Var3);
        oq60 oq60Var34 = new oq60("SINT32_LIST", 33, 33, sq60Var2, ms60Var4);
        oq60 oq60Var35 = new oq60("SINT64_LIST", 34, 34, sq60Var2, ms60Var3);
        sq60 sq60Var3 = sq60.zzc;
        oq60 oq60Var36 = new oq60("DOUBLE_LIST_PACKED", 35, 35, sq60Var3, ms60Var);
        zza = oq60Var36;
        oq60 oq60Var37 = new oq60("FLOAT_LIST_PACKED", 36, 36, sq60Var3, ms60Var2);
        oq60 oq60Var38 = new oq60("INT64_LIST_PACKED", 37, 37, sq60Var3, ms60Var3);
        oq60 oq60Var39 = new oq60("UINT64_LIST_PACKED", 38, 38, sq60Var3, ms60Var3);
        oq60 oq60Var40 = new oq60("INT32_LIST_PACKED", 39, 39, sq60Var3, ms60Var4);
        oq60 oq60Var41 = new oq60("FIXED64_LIST_PACKED", 40, 40, sq60Var3, ms60Var3);
        oq60 oq60Var42 = new oq60("FIXED32_LIST_PACKED", 41, 41, sq60Var3, ms60Var4);
        oq60 oq60Var43 = new oq60("BOOL_LIST_PACKED", 42, 42, sq60Var3, ms60Var5);
        oq60 oq60Var44 = new oq60("UINT32_LIST_PACKED", 43, 43, sq60Var3, ms60Var4);
        oq60 oq60Var45 = new oq60("ENUM_LIST_PACKED", 44, 44, sq60Var3, ms60Var9);
        oq60 oq60Var46 = new oq60("SFIXED32_LIST_PACKED", 45, 45, sq60Var3, ms60Var4);
        oq60 oq60Var47 = new oq60("SFIXED64_LIST_PACKED", 46, 46, sq60Var3, ms60Var3);
        oq60 oq60Var48 = new oq60("SINT32_LIST_PACKED", 47, 47, sq60Var3, ms60Var4);
        oq60 oq60Var49 = new oq60("SINT64_LIST_PACKED", 48, 48, sq60Var3, ms60Var3);
        zzb = oq60Var49;
        d = new oq60[]{oq60Var, oq60Var2, oq60Var3, oq60Var4, oq60Var5, oq60Var6, oq60Var7, oq60Var8, oq60Var9, oq60Var10, oq60Var11, oq60Var12, oq60Var13, oq60Var14, oq60Var15, oq60Var16, oq60Var17, oq60Var18, oq60Var19, oq60Var20, oq60Var21, oq60Var22, oq60Var23, oq60Var24, oq60Var25, oq60Var26, oq60Var27, oq60Var28, oq60Var29, oq60Var30, oq60Var31, oq60Var32, oq60Var33, oq60Var34, oq60Var35, oq60Var36, oq60Var37, oq60Var38, oq60Var39, oq60Var40, oq60Var41, oq60Var42, oq60Var43, oq60Var44, oq60Var45, oq60Var46, oq60Var47, oq60Var48, oq60Var49, new oq60("GROUP_LIST", 49, 49, sq60Var2, ms60Var7), new oq60("MAP", 50, 50, sq60.zzd, ms60.VOID)};
        oq60[] oq60VarArrValues = values();
        c = new oq60[oq60VarArrValues.length];
        for (oq60 oq60Var50 : oq60VarArrValues) {
            c[oq60Var50.b] = oq60Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oq60(String str, int i, int i2, sq60 sq60Var, ms60 ms60Var) {
        super(str, i);
        this.b = i2;
        int iOrdinal = sq60Var.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            ms60Var.zza();
        }
        if (sq60Var == sq60.zza) {
            int i3 = tq60.a[ms60Var.ordinal()];
        }
    }

    public static oq60[] values() {
        return (oq60[]) d.clone();
    }

    public final int zza() {
        return this.b;
    }
}
