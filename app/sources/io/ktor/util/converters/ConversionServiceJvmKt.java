package io.ktor.util.converters;

import defpackage.ceh;
import defpackage.tos;
import defpackage.uos;
import defpackage.vbh;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b2\u0006\u0010\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "value", "Lceh;", "klass", "", "platformDefaultFromValues", "(Ljava/lang/String;Lceh;)Ljava/lang/Object;", "convertSimpleTypes", "", "platformDefaultToValues", "(Ljava/lang/Object;)Ljava/util/List;", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConversionServiceJvmKt {
    private static final Object convertSimpleTypes(String str, ceh cehVar) {
        uos uosVar = tos.a;
        if (Intrinsics.f(cehVar, uosVar.b(Integer.class))) {
            return Integer.valueOf(Integer.parseInt(str));
        }
        if (Intrinsics.f(cehVar, uosVar.b(Float.class))) {
            return Float.valueOf(Float.parseFloat(str));
        }
        if (Intrinsics.f(cehVar, uosVar.b(Double.class))) {
            return Double.valueOf(Double.parseDouble(str));
        }
        if (Intrinsics.f(cehVar, uosVar.b(Long.class))) {
            return Long.valueOf(Long.parseLong(str));
        }
        if (Intrinsics.f(cehVar, uosVar.b(Short.class))) {
            return Short.valueOf(Short.parseShort(str));
        }
        if (Intrinsics.f(cehVar, uosVar.b(Boolean.class))) {
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        if (Intrinsics.f(cehVar, uosVar.b(String.class))) {
            return str;
        }
        if (Intrinsics.f(cehVar, uosVar.b(Character.class))) {
            return Character.valueOf(str.charAt(0));
        }
        if (Intrinsics.f(cehVar, uosVar.b(BigDecimal.class))) {
            return new BigDecimal(str);
        }
        if (Intrinsics.f(cehVar, uosVar.b(BigInteger.class))) {
            return new BigInteger(str);
        }
        if (Intrinsics.f(cehVar, uosVar.b(UUID.class))) {
            return UUID.fromString(str);
        }
        return null;
    }

    public static final Object platformDefaultFromValues(String str, ceh cehVar) throws DataConversionException {
        str.getClass();
        cehVar.getClass();
        Object objConvertSimpleTypes = convertSimpleTypes(str, cehVar);
        if (objConvertSimpleTypes != null) {
            return objConvertSimpleTypes;
        }
        Object obj = null;
        if (!vbh.E(cehVar).isEnum()) {
            return null;
        }
        Object[] enumConstants = vbh.E(cehVar).getEnumConstants();
        if (enumConstants != null) {
            for (Object obj2 : enumConstants) {
                obj2.getClass();
                if (Intrinsics.f(((Enum) obj2).name(), str)) {
                    obj = obj2;
                    break;
                }
            }
            if (obj != null) {
                return obj;
            }
        }
        throw new DataConversionException("Value " + str + " is not a enum member name of " + cehVar);
    }

    public static final List<String> platformDefaultToValues(Object obj) {
        obj.getClass();
        if (obj instanceof Enum) {
            return a.c(((Enum) obj).name());
        }
        if (obj instanceof Integer) {
            return a.c(((Integer) obj).toString());
        }
        if (obj instanceof Float) {
            return a.c(((Float) obj).toString());
        }
        if (obj instanceof Double) {
            return a.c(((Double) obj).toString());
        }
        if (obj instanceof Long) {
            return a.c(((Long) obj).toString());
        }
        if (obj instanceof Boolean) {
            return a.c(((Boolean) obj).toString());
        }
        if (obj instanceof Short) {
            return a.c(((Short) obj).toString());
        }
        if (obj instanceof String) {
            return a.c(((String) obj).toString());
        }
        if (obj instanceof Character) {
            return a.c(((Character) obj).toString());
        }
        if (obj instanceof BigDecimal) {
            return a.c(((BigDecimal) obj).toString());
        }
        if (obj instanceof BigInteger) {
            return a.c(((BigInteger) obj).toString());
        }
        if (obj instanceof UUID) {
            return a.c(((UUID) obj).toString());
        }
        return null;
    }
}
