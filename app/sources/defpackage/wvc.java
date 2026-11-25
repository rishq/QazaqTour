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
/* JADX INFO: loaded from: classes2.dex */
public final class wvc {
    public static final wvc BOOL;
    public static final wvc BOOL_LIST;
    public static final wvc BOOL_LIST_PACKED;
    public static final wvc BYTES;
    public static final wvc BYTES_LIST;
    public static final wvc DOUBLE;
    public static final wvc DOUBLE_LIST;
    public static final wvc DOUBLE_LIST_PACKED;
    public static final wvc ENUM;
    public static final wvc ENUM_LIST;
    public static final wvc ENUM_LIST_PACKED;
    public static final wvc FIXED32;
    public static final wvc FIXED32_LIST;
    public static final wvc FIXED32_LIST_PACKED;
    public static final wvc FIXED64;
    public static final wvc FIXED64_LIST;
    public static final wvc FIXED64_LIST_PACKED;
    public static final wvc FLOAT;
    public static final wvc FLOAT_LIST;
    public static final wvc FLOAT_LIST_PACKED;
    public static final wvc GROUP;
    public static final wvc GROUP_LIST;
    public static final wvc INT32;
    public static final wvc INT32_LIST;
    public static final wvc INT32_LIST_PACKED;
    public static final wvc INT64;
    public static final wvc INT64_LIST;
    public static final wvc INT64_LIST_PACKED;
    public static final wvc MAP;
    public static final wvc MESSAGE;
    public static final wvc MESSAGE_LIST;
    public static final wvc SFIXED32;
    public static final wvc SFIXED32_LIST;
    public static final wvc SFIXED32_LIST_PACKED;
    public static final wvc SFIXED64;
    public static final wvc SFIXED64_LIST;
    public static final wvc SFIXED64_LIST_PACKED;
    public static final wvc SINT32;
    public static final wvc SINT32_LIST;
    public static final wvc SINT32_LIST_PACKED;
    public static final wvc SINT64;
    public static final wvc SINT64_LIST;
    public static final wvc SINT64_LIST_PACKED;
    public static final wvc STRING;
    public static final wvc STRING_LIST;
    public static final wvc UINT32;
    public static final wvc UINT32_LIST;
    public static final wvc UINT32_LIST_PACKED;
    public static final wvc UINT64;
    public static final wvc UINT64_LIST;
    public static final wvc UINT64_LIST_PACKED;
    public static final wvc[] g;
    public static final Type[] h;
    public static final /* synthetic */ wvc[] i;
    public final w6h b;
    public final byte c;
    public final tvc d;
    public final Class e;
    public final boolean f;

