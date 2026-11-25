package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lf0s;", "", "Luz5;", "connection", "", "reactionKind", "<init>", "(Luz5;Ljava/lang/String;)V", "component1", "()Luz5;", "component2", "()Ljava/lang/String;", "copy", "(Luz5;Ljava/lang/String;)Lf0s;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Luz5;", "getConnection", "Ljava/lang/String;", "getReactionKind", "QazaqTour.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class f0s {

    @SerializedName("connection")
    private final uz5 connection;

    @SerializedName("reactionKind")
    private final String reactionKind;

    public f0s(uz5 uz5Var, String str) {
        uz5Var.getClass();
        this.connection = uz5Var;
        this.reactionKind = str;
    }

    public static /* synthetic */ f0s copy$default(f0s f0sVar, uz5 uz5Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            uz5Var = f0sVar.connection;
        }
        if ((i & 2) != 0) {
            str = f0sVar.reactionKind;
        }
        return f0sVar.copy(uz5Var, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final uz5 getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReactionKind() {
        return this.reactionKind;
    }

    public final f0s copy(uz5 connection, String reactionKind) {
        connection.getClass();
        return new f0s(connection, reactionKind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof f0s)) {
            return false;
        }
        f0s f0sVar = (f0s) other;
        return Intrinsics.f(this.connection, f0sVar.connection) && Intrinsics.f(this.reactionKind, f0sVar.reactionKind);
    }

    public final uz5 getConnection() {
        return this.connection;
    }

    public final String getReactionKind() {
        return this.reactionKind;
    }

    public int hashCode() {
        return (this.connection.hashCode() * 31) + (this.reactionKind == null ? 0 : this.reactionKind.hashCode());
    }

    public String toString() {
        return "Reactor(connection=" + this.connection + ", reactionKind=" + this.reactionKind + ")";
    }
}
