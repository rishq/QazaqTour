package bo.p000app;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lbo/app/k;", "Lbo/app/f2;", "", "a", "", "toString", "", "hashCode", "", "other", "equals", "", "Lbo/app/w1;", "eventsList", "Ljava/util/Set;", "b", "()Ljava/util/Set;", "isEmpty", "Z", "e", "()Z", "<init>", "(Ljava/util/Set;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class k implements f2 {
    private final Set<w1> b;
    private final boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public k(Set<? extends w1> set) {
        set.getClass();
        this.b = set;
        this.c = set.isEmpty();
    }

    public final boolean a() {
        Set<w1> set = this.b;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (((w1) it.next()).j() == d1.SESSION_START) {
                return true;
            }
        }
        return false;
    }

    public final Set<w1> b() {
        return this.b;
    }

    @Override // bo.p000app.f2
    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getC() {
        return this.c;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof k) && Intrinsics.f(this.b, ((k) other).b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "BrazeEventContainer(eventsList=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