    static {
        tvc tvcVar = tvc.SCALAR;
        w6h w6hVar = w6h.DOUBLE;
        wvc wvcVar = new wvc("DOUBLE", 0, 0, tvcVar, w6hVar);
        DOUBLE = wvcVar;
        w6h w6hVar2 = w6h.FLOAT;
        wvc wvcVar2 = new wvc("FLOAT", 1, 1, tvcVar, w6hVar2);
        FLOAT = wvcVar2;
        w6h w6hVar3 = w6h.LONG;
        wvc wvcVar3 = new wvc("INT64", 2, 2, tvcVar, w6hVar3);
        INT64 = wvcVar3;
        wvc wvcVar4 = new wvc("UINT64", 3, 3, tvcVar, w6hVar3);
        UINT64 = wvcVar4;
        w6h w6hVar4 = w6h.INT;
        wvc wvcVar5 = new wvc("INT32", 4, 4, tvcVar, w6hVar4);
        INT32 = wvcVar5;
        wvc wvcVar6 = new wvc("FIXED64", 5, 5, tvcVar, w6hVar3);
        FIXED64 = wvcVar6;
        wvc wvcVar7 = new wvc("FIXED32", 6, 6, tvcVar, w6hVar4);
        FIXED32 = wvcVar7;
        w6h w6hVar5 = w6h.BOOLEAN;
        wvc wvcVar8 = new wvc("BOOL", 7, 7, tvcVar, w6hVar5);
        BOOL = wvcVar8;
        w6h w6hVar6 = w6h.STRING;
        wvc wvcVar9 = new wvc("STRING", 8, 8, tvcVar, w6hVar6);
        STRING = wvcVar9;
        w6h w6hVar7 = w6h.MESSAGE;
        wvc wvcVar10 = new wvc("MESSAGE", 9, 9, tvcVar, w6hVar7);
        MESSAGE = wvcVar10;
        w6h w6hVar8 = w6h.BYTE_STRING;
        wvc wvcVar11 = new wvc("BYTES", 10, 10, tvcVar, w6hVar8);
        BYTES = wvcVar11;
        wvc wvcVar12 = new wvc("UINT32", 11, 11, tvcVar, w6hVar4);
        UINT32 = wvcVar12;
        w6h w6hVar9 = w6h.ENUM;
        wvc wvcVar13 = new wvc("ENUM", 12, 12, tvcVar, w6hVar9);
        ENUM = wvcVar13;
        wvc wvcVar14 = new wvc("SFIXED32", 13, 13, tvcVar, w6hVar4);
        SFIXED32 = wvcVar14;
        wvc wvcVar15 = new wvc("SFIXED64", 14, 14, tvcVar, w6hVar3);
        SFIXED64 = wvcVar15;
        wvc wvcVar16 = new wvc("SINT32", 15, 15, tvcVar, w6hVar4);
        SINT32 = wvcVar16;
        wvc wvcVar17 = new wvc("SINT64", 16, 16, tvcVar, w6hVar3);
        SINT64 = wvcVar17;
        wvc wvcVar18 = new wvc("GROUP", 17, 17, tvcVar, w6hVar7);
        GROUP = wvcVar18;
        tvc tvcVar2 = tvc.VECTOR;
        wvc wvcVar19 = new wvc("DOUBLE_LIST", 18, 18, tvcVar2, w6hVar);
        DOUBLE_LIST = wvcVar19;
        wvc wvcVar20 = new wvc("FLOAT_LIST", 19, 19, tvcVar2, w6hVar2);
        FLOAT_LIST = wvcVar20;
        wvc wvcVar21 = new wvc("INT64_LIST", 20, 20, tvcVar2, w6hVar3);
        INT64_LIST = wvcVar21;
        wvc wvcVar22 = new wvc("UINT64_LIST", 21, 21, tvcVar2, w6hVar3);
        UINT64_LIST = wvcVar22;
        wvc wvcVar23 = new wvc("INT32_LIST", 22, 22, tvcVar2, w6hVar4);
        INT32_LIST = wvcVar23;
        wvc wvcVar24 = new wvc("FIXED64_LIST", 23, 23, tvcVar2, w6hVar3);
        FIXED64_LIST = wvcVar24;
        wvc wvcVar25 = new wvc("FIXED32_LIST", 24, 24, tvcVar2, w6hVar4);
        FIXED32_LIST = wvcVar25;
        wvc wvcVar26 = new wvc("BOOL_LIST", 25, 25, tvcVar2, w6hVar5);
        BOOL_LIST = wvcVar26;
        wvc wvcVar27 = new wvc("STRING_LIST", 26, 26, tvcVar2, w6hVar6);
        STRING_LIST = wvcVar27;
        wvc wvcVar28 = new wvc("MESSAGE_LIST", 27, 27, tvcVar2, w6hVar7);
        MESSAGE_LIST = wvcVar28;
        wvc wvcVar29 = new wvc("BYTES_LIST", 28, 28, tvcVar2, w6hVar8);
        BYTES_LIST = wvcVar29;
        wvc wvcVar30 = new wvc("UINT32_LIST", 29, 29, tvcVar2, w6hVar4);
        UINT32_LIST = wvcVar30;
        wvc wvcVar31 = new wvc("ENUM_LIST", 30, 30, tvcVar2, w6hVar9);
        ENUM_LIST = wvcVar31;
        wvc wvcVar32 = new wvc("SFIXED32_LIST", 31, 31, tvcVar2, w6hVar4);
        SFIXED32_LIST = wvcVar32;
        wvc wvcVar33 = new wvc("SFIXED64_LIST", 32, 32, tvcVar2, w6hVar3);
        SFIXED64_LIST = wvcVar33;
        wvc wvcVar34 = new wvc("SINT32_LIST", 33, 33, tvcVar2, w6hVar4);
        SINT32_LIST = wvcVar34;
        wvc wvcVar35 = new wvc("SINT64_LIST", 34, 34, tvcVar2, w6hVar3);
        SINT64_LIST = wvcVar35;
        tvc tvcVar3 = tvc.PACKED_VECTOR;
        wvc wvcVar36 = new wvc("DOUBLE_LIST_PACKED", 35, 35, tvcVar3, w6hVar);
        DOUBLE_LIST_PACKED = wvcVar36;
        wvc wvcVar37 = new wvc("FLOAT_LIST_PACKED", 36, 36, tvcVar3, w6hVar2);
        FLOAT_LIST_PACKED = wvcVar37;
        wvc wvcVar38 = new wvc("INT64_LIST_PACKED", 37, 37, tvcVar3, w6hVar3);
        INT64_LIST_PACKED = wvcVar38;
        wvc wvcVar39 = new wvc("UINT64_LIST_PACKED", 38, 38, tvcVar3, w6hVar3);
        UINT64_LIST_PACKED = wvcVar39;
        wvc wvcVar40 = new wvc("INT32_LIST_PACKED", 39, 39, tvcVar3, w6hVar4);
        INT32_LIST_PACKED = wvcVar40;
        wvc wvcVar41 = new wvc("FIXED64_LIST_PACKED", 40, 40, tvcVar3, w6hVar3);
        FIXED64_LIST_PACKED = wvcVar41;
        wvc wvcVar42 = new wvc("FIXED32_LIST_PACKED", 41, 41, tvcVar3, w6hVar4);
        FIXED32_LIST_PACKED = wvcVar42;
        wvc wvcVar43 = new wvc("BOOL_LIST_PACKED", 42, 42, tvcVar3, w6hVar5);
        BOOL_LIST_PACKED = wvcVar43;
        wvc wvcVar44 = new wvc("UINT32_LIST_PACKED", 43, 43, tvcVar3, w6hVar4);
        UINT32_LIST_PACKED = wvcVar44;
        wvc wvcVar45 = new wvc("ENUM_LIST_PACKED", 44, 44, tvcVar3, w6hVar9);
        ENUM_LIST_PACKED = wvcVar45;
        wvc wvcVar46 = new wvc("SFIXED32_LIST_PACKED", 45, 45, tvcVar3, w6hVar4);
        SFIXED32_LIST_PACKED = wvcVar46;
        wvc wvcVar47 = new wvc("SFIXED64_LIST_PACKED", 46, 46, tvcVar3, w6hVar3);
        SFIXED64_LIST_PACKED = wvcVar47;
        wvc wvcVar48 = new wvc("SINT32_LIST_PACKED", 47, 47, tvcVar3, w6hVar4);
        SINT32_LIST_PACKED = wvcVar48;
        wvc wvcVar49 = new wvc("SINT64_LIST_PACKED", 48, 48, tvcVar3, w6hVar3);
        SINT64_LIST_PACKED = wvcVar49;
        wvc wvcVar50 = new wvc("GROUP_LIST", 49, 49, tvcVar2, w6hVar7);
        GROUP_LIST = wvcVar50;
        wvc wvcVar51 = new wvc("MAP", 50, 50, tvc.MAP, w6h.VOID);
        MAP = wvcVar51;
        i = new wvc[]{wvcVar, wvcVar2, wvcVar3, wvcVar4, wvcVar5, wvcVar6, wvcVar7, wvcVar8, wvcVar9, wvcVar10, wvcVar11, wvcVar12, wvcVar13, wvcVar14, wvcVar15, wvcVar16, wvcVar17, wvcVar18, wvcVar19, wvcVar20, wvcVar21, wvcVar22, wvcVar23, wvcVar24, wvcVar25, wvcVar26, wvcVar27, wvcVar28, wvcVar29, wvcVar30, wvcVar31, wvcVar32, wvcVar33, wvcVar34, wvcVar35, wvcVar36, wvcVar37, wvcVar38, wvcVar39, wvcVar40, wvcVar41, wvcVar42, wvcVar43, wvcVar44, wvcVar45, wvcVar46, wvcVar47, wvcVar48, wvcVar49, wvcVar50, wvcVar51};
        h = new Type[0];
        wvc[] wvcVarArrValues = values();
        g = new wvc[wvcVarArrValues.length];
        for (wvc wvcVar52 : wvcVarArrValues) {
            g[wvcVar52.c] = wvcVar52;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wvc(String str, int i2, int i3, tvc tvcVar, w6h w6hVar) {
        int i4;
        super(str, i2);
        this.c = i3;
        this.d = tvcVar;
        this.b = w6hVar;
        int i5 = qvc.a[tvcVar.ordinal()];
        if (i5 == 1 || i5 == 2) {
            this.e = w6hVar.getBoxedType();
        } else {
            this.e = null;
        }
        this.f = (tvcVar != tvc.SCALAR || (i4 = qvc.b[w6hVar.ordinal()]) == 1 || i4 == 2 || i4 == 3) ? false : true;
    }

    public static wvc forId(int i2) {
        if (i2 < 0) {
            return null;
        }
        wvc[] wvcVarArr = g;
        if (i2 >= wvcVarArr.length) {
            return null;
        }
        return wvcVarArr[i2];
    }

    public static wvc valueOf(String str) {
        return (wvc) Enum.valueOf(wvc.class, str);
    }

    public static wvc[] values() {
        return (wvc[]) i.clone();
    }

    public w6h getJavaType() {
        return this.b;
    }

    public int id() {
        return this.c;
    }

    public boolean isList() {
        return this.d.isList();
    }

    public boolean isMap() {
        return this.d == tvc.MAP;
    }

    public boolean isPacked() {
        return tvc.PACKED_VECTOR.equals(this.d);
    }

    public boolean isPrimitiveScalar() {
        return this.f;
    }

    public boolean isScalar() {
        return this.d == tvc.SCALAR;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wvc.isValidForField(java.lang.reflect.Field):boolean");
    }
}
