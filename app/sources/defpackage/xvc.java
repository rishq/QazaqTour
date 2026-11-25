package defpackage;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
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
public final class xvc {
    public static final xvc BOOL;
    public static final xvc BOOL_LIST;
    public static final xvc BOOL_LIST_PACKED;
    public static final xvc BYTES;
    public static final xvc BYTES_LIST;
    public static final xvc DOUBLE;
    public static final xvc DOUBLE_LIST;
    public static final xvc DOUBLE_LIST_PACKED;
    public static final xvc ENUM;
    public static final xvc ENUM_LIST;
    public static final xvc ENUM_LIST_PACKED;
    public static final xvc FIXED32;
    public static final xvc FIXED32_LIST;
    public static final xvc FIXED32_LIST_PACKED;
    public static final xvc FIXED64;
    public static final xvc FIXED64_LIST;
    public static final xvc FIXED64_LIST_PACKED;
    public static final xvc FLOAT;
    public static final xvc FLOAT_LIST;
    public static final xvc FLOAT_LIST_PACKED;
    public static final xvc GROUP;
    public static final xvc GROUP_LIST;
    public static final xvc INT32;
    public static final xvc INT32_LIST;
    public static final xvc INT32_LIST_PACKED;
    public static final xvc INT64;
    public static final xvc INT64_LIST;
    public static final xvc INT64_LIST_PACKED;
    public static final xvc MAP;
    public static final xvc MESSAGE;
    public static final xvc MESSAGE_LIST;
    public static final xvc SFIXED32;
    public static final xvc SFIXED32_LIST;
    public static final xvc SFIXED32_LIST_PACKED;
    public static final xvc SFIXED64;
    public static final xvc SFIXED64_LIST;
    public static final xvc SFIXED64_LIST_PACKED;
    public static final xvc SINT32;
    public static final xvc SINT32_LIST;
    public static final xvc SINT32_LIST_PACKED;
    public static final xvc SINT64;
    public static final xvc SINT64_LIST;
    public static final xvc SINT64_LIST_PACKED;
    public static final xvc STRING;
    public static final xvc STRING_LIST;
    public static final xvc UINT32;
    public static final xvc UINT32_LIST;
    public static final xvc UINT32_LIST_PACKED;
    public static final xvc UINT64;
    public static final xvc UINT64_LIST;
    public static final xvc UINT64_LIST_PACKED;
    public static final xvc[] g;
    public static final Type[] h;
    public static final /* synthetic */ xvc[] i;
    public final x6h b;
    public final byte c;
    public final uvc d;
    public final Class e;
    public final boolean f;

