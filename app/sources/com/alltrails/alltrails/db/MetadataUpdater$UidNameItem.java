package com.alltrails.alltrails.db;

import com.google.gson.annotations.SerializedName;
import defpackage.fbu;
import defpackage.jwo;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"com/alltrails/alltrails/db/MetadataUpdater$UidNameItem", "", "", "name", "uid", "", "sortOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "Lcom/alltrails/alltrails/db/MetadataUpdater$UidNameItem;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/alltrails/alltrails/db/MetadataUpdater$UidNameItem;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getUid", "Ljava/lang/Integer;", "getSortOrder", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class MetadataUpdater$UidNameItem {
    public static final int $stable = 0;
    private final String name;

    @SerializedName("order")
    private final Integer sortOrder;
    private final String uid;

    public MetadataUpdater$UidNameItem(String str, String str2, Integer num) {
        str.getClass();
        str2.getClass();
        this.name = str;
        this.uid = str2;
        this.sortOrder = num;
    }

    public static /* synthetic */ MetadataUpdater$UidNameItem copy$default(MetadataUpdater$UidNameItem metadataUpdater$UidNameItem, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metadataUpdater$UidNameItem.name;
        }
        if ((i & 2) != 0) {
            str2 = metadataUpdater$UidNameItem.uid;
        }
        if ((i & 4) != 0) {
            num = metadataUpdater$UidNameItem.sortOrder;
        }
        return metadataUpdater$UidNameItem.copy(str, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSortOrder() {
        return this.sortOrder;
    }

    public final MetadataUpdater$UidNameItem copy(String name, String uid, Integer sortOrder) {
        name.getClass();
        uid.getClass();
        return new MetadataUpdater$UidNameItem(name, uid, sortOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetadataUpdater$UidNameItem)) {
            return false;
        }
        MetadataUpdater$UidNameItem metadataUpdater$UidNameItem = (MetadataUpdater$UidNameItem) other;
        return Intrinsics.f(this.name, metadataUpdater$UidNameItem.name) && Intrinsics.f(this.uid, metadataUpdater$UidNameItem.uid) && Intrinsics.f(this.sortOrder, metadataUpdater$UidNameItem.sortOrder);
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSortOrder() {
        return this.sortOrder;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return fbu.a(this.name.hashCode() * 31, 31, this.uid) + (this.sortOrder == null ? 0 : this.sortOrder.hashCode());
    }

    public String toString() {
        String str = this.name;
        String str2 = this.uid;
        return jwo.l(rr4.w("UidNameItem(name=", str, ", uid=", str2, ", sortOrder="), this.sortOrder, ")");
    }
}
