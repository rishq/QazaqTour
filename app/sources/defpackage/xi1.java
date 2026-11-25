package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007¨\u0006\r"}, d2 = {"Lxi1;", "", "", "Lyi1;", "a", "Ljava/util/List;", "getEmail", "()Ljava/util/List;", "email", "b", "getMobile", "mobile", "tb20", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class xi1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("email")
    private final List<yi1> email;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("mobile")
    private final List<yi1> mobile;

    public xi1(ArrayList arrayList, ArrayList arrayList2) {
        this.email = arrayList;
        this.mobile = arrayList2;
    }

    public final Object a() {
        try {
            ect ectVar = gct.c;
            if (this.email == null) {
                throw new IllegalArgumentException("List of email preferences must be provided!");
            }
            if (this.mobile == null) {
                throw new IllegalArgumentException("List of mobile preferences must be provided!");
            }
            List<yi1> list = this.email;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                Object obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object objA = ((yi1) it.next()).a();
                if (!(objA instanceof fct)) {
                    obj = objA;
                }
                mcn mcnVar = (mcn) obj;
                if (mcnVar != null) {
                    arrayList.add(mcnVar);
                }
            }
            List<yi1> list2 = this.mobile;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                Object objA2 = ((yi1) it2.next()).a();
                if (objA2 instanceof fct) {
                    objA2 = null;
                }
                mcn mcnVar2 = (mcn) objA2;
                if (mcnVar2 != null) {
                    arrayList2.add(mcnVar2);
                }
            }
            tb20.O(arrayList);
            tb20.O(arrayList2);
            return new w9n(arrayList, arrayList2);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi1)) {
            return false;
        }
        xi1 xi1Var = (xi1) obj;
        return Intrinsics.f(this.email, xi1Var.email) && Intrinsics.f(this.mobile, xi1Var.mobile);
    }

    public final int hashCode() {
        return ((this.email == null ? 0 : this.email.hashCode()) * 31) + (this.mobile != null ? this.mobile.hashCode() : 0);
    }

    public final String toString() {
        return coi.i("ApiNotificationPreferences(email=", ", mobile=", ")", this.email, this.mobile);
    }

    public xi1() {
        this(null, null);
    }
}
