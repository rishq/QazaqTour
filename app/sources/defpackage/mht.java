package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0006R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\b\u0010\u0006R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0005\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lmht;", "", "", "Lff9;", "a", "Ljava/util/List;", "()Ljava/util/List;", "easy", "b", "c", "moderate", "hard", DateTokenConverter.CONVERTER_KEY, "strenuous", "reviews-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class mht {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("easy")
    private final List<ff9> easy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("moderate")
    private final List<ff9> moderate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("hard")
    private final List<ff9> hard;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("strenuous")
    private final List<ff9> strenuous;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getEasy() {
        return this.easy;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getHard() {
        return this.hard;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getModerate() {
        return this.moderate;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getStrenuous() {
        return this.strenuous;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mht)) {
            return false;
        }
        mht mhtVar = (mht) obj;
        return Intrinsics.f(this.easy, mhtVar.easy) && Intrinsics.f(this.moderate, mhtVar.moderate) && Intrinsics.f(this.hard, mhtVar.hard) && Intrinsics.f(this.strenuous, mhtVar.strenuous);
    }

    public final int hashCode() {
        return ((((((this.easy == null ? 0 : this.easy.hashCode()) * 31) + (this.moderate == null ? 0 : this.moderate.hashCode())) * 31) + (this.hard == null ? 0 : this.hard.hashCode())) * 31) + (this.strenuous != null ? this.strenuous.hashCode() : 0);
    }

    public final String toString() {
        List<ff9> list = this.easy;
        List<ff9> list2 = this.moderate;
        List<ff9> list3 = this.hard;
        List<ff9> list4 = this.strenuous;
        StringBuilder sbX = rr4.x("ReviewDifficultyChipsResponse(easy=", ", moderate=", ", hard=", list, list2);
        sbX.append(list3);
        sbX.append(", strenuous=");
        sbX.append(list4);
        sbX.append(")");
        return sbX.toString();
    }
}
