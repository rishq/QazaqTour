package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class whe {
    public static final whe BUILD_MESSAGE_INFO;
    public static final whe GET_DEFAULT_INSTANCE;
    public static final whe GET_MEMOIZED_IS_INITIALIZED;
    public static final whe GET_PARSER;
    public static final whe NEW_BUILDER;
    public static final whe NEW_MUTABLE_INSTANCE;
    public static final whe SET_MEMOIZED_IS_INITIALIZED;
    public static final /* synthetic */ whe[] b;

    static {
        whe wheVar = new whe("GET_MEMOIZED_IS_INITIALIZED", 0);
        GET_MEMOIZED_IS_INITIALIZED = wheVar;
        whe wheVar2 = new whe("SET_MEMOIZED_IS_INITIALIZED", 1);
        SET_MEMOIZED_IS_INITIALIZED = wheVar2;
        whe wheVar3 = new whe("BUILD_MESSAGE_INFO", 2);
        BUILD_MESSAGE_INFO = wheVar3;
        whe wheVar4 = new whe("NEW_MUTABLE_INSTANCE", 3);
        NEW_MUTABLE_INSTANCE = wheVar4;
        whe wheVar5 = new whe("NEW_BUILDER", 4);
        NEW_BUILDER = wheVar5;
        whe wheVar6 = new whe("GET_DEFAULT_INSTANCE", 5);
        GET_DEFAULT_INSTANCE = wheVar6;
        whe wheVar7 = new whe("GET_PARSER", 6);
        GET_PARSER = wheVar7;
        b = new whe[]{wheVar, wheVar2, wheVar3, wheVar4, wheVar5, wheVar6, wheVar7};
    }

    public static whe valueOf(String str) {
        return (whe) Enum.valueOf(whe.class, str);
    }

    public static whe[] values() {
        return (whe[]) b.clone();
    }
}
