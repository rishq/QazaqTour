package com.qazaqtour.qazaqtour.db;

import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"com/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataCountry", "", "", "name", "iso_3166_code", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataCountry;", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataCountry;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getIso_3166_code", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class MetadataUpdater$MetadataCountry {
    public static final int $stable = 0;
    private final String iso_3166_code;
    private final String name;

    public MetadataUpdater$MetadataCountry(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.name = str;
        this.iso_3166_code = str2;
    }

    public static /* synthetic */ MetadataUpdater$MetadataCountry copy$default(MetadataUpdater$MetadataCountry metadataUpdater$MetadataCountry, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metadataUpdater$MetadataCountry.name;
        }
        if ((i & 2) != 0) {
            str2 = metadataUpdater$MetadataCountry.iso_3166_code;
        }
        return metadataUpdater$MetadataCountry.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIso_3166_code() {
        return this.iso_3166_code;
    }

    public final MetadataUpdater$MetadataCountry copy(String name, String iso_3166_code) {
        name.getClass();
        iso_3166_code.getClass();
        return new MetadataUpdater$MetadataCountry(name, iso_3166_code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetadataUpdater$MetadataCountry)) {
            return false;
        }
        MetadataUpdater$MetadataCountry metadataUpdater$MetadataCountry = (MetadataUpdater$MetadataCountry) other;
        return Intrinsics.f(this.name, metadataUpdater$MetadataCountry.name) && Intrinsics.f(this.iso_3166_code, metadataUpdater$MetadataCountry.iso_3166_code);
    }

    public final String getIso_3166_code() {
        return this.iso_3166_code;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.iso_3166_code.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return u.k("MetadataCountry(name=", this.name, ", iso_3166_code=", this.iso_3166_code, ")");
    }
}
