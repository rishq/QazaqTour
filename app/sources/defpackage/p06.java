package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lp06;", "", "Lo06;", "counts", "<init>", "(Lo06;)V", "Lgct;", "Lj36;", "toDomain-d1pmJ48", "()Ljava/lang/Object;", "toDomain", "component1", "()Lo06;", "copy", "(Lo06;)Lp06;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lo06;", "getCounts", "QazaqTour.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class p06 {

    @SerializedName("counts")
    private final o06 counts;

    public p06(o06 o06Var) {
        this.counts = o06Var;
    }

    public static /* synthetic */ p06 copy$default(p06 p06Var, o06 o06Var, int i, Object obj) {
        if ((i & 1) != 0) {
            o06Var = p06Var.counts;
        }
        return p06Var.copy(o06Var);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final o06 getCounts() {
        return this.counts;
    }

    public final p06 copy(o06 counts) {
        return new p06(counts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof p06) && Intrinsics.f(this.counts, ((p06) other).counts);
    }

    public final o06 getCounts() {
        return this.counts;
    }

    public int hashCode() {
        if (this.counts == null) {
            return 0;
        }
        return this.counts.hashCode();
    }

    /* JADX INFO: renamed from: toDomain-d1pmJ48, reason: not valid java name */
    public final Object m614toDomaind1pmJ48() {
        Integer followers;
        try {
            ect ectVar = gct.c;
            o06 o06Var = this.counts;
            if (o06Var == null || (followers = o06Var.getFollowers()) == null) {
                throw new IllegalStateException("field followers is required");
            }
            int iIntValue = followers.intValue();
            Integer following = this.counts.getFollowing();
            if (following != null) {
                return new j36(iIntValue, following.intValue());
            }
            throw new IllegalStateException("field following is required");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public String toString() {
        return "ConnectionCountResponse(counts=" + this.counts + ")";
    }
}
