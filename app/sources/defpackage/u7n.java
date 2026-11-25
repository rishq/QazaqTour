package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J@\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0016¨\u0006'"}, d2 = {"Lu7n;", "", "", "firstName", "lastName", "", "id", "", "plus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;)V", "Lgct;", "Lwq10;", "toDomain-d1pmJ48", "()Ljava/lang/Object;", "toDomain", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Long;", "component4", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;)Lu7n;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFirstName", "getLastName", "Ljava/lang/Long;", "getId", "Ljava/lang/Boolean;", "getPlus", "QazaqTour.cmty:cmty-notifications-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class u7n {

    @SerializedName("firstName")
    private final String firstName;

    @SerializedName("id")
    private final Long id;

    @SerializedName("lastName")
    private final String lastName;

    @SerializedName("pro")
    private final Boolean plus;

    public u7n(String str, String str2, Long l, Boolean bool) {
        this.firstName = str;
        this.lastName = str2;
        this.id = l;
        this.plus = bool;
    }

    public static /* synthetic */ u7n copy$default(u7n u7nVar, String str, String str2, Long l, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = u7nVar.firstName;
        }
        if ((i & 2) != 0) {
            str2 = u7nVar.lastName;
        }
        if ((i & 4) != 0) {
            l = u7nVar.id;
        }
        if ((i & 8) != 0) {
            bool = u7nVar.plus;
        }
        return u7nVar.copy(str, str2, l, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getPlus() {
        return this.plus;
    }

    public final u7n copy(String firstName, String lastName, Long id, Boolean plus) {
        return new u7n(firstName, lastName, id, plus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof u7n)) {
            return false;
        }
        u7n u7nVar = (u7n) other;
        return Intrinsics.f(this.firstName, u7nVar.firstName) && Intrinsics.f(this.lastName, u7nVar.lastName) && Intrinsics.f(this.id, u7nVar.id) && Intrinsics.f(this.plus, u7nVar.plus);
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final Boolean getPlus() {
        return this.plus;
    }

    public int hashCode() {
        return ((((((this.firstName == null ? 0 : this.firstName.hashCode()) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.plus != null ? this.plus.hashCode() : 0);
    }

    /* JADX INFO: renamed from: toDomain-d1pmJ48, reason: not valid java name */
    public final Object m647toDomaind1pmJ48() {
        try {
            ect ectVar = gct.c;
            wq10 wq10Var = new wq10();
            String str = this.firstName;
            if (str == null) {
                throw new IllegalStateException("field firstName is required");
            }
            wq10Var.setFirstName(str);
            String str2 = this.lastName;
            if (str2 == null) {
                throw new IllegalStateException("field lastName is required");
            }
            wq10Var.setLastName(str2);
            Long l = this.id;
            if (l == null) {
                throw new IllegalStateException("field id is required");
            }
            wq10Var.setRemoteId(l.longValue());
            Boolean bool = this.plus;
            if (bool == null) {
                throw new IllegalStateException("field plus is required");
            }
            wq10Var.setPro(bool.booleanValue());
            return wq10Var;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public String toString() {
        String str = this.firstName;
        String str2 = this.lastName;
        Long l = this.id;
        Boolean bool = this.plus;
        StringBuilder sbW = rr4.w("NotificationBelayUser(firstName=", str, ", lastName=", str2, ", id=");
        sbW.append(l);
        sbW.append(", plus=");
        sbW.append(bool);
        sbW.append(")");
        return sbW.toString();
    }
}
