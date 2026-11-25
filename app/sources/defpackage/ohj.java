package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ohj {
    public static final ohj APP_EVENTS;
    public static final ohj CACHE;
    public static final ohj DEVELOPER_ERRORS;
    public static final ohj GRAPH_API_DEBUG_INFO;
    public static final ohj GRAPH_API_DEBUG_WARNING;
    public static final ohj INCLUDE_ACCESS_TOKENS;
    public static final ohj INCLUDE_RAW_RESPONSES;
    public static final ohj REQUESTS;
    public static final /* synthetic */ ohj[] b;

    static {
        ohj ohjVar = new ohj("REQUESTS", 0);
        REQUESTS = ohjVar;
        ohj ohjVar2 = new ohj("INCLUDE_ACCESS_TOKENS", 1);
        INCLUDE_ACCESS_TOKENS = ohjVar2;
        ohj ohjVar3 = new ohj("INCLUDE_RAW_RESPONSES", 2);
        INCLUDE_RAW_RESPONSES = ohjVar3;
        ohj ohjVar4 = new ohj("CACHE", 3);
        CACHE = ohjVar4;
        ohj ohjVar5 = new ohj("APP_EVENTS", 4);
        APP_EVENTS = ohjVar5;
        ohj ohjVar6 = new ohj("DEVELOPER_ERRORS", 5);
        DEVELOPER_ERRORS = ohjVar6;
        ohj ohjVar7 = new ohj("GRAPH_API_DEBUG_WARNING", 6);
        GRAPH_API_DEBUG_WARNING = ohjVar7;
        ohj ohjVar8 = new ohj("GRAPH_API_DEBUG_INFO", 7);
        GRAPH_API_DEBUG_INFO = ohjVar8;
        b = new ohj[]{ohjVar, ohjVar2, ohjVar3, ohjVar4, ohjVar5, ohjVar6, ohjVar7, ohjVar8};
    }

    public static ohj valueOf(String str) {
        str.getClass();
        return (ohj) Enum.valueOf(ohj.class, str);
    }

    public static ohj[] values() {
        return (ohj[]) Arrays.copyOf(b, 8);
    }
}
