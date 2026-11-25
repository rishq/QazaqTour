package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00014BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016Jj\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u0019R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b\u000b\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b1\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b2\u0010\u0016¨\u00065"}, d2 = {"Lqd3;", "", "", "id", ContentType.Text.TYPE, "Lwq10;", "author", "", "Lsd3;", "links", "", "isFocused", "timestamp", "timestampMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwq10;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "Lgct;", "Lq15;", "toDomain-d1pmJ48", "()Ljava/lang/Object;", "toDomain", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lwq10;", "component4", "()Ljava/util/List;", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Lwq10;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lqd3;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getText", "Lwq10;", "getAuthor", "Ljava/util/List;", "getLinks", "Ljava/lang/Boolean;", "getTimestamp", "getTimestampMessage", "Companion", "a", "AllTrails.cmty:cmty-reactions-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class qd3 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("author")
    private final wq10 author;

    @SerializedName("id")
    private final String id;

    @SerializedName("isFocused")
    private final Boolean isFocused;

    @SerializedName("links")
    private final List<sd3> links;

    @SerializedName(ContentType.Text.TYPE)
    private final String text;

    @SerializedName("timestamp")
    private final String timestamp;

    @SerializedName("timestampMessage")
    private final String timestampMessage;

    public qd3(String str, String str2, wq10 wq10Var, List<sd3> list, Boolean bool, String str3, String str4) {
        this.id = str;
        this.text = str2;
        this.author = wq10Var;
        this.links = list;
        this.isFocused = bool;
        this.timestamp = str3;
        this.timestampMessage = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ qd3 copy$default(qd3 qd3Var, String str, String str2, wq10 wq10Var, List list, Boolean bool, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qd3Var.id;
        }
        if ((i & 2) != 0) {
            str2 = qd3Var.text;
        }
        if ((i & 4) != 0) {
            wq10Var = qd3Var.author;
        }
        if ((i & 8) != 0) {
            list = qd3Var.links;
        }
        if ((i & 16) != 0) {
            bool = qd3Var.isFocused;
        }
        if ((i & 32) != 0) {
            str3 = qd3Var.timestamp;
        }
        if ((i & 64) != 0) {
            str4 = qd3Var.timestampMessage;
        }
        String str5 = str3;
        String str6 = str4;
        Boolean bool2 = bool;
        wq10 wq10Var2 = wq10Var;
        return qd3Var.copy(str, str2, wq10Var2, list, bool2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final wq10 getAuthor() {
        return this.author;
    }

    public final List<sd3> component4() {
        return this.links;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsFocused() {
        return this.isFocused;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTimestampMessage() {
        return this.timestampMessage;
    }

    public final qd3 copy(String id, String text, wq10 author, List<sd3> links, Boolean isFocused, String timestamp, String timestampMessage) {
        return new qd3(id, text, author, links, isFocused, timestamp, timestampMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof qd3)) {
            return false;
        }
        qd3 qd3Var = (qd3) other;
        return Intrinsics.f(this.id, qd3Var.id) && Intrinsics.f(this.text, qd3Var.text) && Intrinsics.f(this.author, qd3Var.author) && Intrinsics.f(this.links, qd3Var.links) && Intrinsics.f(this.isFocused, qd3Var.isFocused) && Intrinsics.f(this.timestamp, qd3Var.timestamp) && Intrinsics.f(this.timestampMessage, qd3Var.timestampMessage);
    }

    public final wq10 getAuthor() {
        return this.author;
    }

    public final String getId() {
        return this.id;
    }

    public final List<sd3> getLinks() {
        return this.links;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getTimestampMessage() {
        return this.timestampMessage;
    }

    public int hashCode() {
        return ((((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.text == null ? 0 : this.text.hashCode())) * 31) + (this.author == null ? 0 : this.author.hashCode())) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.isFocused == null ? 0 : this.isFocused.hashCode())) * 31) + (this.timestamp == null ? 0 : this.timestamp.hashCode())) * 31) + (this.timestampMessage != null ? this.timestampMessage.hashCode() : 0);
    }

    public final Boolean isFocused() {
        return this.isFocused;
    }

    /* JADX INFO: renamed from: toDomain-d1pmJ48, reason: not valid java name */
    public final Object m631toDomaind1pmJ48() {
        List arrayList;
        try {
            ect ectVar = gct.c;
            String str = this.id;
            if (str == null) {
                throw new IllegalStateException("id is a required field");
            }
            String strM552constructorimpl = jys.m552constructorimpl(str);
            String str2 = this.text;
            if (str2 == null) {
                throw new IllegalStateException("text is a required field");
            }
            wq10 wq10Var = this.author;
            if (wq10Var == null) {
                throw new IllegalStateException("author is a required field");
            }
            List<sd3> list = this.links;
            if (list != null) {
                List<sd3> list2 = list;
                arrayList = new ArrayList(jz4.q(10, list2));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    Object objM637toDomaind1pmJ48 = ((sd3) it.next()).m637toDomaind1pmJ48();
                    hzg.W(objM637toDomaind1pmJ48);
                    arrayList.add((q15.a) objM637toDomaind1pmJ48);
                }
            } else {
                arrayList = y9a.b;
            }
            List list3 = arrayList;
            Boolean bool = this.isFocused;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            String str3 = this.timestamp;
            if (str3 != null) {
                return new q15(strM552constructorimpl, str2, wq10Var, list3, zBooleanValue, str3, this.timestampMessage, null);
            }
            throw new IllegalStateException("timestamp is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public String toString() {
        String str = this.id;
        String str2 = this.text;
        wq10 wq10Var = this.author;
        List<sd3> list = this.links;
        Boolean bool = this.isFocused;
        String str3 = this.timestamp;
        String str4 = this.timestampMessage;
        StringBuilder sbW = rr4.w("BlazesComment(id=", str, ", text=", str2, ", author=");
        sbW.append(wq10Var);
        sbW.append(", links=");
        sbW.append(list);
        sbW.append(", isFocused=");
        phd.m(sbW, bool, ", timestamp=", str3, ", timestampMessage=");
        return u.p(sbW, str4, ")");
    }

    /* JADX INFO: renamed from: qd3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final qd3 toApi(q15 q15Var) {
            q15Var.getClass();
            return new qd3(q15Var.m626getIdDKY8Xjw(), q15Var.getText(), q15Var.getAuthor(), sd3.INSTANCE.toApi(q15Var.getLinks()), Boolean.valueOf(q15Var.isFocused()), q15Var.getTimestamp(), q15Var.getTimestampMessage());
        }

        private Companion() {
        }

        public final List<qd3> toApi(List<q15> list) {
            list.getClass();
            List<q15> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(qd3.INSTANCE.toApi((q15) it.next()));
            }
            return arrayList;
        }
    }
}
