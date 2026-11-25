package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 22\u00020\u0001:\u00013B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019JF\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0015R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0019R\u0013\u0010-\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u0010/\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0013\u00101\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b0\u0010,¨\u00064"}, d2 = {"Lae3;", "", "", "totalCount", "", "description", "", "Lbe3;", "links", "Lud3;", "comments", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lud3;)V", "Lgct;", "Le35;", "toDomain-d1pmJ48", "()Ljava/lang/Object;", "toDomain", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "component4", "()Lud3;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lud3;)Lae3;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getTotalCount", "Ljava/lang/String;", "getDescription", "Ljava/util/List;", "getLinks", "Lud3;", "getComments", "getCreateCommentLink", "()Lbe3;", "createCommentLink", "getOldestCommentsLink", "oldestCommentsLink", "getNewestCommentsLink", "newestCommentsLink", "Companion", "a", "QazaqTour.cmty:cmty-reactions-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ae3 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("comments")
    private final ud3 comments;

    @SerializedName("description")
    private final String description;

    @SerializedName("links")
    private final List<be3> links;

    @SerializedName("totalCount")
    private final Integer totalCount;

    public ae3(Integer num, String str, List<be3> list, ud3 ud3Var) {
        this.totalCount = num;
        this.description = str;
        this.links = list;
        this.comments = ud3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ae3 copy$default(ae3 ae3Var, Integer num, String str, List list, ud3 ud3Var, int i, Object obj) {
        if ((i & 1) != 0) {
            num = ae3Var.totalCount;
        }
        if ((i & 2) != 0) {
            str = ae3Var.description;
        }
        if ((i & 4) != 0) {
            list = ae3Var.links;
        }
        if ((i & 8) != 0) {
            ud3Var = ae3Var.comments;
        }
        return ae3Var.copy(num, str, list, ud3Var);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getTotalCount() {
        return this.totalCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<be3> component3() {
        return this.links;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ud3 getComments() {
        return this.comments;
    }

    public final ae3 copy(Integer totalCount, String description, List<be3> links, ud3 comments) {
        return new ae3(totalCount, description, links, comments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ae3)) {
            return false;
        }
        ae3 ae3Var = (ae3) other;
        return Intrinsics.f(this.totalCount, ae3Var.totalCount) && Intrinsics.f(this.description, ae3Var.description) && Intrinsics.f(this.links, ae3Var.links) && Intrinsics.f(this.comments, ae3Var.comments);
    }

    public final ud3 getComments() {
        return this.comments;
    }

    public final be3 getCreateCommentLink() {
        List<be3> list = this.links;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((be3) obj2).getRel() == be3.b.CreateComment) {
                obj = obj2;
                break;
            }
        }
        return (be3) obj;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<be3> getLinks() {
        return this.links;
    }

    public final be3 getNewestCommentsLink() {
        List<be3> list = this.links;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((be3) obj2).getRel() == be3.b.CurrentCommentsPageInFeedPost) {
                obj = obj2;
                break;
            }
        }
        return (be3) obj;
    }

    public final be3 getOldestCommentsLink() {
        List<be3> list = this.links;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((be3) obj2).getRel() == be3.b.StartCommentsPageInFeedPost) {
                obj = obj2;
                break;
            }
        }
        return (be3) obj;
    }

    public final Integer getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return ((((((this.totalCount == null ? 0 : this.totalCount.hashCode()) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.comments != null ? this.comments.hashCode() : 0);
    }

    /* JADX INFO: renamed from: toDomain-d1pmJ48, reason: not valid java name */
    public final Object m18toDomaind1pmJ48() {
        List arrayList;
        try {
            ect ectVar = gct.c;
            Integer num = this.totalCount;
            if (num == null) {
                throw new IllegalStateException("totalCount is a required field");
            }
            int iIntValue = num.intValue();
            String str = this.description;
            if (str == null) {
                throw new IllegalStateException("description is a required field");
            }
            List<be3> list = this.links;
            if (list != null) {
                List<be3> list2 = list;
                arrayList = new ArrayList(jz4.q(10, list2));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    Object objM39toDomaind1pmJ48 = ((be3) it.next()).m39toDomaind1pmJ48();
                    hzg.W(objM39toDomaind1pmJ48);
                    arrayList.add((e35.a) objM39toDomaind1pmJ48);
                }
            } else {
                arrayList = y9a.b;
            }
            ud3 ud3Var = this.comments;
            if (ud3Var != null) {
                Object objM649toDomaind1pmJ48 = ud3Var.m649toDomaind1pmJ48();
                hzg.W(objM649toDomaind1pmJ48);
                l25 l25Var = (l25) objM649toDomaind1pmJ48;
                if (l25Var != null) {
                    return new e35(iIntValue, str, arrayList, l25Var);
                }
            }
            throw new IllegalStateException("comments is a required field");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public String toString() {
        return "BlazesFeedItemCommentSummary(totalCount=" + this.totalCount + ", description=" + this.description + ", links=" + this.links + ", comments=" + this.comments + ")";
    }

    /* JADX INFO: renamed from: ae3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ae3 toApi(e35 e35Var) {
            e35Var.getClass();
            return new ae3(Integer.valueOf(e35Var.getTotalCount()), e35Var.getDescription(), be3.INSTANCE.toApi(e35Var.getLinks()), ud3.INSTANCE.toApi(e35Var.getPage()));
        }

        private Companion() {
        }
    }
}
