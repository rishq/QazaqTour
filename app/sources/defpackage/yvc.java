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
public final class yvc {
    public static final yvc BOOL;
    public static final yvc BOOL_LIST;
    public static final yvc BOOL_LIST_PACKED;
    public static final yvc BYTES;
    public static final yvc BYTES_LIST;
    public static final yvc DOUBLE;
    public static final yvc DOUBLE_LIST;
    public static final yvc DOUBLE_LIST_PACKED;
    public static final yvc ENUM;
    public static final yvc ENUM_LIST;
    public static final yvc ENUM_LIST_PACKED;
    public static final yvc FIXED32;
    public static final yvc FIXED32_LIST;
    public static final yvc FIXED32_LIST_PACKED;
    public static final yvc FIXED64;
    public static final yvc FIXED64_LIST;
    public static final yvc FIXED64_LIST_PACKED;
    public static final yvc FLOAT;
    public static final yvc FLOAT_LIST;
    public static final yvc FLOAT_LIST_PACKED;
    public static final yvc GROUP;
    public static final yvc GROUP_LIST;
    public static final yvc INT32;
    public static final yvc INT32_LIST;
    public static final yvc INT32_LIST_PACKED;
    public static final yvc INT64;
    public static final yvc INT64_LIST;
    public static final yvc INT64_LIST_PACKED;
    public static final yvc MAP;
    public static final yvc MESSAGE;
    public static final yvc MESSAGE_LIST;
    public static final yvc SFIXED32;
    public static final yvc SFIXED32_LIST;
    public static final yvc SFIXED32_LIST_PACKED;
    public static final yvc SFIXED64;
    public static final yvc SFIXED64_LIST;
    public static final yvc SFIXED64_LIST_PACKED;
    public static final yvc SINT32;
    public static final yvc SINT32_LIST;
    public static final yvc SINT32_LIST_PACKED;
    public static final yvc SINT64;
    public static final yvc SINT64_LIST;
    public static final yvc SINT64_LIST_PACKED;
    public static final yvc STRING;
    public static final yvc STRING_LIST;
    public static final yvc UINT32;
    public static final yvc UINT32_LIST;
    public static final yvc UINT32_LIST_PACKED;
    public static final yvc UINT64;
    public static final yvc UINT64_LIST;
    public static final yvc UINT64_LIST_PACKED;
    public static final yvc[] g;
    public static final Type[] h;
    public static final /* synthetic */ yvc[] i;
    public final y6h b;
    public final byte c;
    public final vvc d;
    public final Class e;
    public final boolean f;

