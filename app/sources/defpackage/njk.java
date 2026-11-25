package defpackage;

import kotlin.ranges.IntRange;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class njk {
    public static final ljk Companion;
    public static final njk DETAIL;
    public static final njk OVERVIEW;
    public static final njk Zoom0to16;
    public static final /* synthetic */ njk[] b;
    public static final /* synthetic */ yra c;

    static {
        njk njkVar = new njk("OVERVIEW", 0);
        OVERVIEW = njkVar;
        njk njkVar2 = new njk("DETAIL", 1);
        DETAIL = njkVar2;
        njk njkVar3 = new njk("Zoom0to16", 2);
        Zoom0to16 = njkVar3;
        njk[] njkVarArr = {njkVar, njkVar2, njkVar3};
        b = njkVarArr;
        c = new yra(njkVarArr);
        Companion = new ljk();
    }

    public static wra getEntries() {
        return c;
    }

    public static njk valueOf(String str) {
        return (njk) Enum.valueOf(njk.class, str);
    }

    public static njk[] values() {
        return (njk[]) b.clone();
    }

    /* JADX INFO: renamed from: toMapboxZoomRange--5Fy-4A, reason: not valid java name */
    public final IntRange m574toMapboxZoomRange5Fy4A() {
        int i = mjk.a[ordinal()];
        if (i == 1) {
            return new IntRange(14, 16, 1);
        }
        if (i == 2) {
            return new IntRange(0, 13, 1);
        }
        if (i == 3) {
            return new IntRange(0, 16, 1);
        }
        k530.a();
        return null;
    }
}
