package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcnb;", "", "Companion", "bnb", "Easy", "Moderate", "Hard", "Strenuous", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class cnb {
    public static final bnb Companion;

    @SerializedName("easy")
    public static final cnb Easy;

    @SerializedName("hard")
    public static final cnb Hard;

    @SerializedName("moderate")
    public static final cnb Moderate;

    @SerializedName("strenuous")
    public static final cnb Strenuous;
    public static final /* synthetic */ cnb[] b;
    public static final /* synthetic */ yra c;

    static {
        cnb cnbVar = new cnb("Easy", 0);
        Easy = cnbVar;
        cnb cnbVar2 = new cnb("Moderate", 1);
        Moderate = cnbVar2;
        cnb cnbVar3 = new cnb("Hard", 2);
        Hard = cnbVar3;
        cnb cnbVar4 = new cnb("Strenuous", 3);
        Strenuous = cnbVar4;
        cnb[] cnbVarArr = {cnbVar, cnbVar2, cnbVar3, cnbVar4};
        b = cnbVarArr;
        c = new yra(cnbVarArr);
        Companion = new bnb();
    }

    public static wra getEntries() {
        return c;
    }

    public static cnb valueOf(String str) {
        return (cnb) Enum.valueOf(cnb.class, str);
    }

    public static cnb[] values() {
        return (cnb[]) b.clone();
    }
}
