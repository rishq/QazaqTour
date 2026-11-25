package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hff {
    public static final hff Guide;
    public static final hff GuideIndex;
    public static final hff GuideIndexPreview;
    public static final /* synthetic */ hff[] b;
    public static final /* synthetic */ yra c;

    static {
        hff hffVar = new hff("Guide", 0);
        Guide = hffVar;
        hff hffVar2 = new hff("GuideIndex", 1);
        GuideIndex = hffVar2;
        hff hffVar3 = new hff("GuideIndexPreview", 2);
        GuideIndexPreview = hffVar3;
        hff[] hffVarArr = {hffVar, hffVar2, hffVar3};
        b = hffVarArr;
        c = new yra(hffVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hff valueOf(String str) {
        return (hff) Enum.valueOf(hff.class, str);
    }

    public static hff[] values() {
        return (hff[]) b.clone();
    }

    public final ej0 toAnalyticsEnumeration() {
        int i = gff.a[ordinal()];
        if (i == 1) {
            return ej0.Guide;
        }
        if (i == 2) {
            return ej0.GuideIndex;
        }
        if (i == 3) {
            return ej0.GuideIndexPreview;
        }
        k530.a();
        return null;
    }
}
