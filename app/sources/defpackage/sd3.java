package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0002#$B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J4\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u0011¨\u0006%"}, d2 = {"Lsd3;", "", "Lsd3$b;", LinkHeader.Parameters.Rel, "", "href", "method", "<init>", "(Lsd3$b;Ljava/lang/String;Ljava/lang/String;)V", "Lgct;", "Lq15$a;", "toDomain-d1pmJ48", "()Ljava/lang/Object;", "toDomain", "component1", "()Lsd3$b;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lsd3$b;Ljava/lang/String;Ljava/lang/String;)Lsd3;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lsd3$b;", "getRel", "Ljava/lang/String;", "getHref", "getMethod", "Companion", "b", "a", "QazaqTour.cmty:cmty-reactions-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class sd3 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("href")
    private final String href;

    @SerializedName("method")
    private final String method;

    @SerializedName(LinkHeader.Parameters.Rel)
    private final b rel;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lsd3$b;", "", "<init>", "(Ljava/lang/String;I)V", "DeleteComment", "QazaqTour.cmty:cmty-reactions-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum b {
        DeleteComment;

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        public static wra getEntries() {
            return $ENTRIES;
        }
    }

    public sd3(b bVar, String str, String str2) {
        this.rel = bVar;
        this.href = str;
        this.method = str2;
    }

    public static /* synthetic */ sd3 copy$default(sd3 sd3Var, b bVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            bVar = sd3Var.rel;
        }
        if ((i & 2) != 0) {
            str = sd3Var.href;
        }
        if ((i & 4) != 0) {
            str2 = sd3Var.method;
        }
        return sd3Var.copy(bVar, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final b getRel() {
        return this.rel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHref() {
        return this.href;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    public final sd3 copy(b rel, String href, String method) {
        return new sd3(rel, href, method);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof sd3)) {
            return false;
        }
        sd3 sd3Var = (sd3) other;
        return this.rel == sd3Var.rel && Intrinsics.f(this.href, sd3Var.href) && Intrinsics.f(this.method, sd3Var.method);
    }

    public final String getHref() {
        return this.href;
    }

    public final String getMethod() {
        return this.method;
    }

    public final b getRel() {
        return this.rel;
    }

    public int hashCode() {
        return ((((this.rel == null ? 0 : this.rel.hashCode()) * 31) + (this.href == null ? 0 : this.href.hashCode())) * 31) + (this.method != null ? this.method.hashCode() : 0);
    }

    /* JADX INFO: renamed from: toDomain-d1pmJ48, reason: not valid java name */
    public final Object m637toDomaind1pmJ48() {
        try {
            ect ectVar = gct.c;
            String str = this.href;
            if (str == null) {
                throw new IllegalStateException("href is required for comment link");
            }
            String strM390constructorimpl = cq10.m390constructorimpl(str);
            b bVar = this.rel;
            if ((bVar == null ? -1 : td3.$EnumSwitchMapping$0[bVar.ordinal()]) == 1) {
                return new q15.a(strM390constructorimpl, q15.a.EnumC0093a.Delete, null);
            }
            throw new IllegalStateException(("Unexpected comment link type: " + this.rel).toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public String toString() {
        b bVar = this.rel;
        String str = this.href;
        String str2 = this.method;
        StringBuilder sb = new StringBuilder("BlazesCommentLinkModel(rel=");
        sb.append(bVar);
        sb.append(", href=");
        sb.append(str);
        sb.append(", method=");
        return u.p(sb, str2, ")");
    }

    /* JADX INFO: renamed from: sd3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<sd3> toApi(List<q15.a> list) {
            list.getClass();
            List<q15.a> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(sd3.INSTANCE.toApi((q15.a) it.next()));
            }
            return arrayList;
        }

        private Companion() {
        }

        public final sd3 toApi(q15.a aVar) {
            aVar.getClass();
            if (rd3.$EnumSwitchMapping$0[aVar.getType().ordinal()] == 1) {
                return new sd3(b.DeleteComment, aVar.m630getUrlSuffixtX02TgY(), null);
            }
            k530.a();
            return null;
        }
    }
}
