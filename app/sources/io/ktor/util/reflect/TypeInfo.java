package io.ktor.util.reflect;

import ch.qos.logback.core.CoreConstants;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.v39;
import io.ktor.http.LinkHeader;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0017\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lio/ktor/util/reflect/TypeInfo;", "", "Lceh;", LinkHeader.Parameters.Type, "Lfgh;", "kotlinType", "<init>", "(Lceh;Lfgh;)V", "Ljava/lang/reflect/Type;", "Lio/ktor/util/reflect/Type;", "reifiedType", "(Lceh;Ljava/lang/reflect/Type;Lfgh;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "Lceh;", "getType", "()Lceh;", "Lfgh;", "getKotlinType", "()Lfgh;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypeInfo {
    private final fgh kotlinType;
    private final ceh type;

    public TypeInfo(ceh cehVar, fgh fghVar) {
        cehVar.getClass();
        this.type = cehVar;
        this.kotlinType = fghVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeInfo)) {
            return false;
        }
        fgh fghVar = this.kotlinType;
        if (fghVar == null) {
            TypeInfo typeInfo = (TypeInfo) other;
            if (typeInfo.kotlinType == null) {
                return Intrinsics.f(this.type, typeInfo.type);
            }
        }
        return Intrinsics.f(fghVar, ((TypeInfo) other).kotlinType);
    }

    public final fgh getKotlinType() {
        return this.kotlinType;
    }

    public final ceh getType() {
        return this.type;
    }

    public int hashCode() {
        fgh fghVar = this.kotlinType;
        return fghVar != null ? fghVar.hashCode() : this.type.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.kotlinType;
        if (obj == null) {
            obj = this.type;
        }
        sb.append(obj);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }

    public /* synthetic */ TypeInfo(ceh cehVar, fgh fghVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cehVar, (i & 2) != 0 ? null : fghVar);
    }

    public /* synthetic */ TypeInfo(ceh cehVar, Type type, fgh fghVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cehVar, type, (i & 4) != 0 ? null : fghVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @v39
    public TypeInfo(ceh cehVar, Type type, fgh fghVar) {
        this(cehVar, fghVar);
        cehVar.getClass();
        type.getClass();
    }
}