    static {
        uvc uvcVar = uvc.SCALAR;
        x6h x6hVar = x6h.DOUBLE;
        xvc xvcVar = new xvc("DOUBLE", 0, 0, uvcVar, x6hVar);
        DOUBLE = xvcVar;
        x6h x6hVar2 = x6h.FLOAT;
        xvc xvcVar2 = new xvc("FLOAT", 1, 1, uvcVar, x6hVar2);
        FLOAT = xvcVar2;
        x6h x6hVar3 = x6h.LONG;
        xvc xvcVar3 = new xvc("INT64", 2, 2, uvcVar, x6hVar3);
        INT64 = xvcVar3;
        xvc xvcVar4 = new xvc("UINT64", 3, 3, uvcVar, x6hVar3);
        UINT64 = xvcVar4;
        x6h x6hVar4 = x6h.INT;
        xvc xvcVar5 = new xvc("INT32", 4, 4, uvcVar, x6hVar4);
        INT32 = xvcVar5;
        xvc xvcVar6 = new xvc("FIXED64", 5, 5, uvcVar, x6hVar3);
        FIXED64 = xvcVar6;
        xvc xvcVar7 = new xvc("FIXED32", 6, 6, uvcVar, x6hVar4);
        FIXED32 = xvcVar7;
        x6h x6hVar5 = x6h.BOOLEAN;
        xvc xvcVar8 = new xvc("BOOL", 7, 7, uvcVar, x6hVar5);
        BOOL = xvcVar8;
        x6h x6hVar6 = x6h.STRING;
        xvc xvcVar9 = new xvc("STRING", 8, 8, uvcVar, x6hVar6);
        STRING = xvcVar9;
        x6h x6hVar7 = x6h.MESSAGE;
        xvc xvcVar10 = new xvc("MESSAGE", 9, 9, uvcVar, x6hVar7);
        MESSAGE = xvcVar10;
        x6h x6hVar8 = x6h.BYTE_STRING;
        xvc xvcVar11 = new xvc("BYTES", 10, 10, uvcVar, x6hVar8);
        BYTES = xvcVar11;
        xvc xvcVar12 = new xvc("UINT32", 11, 11, uvcVar, x6hVar4);
        UINT32 = xvcVar12;
        x6h x6hVar9 = x6h.ENUM;
        xvc xvcVar13 = new xvc("ENUM", 12, 12, uvcVar, x6hVar9);
        ENUM = xvcVar13;
        xvc xvcVar14 = new xvc("SFIXED32", 13, 13, uvcVar, x6hVar4);
        SFIXED32 = xvcVar14;
        xvc xvcVar15 = new xvc("SFIXED64", 14, 14, uvcVar, x6hVar3);
        SFIXED64 = xvcVar15;
        xvc xvcVar16 = new xvc("SINT32", 15, 15, uvcVar, x6hVar4);
        SINT32 = xvcVar16;
        xvc xvcVar17 = new xvc("SINT64", 16, 16, uvcVar, x6hVar3);
        SINT64 = xvcVar17;
        xvc xvcVar18 = new xvc("GROUP", 17, 17, uvcVar, x6hVar7);
        GROUP = xvcVar18;
        uvc uvcVar2 = uvc.VECTOR;
        xvc xvcVar19 = new xvc("DOUBLE_LIST", 18, 18, uvcVar2, x6hVar);
        DOUBLE_LIST = xvcVar19;
        xvc xvcVar20 = new xvc("FLOAT_LIST", 19, 19, uvcVar2, x6hVar2);
        FLOAT_LIST = xvcVar20;
        xvc xvcVar21 = new xvc("INT64_LIST", 20, 20, uvcVar2, x6hVar3);
        INT64_LIST = xvcVar21;
        xvc xvcVar22 = new xvc("UINT64_LIST", 21, 21, uvcVar2, x6hVar3);
        UINT64_LIST = xvcVar22;
        xvc xvcVar23 = new xvc("INT32_LIST", 22, 22, uvcVar2, x6hVar4);
        INT32_LIST = xvcVar23;
        xvc xvcVar24 = new xvc("FIXED64_LIST", 23, 23, uvcVar2, x6hVar3);
        FIXED64_LIST = xvcVar24;
        xvc xvcVar25 = new xvc("FIXED32_LIST", 24, 24, uvcVar2, x6hVar4);
        FIXED32_LIST = xvcVar25;
        xvc xvcVar26 = new xvc("BOOL_LIST", 25, 25, uvcVar2, x6hVar5);
        BOOL_LIST = xvcVar26;
        xvc xvcVar27 = new xvc("STRING_LIST", 26, 26, uvcVar2, x6hVar6);
        STRING_LIST = xvcVar27;
        xvc xvcVar28 = new xvc("MESSAGE_LIST", 27, 27, uvcVar2, x6hVar7);
        MESSAGE_LIST = xvcVar28;
        xvc xvcVar29 = new xvc("BYTES_LIST", 28, 28, uvcVar2, x6hVar8);
        BYTES_LIST = xvcVar29;
        xvc xvcVar30 = new xvc("UINT32_LIST", 29, 29, uvcVar2, x6hVar4);
        UINT32_LIST = xvcVar30;
        xvc xvcVar31 = new xvc("ENUM_LIST", 30, 30, uvcVar2, x6hVar9);
        ENUM_LIST = xvcVar31;
        xvc xvcVar32 = new xvc("SFIXED32_LIST", 31, 31, uvcVar2, x6hVar4);
        SFIXED32_LIST = xvcVar32;
        xvc xvcVar33 = new xvc("SFIXED64_LIST", 32, 32, uvcVar2, x6hVar3);
        SFIXED64_LIST = xvcVar33;
        xvc xvcVar34 = new xvc("SINT32_LIST", 33, 33, uvcVar2, x6hVar4);
        SINT32_LIST = xvcVar34;
        xvc xvcVar35 = new xvc("SINT64_LIST", 34, 34, uvcVar2, x6hVar3);
        SINT64_LIST = xvcVar35;
        uvc uvcVar3 = uvc.PACKED_VECTOR;
        xvc xvcVar36 = new xvc("DOUBLE_LIST_PACKED", 35, 35, uvcVar3, x6hVar);
        DOUBLE_LIST_PACKED = xvcVar36;
        xvc xvcVar37 = new xvc("FLOAT_LIST_PACKED", 36, 36, uvcVar3, x6hVar2);
        FLOAT_LIST_PACKED = xvcVar37;
        xvc xvcVar38 = new xvc("INT64_LIST_PACKED", 37, 37, uvcVar3, x6hVar3);
        INT64_LIST_PACKED = xvcVar38;
        xvc xvcVar39 = new xvc("UINT64_LIST_PACKED", 38, 38, uvcVar3, x6hVar3);
        UINT64_LIST_PACKED = xvcVar39;
        xvc xvcVar40 = new xvc("INT32_LIST_PACKED", 39, 39, uvcVar3, x6hVar4);
        INT32_LIST_PACKED = xvcVar40;
        xvc xvcVar41 = new xvc("FIXED64_LIST_PACKED", 40, 40, uvcVar3, x6hVar3);
        FIXED64_LIST_PACKED = xvcVar41;
        xvc xvcVar42 = new xvc("FIXED32_LIST_PACKED", 41, 41, uvcVar3, x6hVar4);
        FIXED32_LIST_PACKED = xvcVar42;
        xvc xvcVar43 = new xvc("BOOL_LIST_PACKED", 42, 42, uvcVar3, x6hVar5);
        BOOL_LIST_PACKED = xvcVar43;
        xvc xvcVar44 = new xvc("UINT32_LIST_PACKED", 43, 43, uvcVar3, x6hVar4);
        UINT32_LIST_PACKED = xvcVar44;
        xvc xvcVar45 = new xvc("ENUM_LIST_PACKED", 44, 44, uvcVar3, x6hVar9);
        ENUM_LIST_PACKED = xvcVar45;
        xvc xvcVar46 = new xvc("SFIXED32_LIST_PACKED", 45, 45, uvcVar3, x6hVar4);
        SFIXED32_LIST_PACKED = xvcVar46;
        xvc xvcVar47 = new xvc("SFIXED64_LIST_PACKED", 46, 46, uvcVar3, x6hVar3);
        SFIXED64_LIST_PACKED = xvcVar47;
        xvc xvcVar48 = new xvc("SINT32_LIST_PACKED", 47, 47, uvcVar3, x6hVar4);
        SINT32_LIST_PACKED = xvcVar48;
        xvc xvcVar49 = new xvc("SINT64_LIST_PACKED", 48, 48, uvcVar3, x6hVar3);
        SINT64_LIST_PACKED = xvcVar49;
        xvc xvcVar50 = new xvc("GROUP_LIST", 49, 49, uvcVar2, x6hVar7);
        GROUP_LIST = xvcVar50;
        xvc xvcVar51 = new xvc("MAP", 50, 50, uvc.MAP, x6h.VOID);
        MAP = xvcVar51;
        i = new xvc[]{xvcVar, xvcVar2, xvcVar3, xvcVar4, xvcVar5, xvcVar6, xvcVar7, xvcVar8, xvcVar9, xvcVar10, xvcVar11, xvcVar12, xvcVar13, xvcVar14, xvcVar15, xvcVar16, xvcVar17, xvcVar18, xvcVar19, xvcVar20, xvcVar21, xvcVar22, xvcVar23, xvcVar24, xvcVar25, xvcVar26, xvcVar27, xvcVar28, xvcVar29, xvcVar30, xvcVar31, xvcVar32, xvcVar33, xvcVar34, xvcVar35, xvcVar36, xvcVar37, xvcVar38, xvcVar39, xvcVar40, xvcVar41, xvcVar42, xvcVar43, xvcVar44, xvcVar45, xvcVar46, xvcVar47, xvcVar48, xvcVar49, xvcVar50, xvcVar51};
        h = new Type[0];
        xvc[] xvcVarArrValues = values();
        g = new xvc[xvcVarArrValues.length];
        for (xvc xvcVar52 : xvcVarArrValues) {
            g[xvcVar52.c] = xvcVar52;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xvc(String str, int i2, int i3, uvc uvcVar, x6h x6hVar) {
        int i4;
        super(str, i2);
        this.c = i3;
        this.d = uvcVar;
        this.b = x6hVar;
        int i5 = rvc.a[uvcVar.ordinal()];
        if (i5 == 1 || i5 == 2) {
            this.e = x6hVar.getBoxedType();
        } else {
            this.e = null;
        }
        this.f = (uvcVar != uvc.SCALAR || (i4 = rvc.b[x6hVar.ordinal()]) == 1 || i4 == 2 || i4 == 3) ? false : true;
    }

    public static xvc forId(int i2) {
        if (i2 < 0) {
            return null;
        }
        xvc[] xvcVarArr = g;
        if (i2 >= xvcVarArr.length) {
            return null;
        }
        return xvcVarArr[i2];
    }

    public static xvc valueOf(String str) {
        return (xvc) Enum.valueOf(xvc.class, str);
    }

    public static xvc[] values() {
        return (xvc[]) i.clone();
    }

    public x6h getJavaType() {
        return this.b;
    }

    public int id() {
        return this.c;
    }

    public boolean isList() {
        return this.d.isList();
    }

    public boolean isMap() {
        return this.d == uvc.MAP;
    }

    public boolean isPacked() {
        return uvc.PACKED_VECTOR.equals(this.d);
    }

    public boolean isPrimitiveScalar() {
        return this.f;
    }

    public boolean isScalar() {
        return this.d == uvc.SCALAR;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0030, code lost:
    
        r11 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isValidForField(java.lang.reflect.Field r11) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xvc.isValidForField(java.lang.reflect.Field):boolean");
    }
}
