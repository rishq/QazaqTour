package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class het {
    public final long a;
    public final bot b;
    public final vgt c;
    public final dqt d;

    public het(long j, bot botVar, vgt vgtVar, dqt dqtVar) {
        this.a = j;
        this.b = botVar;
        this.c = vgtVar;
        this.d = dqtVar;
    }

    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof het)) {
            return false;
        }
        het hetVar = (het) obj;
        return this.a == hetVar.a && Intrinsics.f(this.b, hetVar.b) && this.c.equals(hetVar.c) && Intrinsics.f(this.d, hetVar.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        bot botVar = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (botVar == null ? 0 : Long.hashCode(botVar.a))) * 31)) * 31;
        dqt dqtVar = this.d;
        return iHashCode2 + (dqtVar != null ? dqtVar.hashCode() : 0);
    }

    public final String toString() {
        return "Review(localId=" + d6e.j(this.a, "ReviewLocalId(value=", ")") + ", remoteId=" + this.b + ", data=" + this.c + ", reviewSyncFlags=" + this.d + ")";
    }
}
