package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003RX\u0010\u0010\u001a8\u0012\u0004\u0012\u00020\u0005\u0012.\u0012,\u0012\u0004\u0012\u00020\u0005\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b0\u0004j\u0002`\t0\u0004j\u0002`\n0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Ld820;", "", "<init>", "()V", "", "", "", "Lr7x;", "Lcom/qazaqtour/stats/data/UserStatsDay;", "Lcom/qazaqtour/stats/data/UserStatsMonth;", "Lcom/qazaqtour/stats/data/UserYearStats;", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "b", "(Ljava/util/Map;)V", "activities", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class d820 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("activities")
    private Map<String, ? extends Map<String, ? extends Map<String, ? extends List<r7x>>>> activities = new HashMap();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getActivities() {
        return this.activities;
    }

    public final void b(HashMap map) {
        this.activities = map;
    }
}
