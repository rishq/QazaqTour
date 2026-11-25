package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.http.LinkHeader;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum vch {
    BOOLEAN(l5r.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(l5r.CHAR, "char", "C", "java.lang.Character"),
    BYTE(l5r.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(l5r.SHORT, "short", "S", "java.lang.Short"),
    INT(l5r.INT, "int", "I", "java.lang.Integer"),
    FLOAT(l5r.FLOAT, "float", "F", "java.lang.Float"),
    LONG(l5r.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(l5r.DOUBLE, "double", "D", "java.lang.Double");

    public static final HashMap f = new HashMap();
    public static final EnumMap g = new EnumMap(l5r.class);
    public static final HashMap h = new HashMap();
    public static final HashSet i = new HashSet();
    public static final HashMap j = new HashMap();
    public final l5r b;
    public final String c;
    public final String d;
    public final evd e;

    static {
        for (vch vchVar : values()) {
            f.put(vchVar.getJavaKeywordName(), vchVar);
            g.put(vchVar.getPrimitiveType(), vchVar);
            h.put(vchVar.getDesc(), vchVar);
            String strReplace = vchVar.e.a.a.replace(CoreConstants.DOT, '/');
            i.add(strReplace);
            j.put(strReplace, rr4.r(new StringBuilder("("), vchVar.d, ")L", strReplace, ";"));
        }
    }

    vch(l5r l5rVar, String str, String str2, String str3) {
        if (l5rVar == null) {
            a(8);
            throw null;
        }
        this.b = l5rVar;
        this.c = str;
        this.d = str2;
        this.e = new evd(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    public static /* synthetic */ void a(int i2) {
        String str;
        int i3;
        if (i2 != 4 && i2 != 6) {
            switch (i2) {
                case 12:
                case 13:
                case 14:
                case 15:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i2 != 4 && i2 != 6) {
            switch (i2) {
                case 12:
                case 13:
                case 14:
                case 15:
                    i3 = 2;
                    break;
                default:
                    i3 = 3;
                    break;
            }
        } else {
            i3 = 2;
        }
        Object[] objArr = new Object[i3];
        switch (i2) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case 3:
            case 9:
                objArr[0] = "name";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 5:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 7:
            case 10:
                objArr[0] = "desc";
                break;
            case 8:
                objArr[0] = "primitiveType";
                break;
            case 11:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i2 != 4 && i2 != 6) {
            switch (i2) {
                case 12:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case 15:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i2) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case 3:
            case 5:
                objArr[2] = "get";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "getByDesc";
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 != 4 && i2 != 6) {
            switch (i2) {
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static vch get(String str) {
        if (str == null) {
            a(3);
            throw null;
        }
        vch vchVar = (vch) f.get(str);
        if (vchVar != null) {
            return vchVar;
        }
        k530.h("Non-primitive type name passed: ".concat(str));
        return null;
    }

    public String getDesc() {
        return this.d;
    }

    public String getJavaKeywordName() {
        return this.c;
    }

    public l5r getPrimitiveType() {
        l5r l5rVar = this.b;
        if (l5rVar != null) {
            return l5rVar;
        }
        a(12);
        throw null;
    }

    public evd getWrapperFqName() {
        return this.e;
    }

    public static vch get(l5r l5rVar) {
        if (l5rVar != null) {
            vch vchVar = (vch) g.get(l5rVar);
            if (vchVar != null) {
                return vchVar;
            }
            a(6);
            throw null;
        }
        a(5);
        throw null;
    }
}
