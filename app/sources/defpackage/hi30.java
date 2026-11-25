package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class hi30 {
    public static final hi30 SHOW_SURVEY;
    public static final hi30 SUBMIT_SURVEY;
    public static final hi30 SWIPE;
    public static final hi30 TOUCH;
    public static final hi30 TRACK_EVENT;
    public static final /* synthetic */ hi30[] a = a();

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        TOUCH = new ei30("TOUCH", 0, defaultConstructorMarker);
        SWIPE = new di30("SWIPE", 1, defaultConstructorMarker);
        TRACK_EVENT = new fi30("TRACK_EVENT", 2, defaultConstructorMarker);
        SHOW_SURVEY = new bi30("SHOW_SURVEY", 3, defaultConstructorMarker);
        SUBMIT_SURVEY = new ci30("SUBMIT_SURVEY", 4, defaultConstructorMarker);
    }

    public /* synthetic */ hi30(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    public static final /* synthetic */ hi30[] a() {
        return new hi30[]{TOUCH, SWIPE, TRACK_EVENT, SHOW_SURVEY, SUBMIT_SURVEY};
    }

    public static hi30 valueOf(String str) {
        return (hi30) Enum.valueOf(hi30.class, str);
    }

    public static hi30[] values() {
        return (hi30[]) a.clone();
    }

    public hi30(String str, int i) {
        super(str, i);
    }
}
