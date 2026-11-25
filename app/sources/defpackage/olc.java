package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class olc {
    private final String description;
    private final List<glc> reactions;

    public olc(String str, List<glc> list) {
        str.getClass();
        list.getClass();
        this.description = str;
        this.reactions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ olc copy$default(olc olcVar, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = olcVar.description;
        }
        if ((i & 2) != 0) {
            list = olcVar.reactions;
        }
        return olcVar.copy(str, list);
    }

    public final String component1() {
        return this.description;
    }

    public final List<glc> component2() {
        return this.reactions;
    }

    public final olc copy(String str, List<glc> list) {
        str.getClass();
        list.getClass();
        return new olc(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof olc)) {
            return false;
        }
        olc olcVar = (olc) obj;
        return Intrinsics.f(this.description, olcVar.description) && Intrinsics.f(this.reactions, olcVar.reactions);
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<glc> getReactions() {
        return this.reactions;
    }

    public int hashCode() {
        return this.reactions.hashCode() + (this.description.hashCode() * 31);
    }

    public String toString() {
        return coi.h("FeedItemReactionsSummary(description=", this.description, ", reactions=", this.reactions, ")");
    }
}
