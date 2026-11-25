package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xhe {
    public static final xhe BUILD_MESSAGE_INFO;
    public static final xhe GET_DEFAULT_INSTANCE;
    public static final xhe GET_MEMOIZED_IS_INITIALIZED;
    public static final xhe GET_PARSER;
    public static final xhe NEW_BUILDER;
    public static final xhe NEW_MUTABLE_INSTANCE;
    public static final xhe SET_MEMOIZED_IS_INITIALIZED;
    public static final /* synthetic */ xhe[] b;

    static {
        xhe xheVar = new xhe("GET_MEMOIZED_IS_INITIALIZED", 0);
        GET_MEMOIZED_IS_INITIALIZED = xheVar;
        xhe xheVar2 = new xhe("SET_MEMOIZED_IS_INITIALIZED", 1);
        SET_MEMOIZED_IS_INITIALIZED = xheVar2;
        xhe xheVar3 = new xhe("BUILD_MESSAGE_INFO", 2);
        BUILD_MESSAGE_INFO = xheVar3;
        xhe xheVar4 = new xhe("NEW_MUTABLE_INSTANCE", 3);
        NEW_MUTABLE_INSTANCE = xheVar4;
        xhe xheVar5 = new xhe("NEW_BUILDER", 4);
        NEW_BUILDER = xheVar5;
        xhe xheVar6 = new xhe("GET_DEFAULT_INSTANCE", 5);
        GET_DEFAULT_INSTANCE = xheVar6;
        xhe xheVar7 = new xhe("GET_PARSER", 6);
        GET_PARSER = xheVar7;
        b = new xhe[]{xheVar, xheVar2, xheVar3, xheVar4, xheVar5, xheVar6, xheVar7};
    }

    public static xhe valueOf(String str) {
        return (xhe) Enum.valueOf(xhe.class, str);
    }

    public static xhe[] values() {
        return (xhe[]) b.clone();
    }
}
