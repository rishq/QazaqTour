package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uzr {
    private final String itemId;
    private final olc reactionSummary;

    public uzr(String str, olc olcVar) {
        str.getClass();
        olcVar.getClass();
        this.itemId = str;
        this.reactionSummary = olcVar;
    }

    public static /* synthetic */ uzr copy$default(uzr uzrVar, String str, olc olcVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uzrVar.itemId;
        }
        if ((i & 2) != 0) {
            olcVar = uzrVar.reactionSummary;
        }
        return uzrVar.copy(str, olcVar);
    }

    public final String component1() {
        return this.itemId;
    }

    public final olc component2() {
        return this.reactionSummary;
    }

    public final uzr copy(String str, olc olcVar) {
        str.getClass();
        olcVar.getClass();
        return new uzr(str, olcVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uzr)) {
            return false;
        }
        uzr uzrVar = (uzr) obj;
        return Intrinsics.f(this.itemId, uzrVar.itemId) && Intrinsics.f(this.reactionSummary, uzrVar.reactionSummary);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final olc getReactionSummary() {
        return this.reactionSummary;
    }

    public int hashCode() {
        return this.reactionSummary.hashCode() + (this.itemId.hashCode() * 31);
    }

    public String toString() {
        return "ReactedFeedItem(itemId=" + this.itemId + ", reactionSummary=" + this.reactionSummary + ")";
    }
}
