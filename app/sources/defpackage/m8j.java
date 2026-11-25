package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m8j implements lzq {
    public static final m8j HighAccuracyDeferredBatchingEnabled;
    public static final m8j HighAccuracyDeferredWindowOverrideEnabled;
    public static final m8j HighAccuracyDeferredWindowOverrideSeconds;
    public static final /* synthetic */ m8j[] b;
    public static final /* synthetic */ yra c;

    static {
        m8j m8jVar = new m8j("HighAccuracyDeferredBatchingEnabled", 0);
        HighAccuracyDeferredBatchingEnabled = m8jVar;
        m8j m8jVar2 = new m8j("HighAccuracyDeferredWindowOverrideEnabled", 1);
        HighAccuracyDeferredWindowOverrideEnabled = m8jVar2;
        m8j m8jVar3 = new m8j("HighAccuracyDeferredWindowOverrideSeconds", 2);
        HighAccuracyDeferredWindowOverrideSeconds = m8jVar3;
        m8j[] m8jVarArr = {m8jVar, m8jVar2, m8jVar3};
        b = m8jVarArr;
        c = new yra(m8jVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static m8j valueOf(String str) {
        return (m8j) Enum.valueOf(m8j.class, str);
    }

    public static m8j[] values() {
        return (m8j[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
