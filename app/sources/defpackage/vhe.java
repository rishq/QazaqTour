package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vhe {
    public static final vhe BUILD_MESSAGE_INFO;
    public static final vhe GET_DEFAULT_INSTANCE;
    public static final vhe GET_MEMOIZED_IS_INITIALIZED;
    public static final vhe GET_PARSER;
    public static final vhe NEW_BUILDER;
    public static final vhe NEW_MUTABLE_INSTANCE;
    public static final vhe SET_MEMOIZED_IS_INITIALIZED;
    public static final /* synthetic */ vhe[] b;

    static {
        vhe vheVar = new vhe("GET_MEMOIZED_IS_INITIALIZED", 0);
        GET_MEMOIZED_IS_INITIALIZED = vheVar;
        vhe vheVar2 = new vhe("SET_MEMOIZED_IS_INITIALIZED", 1);
        SET_MEMOIZED_IS_INITIALIZED = vheVar2;
        vhe vheVar3 = new vhe("BUILD_MESSAGE_INFO", 2);
        BUILD_MESSAGE_INFO = vheVar3;
        vhe vheVar4 = new vhe("NEW_MUTABLE_INSTANCE", 3);
        NEW_MUTABLE_INSTANCE = vheVar4;
        vhe vheVar5 = new vhe("NEW_BUILDER", 4);
        NEW_BUILDER = vheVar5;
        vhe vheVar6 = new vhe("GET_DEFAULT_INSTANCE", 5);
        GET_DEFAULT_INSTANCE = vheVar6;
        vhe vheVar7 = new vhe("GET_PARSER", 6);
        GET_PARSER = vheVar7;
        b = new vhe[]{vheVar, vheVar2, vheVar3, vheVar4, vheVar5, vheVar6, vheVar7};
    }

    public static vhe valueOf(String str) {
        return (vhe) Enum.valueOf(vhe.class, str);
    }

    public static vhe[] values() {
        return (vhe[]) b.clone();
    }
}