    static {
        vvc vvcVar = vvc.SCALAR;
        y6h y6hVar = y6h.DOUBLE;
        yvc yvcVar = new yvc("DOUBLE", 0, 0, vvcVar, y6hVar);
        DOUBLE = yvcVar;
        y6h y6hVar2 = y6h.FLOAT;
        yvc yvcVar2 = new yvc("FLOAT", 1, 1, vvcVar, y6hVar2);
        FLOAT = yvcVar2;
        y6h y6hVar3 = y6h.LONG;
        yvc yvcVar3 = new yvc("INT64", 2, 2, vvcVar, y6hVar3);
        INT64 = yvcVar3;
        yvc yvcVar4 = new yvc("UINT64", 3, 3, vvcVar, y6hVar3);
        UINT64 = yvcVar4;
        y6h y6hVar4 = y6h.INT;
        yvc yvcVar5 = new yvc("INT32", 4, 4, vvcVar, y6hVar4);
        INT32 = yvcVar5;
        yvc yvcVar6 = new yvc("FIXED64", 5, 5, vvcVar, y6hVar3);
        FIXED64 = yvcVar6;
        yvc yvcVar7 = new yvc("FIXED32", 6, 6, vvcVar, y6hVar4);
        FIXED32 = yvcVar7;
        y6h y6hVar5 = y6h.BOOLEAN;
        yvc yvcVar8 = new yvc("BOOL", 7, 7, vvcVar, y6hVar5);
        BOOL = yvcVar8;
        y6h y6hVar6 = y6h.STRING;
        yvc yvcVar9 = new yvc("STRING", 8, 8, vvcVar, y6hVar6);
        STRING = yvcVar9;
        y6h y6hVar7 = y6h.MESSAGE;
        yvc yvcVar10 = new yvc("MESSAGE", 9, 9, vvcVar, y6hVar7);
        MESSAGE = yvcVar10;
        y6h y6hVar8 = y6h.BYTE_STRING;
        yvc yvcVar11 = new yvc("BYTES", 10, 10, vvcVar, y6hVar8);
        BYTES = yvcVar11;
        yvc yvcVar12 = new yvc("UINT32", 11, 11, vvcVar, y6hVar4);
        UINT32 = yvcVar12;
        y6h y6hVar9 = y6h.ENUM;
        yvc yvcVar13 = new yvc("ENUM", 12, 12, vvcVar, y6hVar9);
        ENUM = yvcVar13;
        yvc yvcVar14 = new yvc("SFIXED32", 13, 13, vvcVar, y6hVar4);
        SFIXED32 = yvcVar14;
        yvc yvcVar15 = new yvc("SFIXED64", 14, 14, vvcVar, y6hVar3);
        SFIXED64 = yvcVar15;
        yvc yvcVar16 = new yvc("SINT32", 15, 15, vvcVar, y6hVar4);
        SINT32 = yvcVar16;
        yvc yvcVar17 = new yvc("SINT64", 16, 16, vvcVar, y6hVar3);
        SINT64 = yvcVar17;
        yvc yvcVar18 = new yvc("GROUP", 17, 17, vvcVar, y6hVar7);
        GROUP = yvcVar18;
        vvc vvcVar2 = vvc.VECTOR;
        yvc yvcVar19 = new yvc("DOUBLE_LIST", 18, 18, vvcVar2, y6hVar);
        DOUBLE_LIST = yvcVar19;
        yvc yvcVar20 = new yvc("FLOAT_LIST", 19, 19, vvcVar2, y6hVar2);
        FLOAT_LIST = yvcVar20;
        yvc yvcVar21 = new yvc("INT64_LIST", 20, 20, vvcVar2, y6hVar3);
        INT64_LIST = yvcVar21;
        yvc yvcVar22 = new yvc("UINT64_LIST", 21, 21, vvcVar2, y6hVar3);
        UINT64_LIST = yvcVar22;
        yvc yvcVar23 = new yvc("INT32_LIST", 22, 22, vvcVar2, y6hVar4);
        INT32_LIST = yvcVar23;
        yvc yvcVar24 = new yvc("FIXED64_LIST", 23, 23, vvcVar2, y6hVar3);
        FIXED64_LIST = yvcVar24;
        yvc yvcVar25 = new yvc("FIXED32_LIST", 24, 24, vvcVar2, y6hVar4);
        FIXED32_LIST = yvcVar25;
        yvc yvcVar26 = new yvc("BOOL_LIST", 25, 25, vvcVar2, y6hVar5);
        BOOL_LIST = yvcVar26;
        yvc yvcVar27 = new yvc("STRING_LIST", 26, 26, vvcVar2, y6hVar6);
        STRING_LIST = yvcVar27;
        yvc yvcVar28 = new yvc("MESSAGE_LIST", 27, 27, vvcVar2, y6hVar7);
        MESSAGE_LIST = yvcVar28;
        yvc yvcVar29 = new yvc("BYTES_LIST", 28, 28, vvcVar2, y6hVar8);
        BYTES_LIST = yvcVar29;
        yvc yvcVar30 = new yvc("UINT32_LIST", 29, 29, vvcVar2, y6hVar4);
        UINT32_LIST = yvcVar30;
        yvc yvcVar31 = new yvc("ENUM_LIST", 30, 30, vvcVar2, y6hVar9);
        ENUM_LIST = yvcVar31;
        yvc yvcVar32 = new yvc("SFIXED32_LIST", 31, 31, vvcVar2, y6hVar4);
        SFIXED32_LIST = yvcVar32;
        yvc yvcVar33 = new yvc("SFIXED64_LIST", 32, 32, vvcVar2, y6hVar3);
        SFIXED64_LIST = yvcVar33;
        yvc yvcVar34 = new yvc("SINT32_LIST", 33, 33, vvcVar2, y6hVar4);
        SINT32_LIST = yvcVar34;
        yvc yvcVar35 = new yvc("SINT64_LIST", 34, 34, vvcVar2, y6hVar3);
        SINT64_LIST = yvcVar35;
        vvc vvcVar3 = vvc.PACKED_VECTOR;
        yvc yvcVar36 = new yvc("DOUBLE_LIST_PACKED", 35, 35, vvcVar3, y6hVar);
        DOUBLE_LIST_PACKED = yvcVar36;
        yvc yvcVar37 = new yvc("FLOAT_LIST_PACKED", 36, 36, vvcVar3, y6hVar2);
        FLOAT_LIST_PACKED = yvcVar37;
        yvc yvcVar38 = new yvc("INT64_LIST_PACKED", 37, 37, vvcVar3, y6hVar3);
        INT64_LIST_PACKED = yvcVar38;
        yvc yvcVar39 = new yvc("UINT64_LIST_PACKED", 38, 38, vvcVar3, y6hVar3);
        UINT64_LIST_PACKED = yvcVar39;
        yvc yvcVar40 = new yvc("INT32_LIST_PACKED", 39, 39, vvcVar3, y6hVar4);
        INT32_LIST_PACKED = yvcVar40;
        yvc yvcVar41 = new yvc("FIXED64_LIST_PACKED", 40, 40, vvcVar3, y6hVar3);
        FIXED64_LIST_PACKED = yvcVar41;
        yvc yvcVar42 = new yvc("FIXED32_LIST_PACKED", 41, 41, vvcVar3, y6hVar4);
        FIXED32_LIST_PACKED = yvcVar42;
        yvc yvcVar43 = new yvc("BOOL_LIST_PACKED", 42, 42, vvcVar3, y6hVar5);
        BOOL_LIST_PACKED = yvcVar43;
        yvc yvcVar44 = new yvc("UINT32_LIST_PACKED", 43, 43, vvcVar3, y6hVar4);
        UINT32_LIST_PACKED = yvcVar44;
        yvc yvcVar45 = new yvc("ENUM_LIST_PACKED", 44, 44, vvcVar3, y6hVar9);
        ENUM_LIST_PACKED = yvcVar45;
        yvc yvcVar46 = new yvc("SFIXED32_LIST_PACKED", 45, 45, vvcVar3, y6hVar4);
        SFIXED32_LIST_PACKED = yvcVar46;
        yvc yvcVar47 = new yvc("SFIXED64_LIST_PACKED", 46, 46, vvcVar3, y6hVar3);
        SFIXED64_LIST_PACKED = yvcVar47;
        yvc yvcVar48 = new yvc("SINT32_LIST_PACKED", 47, 47, vvcVar3, y6hVar4);
        SINT32_LIST_PACKED = yvcVar48;
        yvc yvcVar49 = new yvc("SINT64_LIST_PACKED", 48, 48, vvcVar3, y6hVar3);
        SINT64_LIST_PACKED = yvcVar49;
        yvc yvcVar50 = new yvc("GROUP_LIST", 49, 49, vvcVar2, y6hVar7);
        GROUP_LIST = yvcVar50;
        yvc yvcVar51 = new yvc("MAP", 50, 50, vvc.MAP, y6h.VOID);
        MAP = yvcVar51;
        i = new yvc[]{yvcVar, yvcVar2, yvcVar3, yvcVar4, yvcVar5, yvcVar6, yvcVar7, yvcVar8, yvcVar9, yvcVar10, yvcVar11, yvcVar12, yvcVar13, yvcVar14, yvcVar15, yvcVar16, yvcVar17, yvcVar18, yvcVar19, yvcVar20, yvcVar21, yvcVar22, yvcVar23, yvcVar24, yvcVar25, yvcVar26, yvcVar27, yvcVar28, yvcVar29, yvcVar30, yvcVar31, yvcVar32, yvcVar33, yvcVar34, yvcVar35, yvcVar36, yvcVar37, yvcVar38, yvcVar39, yvcVar40, yvcVar41, yvcVar42, yvcVar43, yvcVar44, yvcVar45, yvcVar46, yvcVar47, yvcVar48, yvcVar49, yvcVar50, yvcVar51};
        h = new Type[0];
        yvc[] yvcVarArrValues = values();
        g = new yvc[yvcVarArrValues.length];
        for (yvc yvcVar52 : yvcVarArrValues) {
            g[yvcVar52.c] = yvcVar52;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yvc(String str, int i2, int i3, vvc vvcVar, y6h y6hVar) {
        int i4;
        super(str, i2);
        this.c = i3;
        this.d = vvcVar;
        this.b = y6hVar;
        int i5 = svc.a[vvcVar.ordinal()];
        if (i5 == 1 || i5 == 2) {
            this.e = y6hVar.getBoxedType();
        } else {
            this.e = null;
        }
        this.f = (vvcVar != vvc.SCALAR || (i4 = svc.b[y6hVar.ordinal()]) == 1 || i4 == 2 || i4 == 3) ? false : true;
    }

    public static yvc forId(int i2) {
        if (i2 < 0) {
            return null;
        }
        yvc[] yvcVarArr = g;
        if (i2 >= yvcVarArr.length) {
            return null;
        }
        return yvcVarArr[i2];
    }

    public static yvc valueOf(String str) {
        return (yvc) Enum.valueOf(yvc.class, str);
    }

    public static yvc[] values() {
        return (yvc[]) i.clone();
    }

    public y6h getJavaType() {
        return this.b;
    }

    public int id() {
        return this.c;
    }

    public boolean isList() {
        return this.d.isList();
    }

    public boolean isMap() {
        return this.d == vvc.MAP;
    }

    public boolean isPacked() {
        return vvc.PACKED_VECTOR.equals(this.d);
    }

    public boolean isPrimitiveScalar() {
        return this.f;
    }

    public boolean isScalar() {
        return this.d == vvc.SCALAR;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yvc.isValidForField(java.lang.reflect.Field):boolean");
    }
}
