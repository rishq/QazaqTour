package com.mapbox.common.module.provider;

import ch.qos.logback.core.CoreConstants;
import defpackage.hik;
import defpackage.iik;
import defpackage.ndx;
import io.ktor.http.LinkHeader;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/mapbox/common/module/provider/MapboxInvalidModuleException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Liik;", LinkHeader.Parameters.Type, "<init>", "(Liik;)V", "component1", "()Liik;", "copy", "(Liik;)Lcom/mapbox/common/module/provider/MapboxInvalidModuleException;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Liik;", "common-android"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MapboxInvalidModuleException extends RuntimeException {
    private final iik type;

    public MapboxInvalidModuleException(iik iikVar) {
        iikVar.getClass();
        StringBuilder sb = new StringBuilder("\n    ");
        sb.append(iikVar.name());
        sb.append(" has been excluded from build but a correct alternative was not provided.\n    Make sure that:\n    - Your custom module implements ");
        sb.append(iikVar.getInterfacePackage());
        sb.append(CoreConstants.DOT);
        sb.append(iikVar.getInterfaceClassName());
        sb.append(".\n    - Your custom module class is annotated with @");
        sb.append(hik.class.getSimpleName());
        sb.append(CoreConstants.LEFT_PARENTHESIS_CHAR);
        sb.append(iik.class.getSimpleName());
        sb.append(CoreConstants.DOT);
        sb.append(iikVar.name());
        sb.append(").\n    - You've provided a `ModuleProvider` instance to ");
        sb.append(String.format("Mapbox_%sModuleConfiguration", Arrays.copyOf(new Object[]{iikVar.getSimplifiedName()}, 1)));
        sb.append("#set");
        Locale locale = Locale.getDefault();
        locale.getClass();
        sb.append(c.h("moduleProvider", locale));
        sb.append(" before initializing the library,\n      unless `enableConfiguration` flag is set to false and your implementation has a public, non-arg constructor or is a Kotlin object.\n  ");
        super(ndx.c(sb.toString()));
        this.type = iikVar;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final iik getType() {
        return this.type;
    }

    public static /* synthetic */ MapboxInvalidModuleException copy$default(MapboxInvalidModuleException mapboxInvalidModuleException, iik iikVar, int i, Object obj) {
        if ((i & 1) != 0) {
            iikVar = mapboxInvalidModuleException.type;
        }
        return mapboxInvalidModuleException.copy(iikVar);
    }

    public final MapboxInvalidModuleException copy(iik type) {
        type.getClass();
        return new MapboxInvalidModuleException(type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MapboxInvalidModuleException) && this.type == ((MapboxInvalidModuleException) other).type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "MapboxInvalidModuleException(type=" + this.type + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
